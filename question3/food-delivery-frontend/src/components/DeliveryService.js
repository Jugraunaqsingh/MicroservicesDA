import React, { useState, useEffect } from 'react';
import ApiService from '../services/ApiService';
import PayloadViewer from './PayloadViewer';

const DeliveryService = () => {
  const [deliveries, setDeliveries] = useState([]);
  const [drivers, setDrivers] = useState([]);
  const [lastRequest, setLastRequest] = useState(null);
  const [lastResponse, setLastResponse] = useState(null);

  const [newDriver, setNewDriver] = useState({
    name: '',
    email: '',
    phone: '',
    vehicleType: '',
    licensePlate: ''
  });

  useEffect(() => {
    loadDeliveries();
    loadDrivers();
  }, []);

  const loadDeliveries = async () => {
    try {
      const data = await ApiService.getDeliveries();
      setDeliveries(data);
      setLastResponse(data);
    } catch (error) {
      console.error('Error loading deliveries:', error);
    }
  };

  const loadDrivers = async () => {
    try {
      const data = await ApiService.getDrivers();
      setDrivers(data);
    } catch (error) {
      console.error('Error loading drivers:', error);
    }
  };

  const handleCreateDriver = async (e) => {
    e.preventDefault();
    try {
      setLastRequest(newDriver);
      const driver = await ApiService.createDriver(newDriver);
      setLastResponse(driver);
      setNewDriver({ name: '', email: '', phone: '', vehicleType: '', licensePlate: '' });
      await loadDrivers();
    } catch (error) {
      console.error('Error creating driver:', error);
      setLastResponse({ error: error.message });
    }
  };

  const handleStatusChange = async (deliveryId, status) => {
    try {
      setLastRequest({ deliveryId, status });
      const updatedDelivery = await ApiService.updateDeliveryStatus(deliveryId, status);
      setLastResponse(updatedDelivery);
      await loadDeliveries();
      await loadDrivers(); // Refresh drivers as their status might change
    } catch (error) {
      console.error('Error updating delivery status:', error);
      setLastResponse({ error: error.message });
    }
  };

  const getDeliveryStatusBadgeClass = (status) => {
    switch (status) {
      case 'PENDING': return 'status-badge pending';
      case 'ASSIGNED': return 'status-badge confirmed';
      case 'PICKED_UP': return 'status-badge confirmed';
      case 'IN_TRANSIT': return 'status-badge pending';
      case 'DELIVERED': return 'status-badge delivered';
      case 'CANCELLED': return 'status-badge cancelled';
      case 'FAILED': return 'status-badge failed';
      default: return 'status-badge';
    }
  };

  const getDriverStatusBadgeClass = (status) => {
    switch (status) {
      case 'AVAILABLE': return 'status-badge confirmed';
      case 'BUSY': return 'status-badge pending';
      case 'OFFLINE': return 'status-badge cancelled';
      default: return 'status-badge';
    }
  };

  return (
    <div className="service-section">
      <h2>Delivery Service</h2>
      
      <div className="grid">
        <div>
          <h3>Create Driver</h3>
          <form onSubmit={handleCreateDriver}>
            <div className="form-group">
              <label>Name:</label>
              <input
                type="text"
                value={newDriver.name}
                onChange={(e) => setNewDriver({...newDriver, name: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Email:</label>
              <input
                type="email"
                value={newDriver.email}
                onChange={(e) => setNewDriver({...newDriver, email: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Phone:</label>
              <input
                type="text"
                value={newDriver.phone}
                onChange={(e) => setNewDriver({...newDriver, phone: e.target.value})}
                required
              />
            </div>
            <div className="form-group">
              <label>Vehicle Type:</label>
              <select
                value={newDriver.vehicleType}
                onChange={(e) => setNewDriver({...newDriver, vehicleType: e.target.value})}
                required
              >
                <option value="">Select Vehicle Type</option>
                <option value="Motorcycle">Motorcycle</option>
                <option value="Car">Car</option>
                <option value="Bicycle">Bicycle</option>
                <option value="Van">Van</option>
              </select>
            </div>
            <div className="form-group">
              <label>License Plate:</label>
              <input
                type="text"
                value={newDriver.licensePlate}
                onChange={(e) => setNewDriver({...newDriver, licensePlate: e.target.value})}
                required
              />
            </div>
            <button type="submit" className="btn">Create Driver</button>
          </form>
        </div>

        <div>
          <h3>Drivers</h3>
          <button onClick={loadDrivers} className="btn btn-success">Refresh</button>
          <table className="data-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Vehicle</th>
                <th>License Plate</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              {drivers.map(driver => (
                <tr key={driver.id}>
                  <td>{driver.id}</td>
                  <td>{driver.name}</td>
                  <td>{driver.vehicleType}</td>
                  <td>{driver.licensePlate}</td>
                  <td>
                    <span className={getDriverStatusBadgeClass(driver.status)}>
                      {driver.status}
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      <div>
        <h3>Deliveries</h3>
        <button onClick={loadDeliveries} className="btn btn-success">Refresh</button>
        <table className="data-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Order ID</th>
              <th>Driver</th>
              <th>Address</th>
              <th>Status</th>
              <th>Estimated Time</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {deliveries.map(delivery => (
              <tr key={delivery.id}>
                <td>{delivery.id}</td>
                <td>{delivery.orderId}</td>
                <td>{delivery.driverName || 'Unassigned'}</td>
                <td>{delivery.deliveryAddress}</td>
                <td>
                  <span className={getDeliveryStatusBadgeClass(delivery.status)}>
                    {delivery.status}
                  </span>
                </td>
                <td>
                  {delivery.estimatedDeliveryTime ? 
                    new Date(delivery.estimatedDeliveryTime).toLocaleString() : 
                    '-'
                  }
                </td>
                <td>
                  <button 
                    onClick={() => handleStatusChange(delivery.id, 'PICKED_UP')}
                    className="btn btn-warning"
                    disabled={delivery.status !== 'ASSIGNED'}
                  >
                    Pick Up
                  </button>
                  <button 
                    onClick={() => handleStatusChange(delivery.id, 'IN_TRANSIT')}
                    className="btn btn-warning"
                    disabled={delivery.status !== 'PICKED_UP'}
                  >
                    In Transit
                  </button>
                  <button 
                    onClick={() => handleStatusChange(delivery.id, 'DELIVERED')}
                    className="btn btn-success"
                    disabled={delivery.status !== 'IN_TRANSIT'}
                  >
                    Delivered
                  </button>
                  <button 
                    onClick={() => handleStatusChange(delivery.id, 'CANCELLED')}
                    className="btn btn-danger"
                    disabled={delivery.status === 'DELIVERED' || delivery.status === 'CANCELLED'}
                  >
                    Cancel
                  </button>
                </td>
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

export default DeliveryService;
