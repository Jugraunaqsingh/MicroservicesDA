import React, { useState, useEffect } from 'react';
import ApiService from '../services/ApiService';
import PayloadViewer from './PayloadViewer';

const RestaurantService = () => {
  const [restaurants, setRestaurants] = useState([]);
  const [menuItems, setMenuItems] = useState([]);
  const [events, setEvents] = useState([]);
  const [selectedRestaurant, setSelectedRestaurant] = useState(null);
  const [lastRequest, setLastRequest] = useState(null);
  const [lastResponse, setLastResponse] = useState(null);

  const [newRestaurant, setNewRestaurant] = useState({
    name: '',
    address: '',
    phone: '',
    email: '',
    correlationId: ''
  });

  const [newMenuItem, setNewMenuItem] = useState({
    name: '',
    description: '',
    price: '',
    preparationTime: '',
    correlationId: ''
  });

  useEffect(() => {
    loadRestaurants();
  }, []);

  const loadRestaurants = async () => {
    try {
      const data = await ApiService.getRestaurants();
      setRestaurants(data);
      setLastResponse(data);
    } catch (error) {
      console.error('Error loading restaurants:', error);
    }
  };

  const loadMenuItems = async (restaurantId) => {
    try {
      const data = await ApiService.getMenuItems(restaurantId);
      setMenuItems(data);
      setLastResponse(data);
    } catch (error) {
      console.error('Error loading menu items:', error);
    }
  };

  const loadEvents = async (restaurantId) => {
    try {
      const data = await ApiService.getRestaurantEvents(restaurantId);
      setEvents(data);
      setLastResponse(data);
    } catch (error) {
      console.error('Error loading events:', error);
    }
  };

  const handleCreateRestaurant = async (e) => {
    e.preventDefault();
    try {
      setLastRequest(newRestaurant);
      const restaurant = await ApiService.createRestaurant({
        ...newRestaurant,
        correlationId: newRestaurant.correlationId || generateCorrelationId()
      });
      setLastResponse(restaurant);
      setNewRestaurant({ name: '', address: '', phone: '', email: '', correlationId: '' });
      await loadRestaurants();
    } catch (error) {
      console.error('Error creating restaurant:', error);
      setLastResponse({ error: error.message });
    }
  };

  const handleAddMenuItem = async (e) => {
    e.preventDefault();
    if (!selectedRestaurant) return;
    
    try {
      setLastRequest(newMenuItem);
      const menuItem = await ApiService.addMenuItem(selectedRestaurant.id, {
        ...newMenuItem,
        price: parseFloat(newMenuItem.price),
        preparationTime: parseInt(newMenuItem.preparationTime),
        correlationId: newMenuItem.correlationId || generateCorrelationId()
      });
      setLastResponse(menuItem);
      setNewMenuItem({ name: '', description: '', price: '', preparationTime: '', correlationId: '' });
      await loadMenuItems(selectedRestaurant.id);
    } catch (error) {
      console.error('Error adding menu item:', error);
      setLastResponse({ error: error.message });
    }
  };

  const handleStatusChange = async (restaurantId, status) => {
    try {
      const correlationId = generateCorrelationId();
      setLastRequest({ restaurantId, status, correlationId });
      const updatedRestaurant = await ApiService.updateRestaurantStatus(restaurantId, status, correlationId);
      setLastResponse(updatedRestaurant);
      await loadRestaurants();
    } catch (error) {
      console.error('Error updating restaurant status:', error);
      setLastResponse({ error: error.message });
    }
  };

  const generateCorrelationId = () => {
    return 'corr-' + Date.now() + '-' + Math.random().toString(36).substr(2, 9);
  };

  const getStatusBadgeClass = (status) => {
    switch (status) {
      case 'ACTIVE': return 'status-badge active';
      case 'INACTIVE': return 'status-badge pending';
      case 'TEMPORARILY_CLOSED': return 'status-badge cancelled';
      default: return 'status-badge';
    }
  };

  return (
    <div className="service-section">
      <h2>Restaurant Service</h2>
      
      <div className="grid">
        <div>
          <h3>Create Restaurant</h3>
          <form onSubmit={handleCreateRestaurant}>
            <div className="form-group">
              <label>Name:</label>
              <input
                type="text"
                value={newRestaurant.name}
                onChange={(e) => setNewRestaurant({...newRestaurant, name: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Address:</label>
              <input
                type="text"
                value={newRestaurant.address}
                onChange={(e) => setNewRestaurant({...newRestaurant, address: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Phone:</label>
              <input
                type="text"
                value={newRestaurant.phone}
                onChange={(e) => setNewRestaurant({...newRestaurant, phone: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Email:</label>
              <input
                type="email"
                value={newRestaurant.email}
                onChange={(e) => setNewRestaurant({...newRestaurant, email: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Correlation ID (optional):</label>
              <input
                type="text"
                value={newRestaurant.correlationId}
                onChange={(e) => setNewRestaurant({...newRestaurant, correlationId: e.target.value})}
                placeholder="Auto-generated if empty"
              />
            </div>
            <button type="submit" className="btn">Create Restaurant</button>
          </form>
        </div>

        <div>
          <h3>Restaurants</h3>
          <button onClick={loadRestaurants} className="btn btn-success">Refresh</button>
          <table className="data-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Address</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {restaurants.map(restaurant => (
                <tr key={restaurant.id}>
                  <td>{restaurant.id}</td>
                  <td>{restaurant.name}</td>
                  <td>{restaurant.address}</td>
                  <td>
                    <span className={getStatusBadgeClass(restaurant.status)}>
                      {restaurant.status}
                    </span>
                  </td>
                  <td>
                    <button 
                      onClick={() => handleStatusChange(restaurant.id, 'ACTIVE')}
                      className="btn btn-success"
                      disabled={restaurant.status === 'ACTIVE'}
                    >
                      Activate
                    </button>
                    <button 
                      onClick={() => handleStatusChange(restaurant.id, 'TEMPORARILY_CLOSED')}
                      className="btn btn-warning"
                      disabled={restaurant.status === 'TEMPORARILY_CLOSED'}
                    >
                      Close
                    </button>
                    <button 
                      onClick={() => {
                        setSelectedRestaurant(restaurant);
                        loadMenuItems(restaurant.id);
                        loadEvents(restaurant.id);
                      }}
                      className="btn"
                    >
                      Select
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {selectedRestaurant && (
        <div className="grid">
          <div>
            <h3>Add Menu Item to {selectedRestaurant.name}</h3>
            <form onSubmit={handleAddMenuItem}>
              <div className="form-group">
                <label>Name:</label>
                <input
                  type="text"
                  value={newMenuItem.name}
                  onChange={(e) => setNewMenuItem({...newMenuItem, name: e.target.value})}
                  required
                />
              </div>
              <div className="form-group">
                <label>Description:</label>
                <textarea
                  value={newMenuItem.description}
                  onChange={(e) => setNewMenuItem({...newMenuItem, description: e.target.value})}
                />
              </div>
              <div className="form-group">
                <label>Price:</label>
                <input
                  type="number"
                  step="0.01"
                  value={newMenuItem.price}
                  onChange={(e) => setNewMenuItem({...newMenuItem, price: e.target.value})}
                  required
                />
              </div>
              <div className="form-group">
                <label>Preparation Time (minutes):</label>
                <input
                  type="number"
                  value={newMenuItem.preparationTime}
                  onChange={(e) => setNewMenuItem({...newMenuItem, preparationTime: e.target.value})}
                  required
                />
              </div>
              <div className="form-group">
                <label>Correlation ID (optional):</label>
                <input
                  type="text"
                  value={newMenuItem.correlationId}
                  onChange={(e) => setNewMenuItem({...newMenuItem, correlationId: e.target.value})}
                  placeholder="Auto-generated if empty"
                />
              </div>
              <button type="submit" className="btn">Add Menu Item</button>
            </form>
          </div>

          <div>
            <h3>Menu Items</h3>
            <table className="data-table">
              <thead>
                <tr>
                  <th>Name</th>
                  <th>Price</th>
                  <th>Prep Time</th>
                  <th>Status</th>
                </tr>
              </thead>
              <tbody>
                {menuItems.map(item => (
                  <tr key={item.id}>
                    <td>{item.name}</td>
                    <td>${item.price}</td>
                    <td>{item.preparationTime} min</td>
                    <td>
                      <span className={getStatusBadgeClass(item.status)}>
                        {item.status}
                      </span>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

      {selectedRestaurant && events.length > 0 && (
        <div>
          <h3>Events for {selectedRestaurant.name}</h3>
          <table className="data-table">
            <thead>
              <tr>
                <th>Event Type</th>
                <th>Version</th>
                <th>Timestamp</th>
                <th>Correlation ID</th>
              </tr>
            </thead>
            <tbody>
              {events.map(event => (
                <tr key={event.id}>
                  <td>{event.eventType}</td>
                  <td>{event.eventVersion}</td>
                  <td>{new Date(event.timestamp).toLocaleString()}</td>
                  <td>{event.correlationId}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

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

export default RestaurantService;
