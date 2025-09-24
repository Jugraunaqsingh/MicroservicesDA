import axios from 'axios';

const API_BASE_URL = process.env.NODE_ENV === 'production' ? '' : 'http://localhost';

class ApiService {
  constructor() {
    this.restaurantService = axios.create({
      baseURL: `${API_BASE_URL}:8081/api`,
      timeout: 10000,
    });

    this.orderService = axios.create({
      baseURL: `${API_BASE_URL}:8082/api`,
      timeout: 10000,
    });

    this.deliveryService = axios.create({
      baseURL: `${API_BASE_URL}:8083/api`,
      timeout: 10000,
    });

    // Add request interceptors to log requests
    this.addRequestInterceptors();
  }

  addRequestInterceptors() {
    [this.restaurantService, this.orderService, this.deliveryService].forEach(service => {
      service.interceptors.request.use(
        (config) => {
          console.log(`API Request: ${config.method?.toUpperCase()} ${config.url}`, config.data);
          return config;
        },
        (error) => {
          console.error('Request error:', error);
          return Promise.reject(error);
        }
      );

      service.interceptors.response.use(
        (response) => {
          console.log(`API Response: ${response.status} ${response.config.url}`, response.data);
          return response;
        },
        (error) => {
          console.error('Response error:', error);
          return Promise.reject(error);
        }
      );
    });
  }

  // Restaurant Service APIs
  async createRestaurant(restaurantData) {
    const response = await this.restaurantService.post('/restaurants', restaurantData);
    return response.data;
  }

  async getRestaurants() {
    const response = await this.restaurantService.get('/restaurants');
    return response.data;
  }

  async getActiveRestaurants() {
    const response = await this.restaurantService.get('/restaurants/active');
    return response.data;
  }

  async updateRestaurantStatus(id, status, correlationId) {
    const response = await this.restaurantService.put(`/restaurants/${id}/status`, {
      status,
      correlationId
    });
    return response.data;
  }

  async addMenuItem(restaurantId, menuItemData) {
    const response = await this.restaurantService.post(`/restaurants/${restaurantId}/menu-items`, menuItemData);
    return response.data;
  }

  async getMenuItems(restaurantId) {
    const response = await this.restaurantService.get(`/restaurants/${restaurantId}/menu-items`);
    return response.data;
  }

  async getRestaurantEvents(restaurantId) {
    const response = await this.restaurantService.get(`/restaurants/${restaurantId}/events`);
    return response.data;
  }

  async getEventsByType(eventType) {
    const response = await this.restaurantService.get(`/restaurants/events/type/${eventType}`);
    return response.data;
  }

  async getEventsByCorrelationId(correlationId) {
    const response = await this.restaurantService.get(`/restaurants/events/correlation/${correlationId}`);
    return response.data;
  }

  // Order Service APIs
  async createOrder(orderData) {
    const response = await this.orderService.post('/orders', orderData);
    return response.data;
  }

  async getOrders() {
    const response = await this.orderService.get('/orders');
    return response.data;
  }

  async getOrdersByStatus(status) {
    const response = await this.orderService.get(`/orders/status/${status}`);
    return response.data;
  }

  async updateOrderStatus(orderId, status) {
    const response = await this.orderService.put(`/orders/${orderId}/status`, { status });
    return response.data;
  }

  async cancelOrder(orderId) {
    const response = await this.orderService.put(`/orders/${orderId}/cancel`);
    return response.data;
  }

  async getOrderSagas(orderId) {
    const response = await this.orderService.get(`/orders/${orderId}/saga`);
    return response.data;
  }

  async getAllSagas() {
    const response = await this.orderService.get('/orders/sagas');
    return response.data;
  }

  async getSagasByStatus(status) {
    const response = await this.orderService.get(`/orders/sagas/status/${status}`);
    return response.data;
  }

  // Delivery Service APIs
  async getDeliveries() {
    const response = await this.deliveryService.get('/deliveries');
    return response.data;
  }

  async getDeliveriesByStatus(status) {
    const response = await this.deliveryService.get(`/deliveries/status/${status}`);
    return response.data;
  }

  async updateDeliveryStatus(deliveryId, status) {
    const response = await this.deliveryService.put(`/deliveries/${deliveryId}/status`, { status });
    return response.data;
  }

  async createDriver(driverData) {
    const response = await this.deliveryService.post('/deliveries/drivers', driverData);
    return response.data;
  }

  async getDrivers() {
    const response = await this.deliveryService.get('/deliveries/drivers');
    return response.data;
  }

  async getDriversByStatus(status) {
    const response = await this.deliveryService.get(`/deliveries/drivers/status/${status}`);
    return response.data;
  }
}

export default new ApiService();
