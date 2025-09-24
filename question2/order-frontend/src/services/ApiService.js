import axios from 'axios';

// Base URLs for different services
const COMMAND_SERVICE_URL = 'http://localhost:8081/api/commands';
const QUERY_SERVICE_URL = 'http://localhost:8082/api/queries';

// Create axios instances with interceptors for logging
const commandApi = axios.create({
  baseURL: COMMAND_SERVICE_URL,
  timeout: 10000,
});

const queryApi = axios.create({
  baseURL: QUERY_SERVICE_URL,
  timeout: 10000,
});

// Request interceptors
commandApi.interceptors.request.use(
  (config) => {
    console.log('Command Service Request:', config);
    return config;
  },
  (error) => {
    console.error('Command Service Request Error:', error);
    return Promise.reject(error);
  }
);

queryApi.interceptors.request.use(
  (config) => {
    console.log('Query Service Request:', config);
    return config;
  },
  (error) => {
    console.error('Query Service Request Error:', error);
    return Promise.reject(error);
  }
);

// Response interceptors
commandApi.interceptors.response.use(
  (response) => {
    console.log('Command Service Response:', response.data);
    return response.data;
  },
  (error) => {
    console.error('Command Service Response Error:', error);
    throw error;
  }
);

queryApi.interceptors.response.use(
  (response) => {
    console.log('Query Service Response:', response.data);
    return response.data;
  },
  (error) => {
    console.error('Query Service Response Error:', error);
    throw error;
  }
);

const ApiService = {
  // Command Operations (Write Operations)
  
  createOrder: async (orderData) => {
    return commandApi.post('/orders', orderData);
  },

  updateOrderStatus: async (orderId, status) => {
    return commandApi.put(`/orders/${orderId}/status`, { status });
  },

  cancelOrder: async (orderId) => {
    return commandApi.delete(`/orders/${orderId}`);
  },

  // Command Service Health Check
  checkCommandHealth: async () => {
    return commandApi.get('/orders/health');
  },

  // Query Operations (Read Operations)
  
  getAllOrders: async () => {
    return queryApi.get('/orders');
  },

  getOrderById: async (orderId) => {
    return queryApi.get(`/orders/${orderId}`);
  },

  getOrdersByCustomer: async (customerName) => {
    return queryApi.get(`/orders/customer/${encodeURIComponent(customerName)}`);
  },

  getOrdersByStatus: async (status) => {
    return queryApi.get(`/orders/status/${status}`);
  },

  searchOrders: async (searchTerm) => {
    return queryApi.get(`/orders/search?q=${encodeURIComponent(searchTerm)}`);
  },

  getRecentOrders: async () => {
    return queryApi.get('/orders/recent');
  },

  getOrdersByAmountRange: async (minAmount, maxAmount) => {
    return queryApi.get(`/orders/amount-range?minAmount=${minAmount}&maxAmount=${maxAmount}`);
  },

  // Query Service Health Check
  checkQueryHealth: async () => {
    return queryApi.get('/orders/health');
  },

  // Utility function to test both services
  testAllServices: async () => {
    const results = {};
    
    try {
      results.commandHealth = await ApiService.checkCommandHealth();
    } catch (error) {
      results.commandHealth = { error: error.message };
    }

    try {
      results.queryHealth = await ApiService.checkQueryHealth();
    } catch (error) {
      results.queryHealth = { error: error.message };
    }

    return results;
  },

  // Stress test function
  stressTest: async (numberOfOrders = 10) => {
    const results = [];
    const sampleOrders = [
      { customerName: 'John Doe', productName: 'Laptop', quantity: 1, price: 999.99 },
      { customerName: 'Jane Smith', productName: 'Smartphone', quantity: 2, price: 599.99 },
      { customerName: 'Bob Johnson', productName: 'Headphones', quantity: 3, price: 149.99 },
      { customerName: 'Alice Brown', productName: 'Tablet', quantity: 1, price: 449.99 },
      { customerName: 'Charlie Wilson', productName: 'Smart Watch', quantity: 1, price: 299.99 }
    ];

    const promises = [];
    for (let i = 0; i < numberOfOrders; i++) {
      const order = sampleOrders[i % sampleOrders.length];
      promises.push(
        ApiService.createOrder({
          ...order,
          customerName: `${order.customerName} ${i + 1}`
        }).catch(error => ({ error: error.message, orderIndex: i }))
      );
    }

    const responses = await Promise.all(promises);
    return responses;
  }
};

export default ApiService;
