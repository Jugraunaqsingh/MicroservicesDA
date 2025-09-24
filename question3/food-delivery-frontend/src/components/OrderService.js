import React, { useState, useEffect } from 'react';
import ApiService from '../services/ApiService';
import PayloadViewer from './PayloadViewer';

const OrderService = () => {
  const [orders, setOrders] = useState([]);
  const [sagas, setSagas] = useState([]);
  const [restaurants, setRestaurants] = useState([]);
  const [selectedOrder, setSelectedOrder] = useState(null);
  const [lastRequest, setLastRequest] = useState(null);
  const [lastResponse, setLastResponse] = useState(null);

  const [newOrder, setNewOrder] = useState({
    customerId: '',
    restaurantId: '',
    deliveryAddress: '',
    items: [],
    correlationId: ''
  });

  const [newItem, setNewItem] = useState({
    menuItemId: '',
    menuItemName: '',
    price: '',
    quantity: 1,
    notes: ''
  });

  useEffect(() => {
    loadOrders();
    loadSagas();
    loadRestaurants();
  }, []);

  const loadOrders = async () => {
    try {
      const data = await ApiService.getOrders();
      setOrders(data);
      setLastResponse(data);
    } catch (error) {
      console.error('Error loading orders:', error);
    }
  };

  const loadSagas = async () => {
    try {
      const data = await ApiService.getAllSagas();
      setSagas(data);
    } catch (error) {
      console.error('Error loading sagas:', error);
    }
  };

  const loadRestaurants = async () => {
    try {
      const data = await ApiService.getActiveRestaurants();
      setRestaurants(data);
    } catch (error) {
      console.error('Error loading restaurants:', error);
    }
  };

  const handleCreateOrder = async (e) => {
    e.preventDefault();
    try {
      const orderData = {
        ...newOrder,
        restaurantId: parseInt(newOrder.restaurantId),
        correlationId: newOrder.correlationId || generateCorrelationId()
      };
      setLastRequest(orderData);
      const order = await ApiService.createOrder(orderData);
      setLastResponse(order);
      setNewOrder({ customerId: '', restaurantId: '', deliveryAddress: '', items: [], correlationId: '' });
      await loadOrders();
      await loadSagas();
    } catch (error) {
      console.error('Error creating order:', error);
      setLastResponse({ error: error.message });
    }
  };

  const handleAddItem = () => {
    if (newItem.menuItemName && newItem.price) {
      setNewOrder({
        ...newOrder,
        items: [...newOrder.items, {
          ...newItem,
          menuItemId: parseInt(newItem.menuItemId) || Date.now(),
          price: parseFloat(newItem.price),
          quantity: parseInt(newItem.quantity)
        }]
      });
      setNewItem({ menuItemId: '', menuItemName: '', price: '', quantity: 1, notes: '' });
    }
  };

  const handleRemoveItem = (index) => {
    setNewOrder({
      ...newOrder,
      items: newOrder.items.filter((_, i) => i !== index)
    });
  };

  const handleStatusChange = async (orderId, status) => {
    try {
      setLastRequest({ orderId, status });
      const updatedOrder = await ApiService.updateOrderStatus(orderId, status);
      setLastResponse(updatedOrder);
      await loadOrders();
    } catch (error) {
      console.error('Error updating order status:', error);
      setLastResponse({ error: error.message });
    }
  };

  const handleCancelOrder = async (orderId) => {
    try {
      setLastRequest({ orderId, action: 'cancel' });
      await ApiService.cancelOrder(orderId);
      setLastResponse({ message: 'Order cancelled successfully' });
      await loadOrders();
    } catch (error) {
      console.error('Error cancelling order:', error);
      setLastResponse({ error: error.message });
    }
  };

  const loadOrderSagas = async (orderId) => {
    try {
      const data = await ApiService.getOrderSagas(orderId);
      setLastResponse(data);
    } catch (error) {
      console.error('Error loading order sagas:', error);
    }
  };

  const generateCorrelationId = () => {
    return 'corr-' + Date.now() + '-' + Math.random().toString(36).substr(2, 9);
  };

  const getStatusBadgeClass = (status) => {
    switch (status) {
      case 'PENDING': return 'status-badge pending';
      case 'CONFIRMED': return 'status-badge confirmed';
      case 'PREPARING': return 'status-badge pending';
      case 'READY_FOR_PICKUP': return 'status-badge confirmed';
      case 'OUT_FOR_DELIVERY': return 'status-badge pending';
      case 'DELIVERED': return 'status-badge delivered';
      case 'CANCELLED': return 'status-badge cancelled';
      case 'FAILED': return 'status-badge failed';
      default: return 'status-badge';
    }
  };

  const getSagaStatusBadgeClass = (status) => {
    switch (status) {
      case 'STARTED': return 'status-badge pending';
      case 'IN_PROGRESS': return 'status-badge pending';
      case 'COMPLETED': return 'status-badge confirmed';
      case 'FAILED': return 'status-badge failed';
      case 'COMPENSATING': return 'status-badge cancelled';
      case 'COMPENSATED': return 'status-badge cancelled';
      default: return 'status-badge';
    }
  };

  return (
    <div className="service-section">
      <h2>Order Service</h2>
      
      <div className="grid">
        <div>
          <h3>Create Order</h3>
          <form onSubmit={handleCreateOrder}>
            <div className="form-group">
              <label>Customer ID:</label>
              <input
                type="text"
                value={newOrder.customerId}
                onChange={(e) => setNewOrder({...newOrder, customerId: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Restaurant:</label>
              <select
                value={newOrder.restaurantId}
                onChange={(e) => setNewOrder({...newOrder, restaurantId: e.target.value})}
                required
              >
                <option value="">Select Restaurant</option>
                {restaurants.map(restaurant => (
                  <option key={restaurant.id} value={restaurant.id}>
                    {restaurant.name}
                  </option>
                ))}
              </select>
            </div>
            <div className="form-group">
              <label>Delivery Address:</label>
              <input
                type="text"
                value={newOrder.deliveryAddress}
                onChange={(e) => setNewOrder({...newOrder, deliveryAddress: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Correlation ID (optional):</label>
              <input
                type="text"
                value={newOrder.correlationId}
                onChange={(e) => setNewOrder({...newOrder, correlationId: e.target.value})}
                placeholder="Auto-generated if empty"
              />
            </div>
            
            <h4>Order Items</h4>
            <div className="form-group">
              <label>Item Name:</label>
              <input
                type="text"
                value={newItem.menuItemName}
                onChange={(e) => setNewItem({...newItem, menuItemName: e.target.value})}
              />
            </div>
            <div className="form-group">
              <label>Price:</label>
              <input
                type="number"
                step="0.01"
                value={newItem.price}
                onChange={(e) => setNewItem({...newItem, price: e.target.value})}
              />
            </div>
            <div className="form-group">
              <label>Quantity:</label>
              <input
                type="number"
                value={newItem.quantity}
                onChange={(e) => setNewItem({...newItem, quantity: e.target.value})}
              />
            </div>
            <div className="form-group">
              <label>Notes:</label>
              <input
                type="text"
                value={newItem.notes}
                onChange={(e) => setNewItem({...newItem, notes: e.target.value})}
              />
            </div>
            <button type="button" onClick={handleAddItem} className="btn btn-success">Add Item</button>
            
            <div className="order-items">
              {newOrder.items.map((item, index) => (
                <div key={index} className="order-item">
                  <span>{item.menuItemName} - ${item.price} x {item.quantity}</span>
                  <div className="order-item-controls">
                    <button 
                      type="button" 
                      onClick={() => handleRemoveItem(index)}
                      className="btn btn-danger"
                    >
                      Remove
                    </button>
                  </div>
                </div>
              ))}
            </div>
            
            <button 
              type="submit" 
              className="btn" 
              disabled={newOrder.items.length === 0}
            >
              Create Order
            </button>
          </form>
        </div>

        <div>
          <h3>Orders</h3>
          <button onClick={loadOrders} className="btn btn-success">Refresh</button>
          <table className="data-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Customer</th>
                <th>Restaurant</th>
                <th>Total</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {orders.map(order => (
                <tr key={order.id}>
                  <td>{order.id}</td>
                  <td>{order.customerId}</td>
                  <td>{order.restaurantId}</td>
                  <td>${order.totalAmount}</td>
                  <td>
                    <span className={getStatusBadgeClass(order.status)}>
                      {order.status}
                    </span>
                  </td>
                  <td>
                    <button 
                      onClick={() => handleStatusChange(order.id, 'PREPARING')}
                      className="btn btn-warning"
                      disabled={order.status !== 'CONFIRMED'}
                    >
                      Prepare
                    </button>
                    <button 
                      onClick={() => handleStatusChange(order.id, 'DELIVERED')}
                      className="btn btn-success"
                      disabled={order.status !== 'OUT_FOR_DELIVERY'}
                    >
                      Deliver
                    </button>
                    <button 
                      onClick={() => handleCancelOrder(order.id)}
                      className="btn btn-danger"
                      disabled={order.status === 'DELIVERED' || order.status === 'CANCELLED'}
                    >
                      Cancel
                    </button>
                    <button 
                      onClick={() => {
                        setSelectedOrder(order);
                        loadOrderSagas(order.id);
                      }}
                      className="btn"
                    >
                      View Saga
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      <div>
        <h3>Saga Transactions</h3>
        <button onClick={loadSagas} className="btn btn-success">Refresh Sagas</button>
        <table className="data-table">
          <thead>
            <tr>
              <th>Saga ID</th>
              <th>Order ID</th>
              <th>Status</th>
              <th>Current Step</th>
              <th>Created</th>
              <th>Error</th>
            </tr>
          </thead>
          <tbody>
            {sagas.map(saga => (
              <tr key={saga.id}>
                <td>{saga.sagaId}</td>
                <td>{saga.orderId}</td>
                <td>
                  <span className={getSagaStatusBadgeClass(saga.status)}>
                    {saga.status}
                  </span>
                </td>
                <td>{saga.currentStep}</td>
                <td>{new Date(saga.createdAt).toLocaleString()}</td>
                <td>{saga.errorMessage || '-'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <div className="grid">
        {lastRequest && (
          <PayloadViewer 
            title="Last Request" 
            data={lastRequest} 
          />
        )}
        {lastResponse && (
          <PayloadViewer 
            title="Last Response" 
            data={lastResponse} 
          />
        )}
      </div>
    </div>
  );
};

export default OrderService;
