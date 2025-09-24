import React, { useState } from 'react';
import './index.css';
import RestaurantService from './components/RestaurantService';
import OrderService from './components/OrderService';
import DeliveryService from './components/DeliveryService';

function App() {
  const [activeTab, setActiveTab] = useState('restaurants');

  const renderActiveComponent = () => {
    switch (activeTab) {
      case 'restaurants':
        return <RestaurantService />;
      case 'orders':
        return <OrderService />;
      case 'deliveries':
        return <DeliveryService />;
      default:
        return <RestaurantService />;
    }
  };

  return (
    <div className="App">
      <header className="header">
        <div className="container">
          <h1>🍔 Food Delivery Microservices Demo</h1>
          <p>Event Sourcing • Saga Pattern • Service Discovery</p>
        </div>
      </header>

      <div className="container">
        <div className="tabs">
          <button 
            className={`tab ${activeTab === 'restaurants' ? 'active' : ''}`}
            onClick={() => setActiveTab('restaurants')}
          >
            🏪 Restaurant Service
          </button>
          <button 
            className={`tab ${activeTab === 'orders' ? 'active' : ''}`}
            onClick={() => setActiveTab('orders')}
          >
            📝 Order Service
          </button>
          <button 
            className={`tab ${activeTab === 'deliveries' ? 'active' : ''}`}
            onClick={() => setActiveTab('deliveries')}
          >
            🚚 Delivery Service
          </button>
        </div>

        {renderActiveComponent()}

        <div className="service-section">
          <h2>📊 System Information</h2>
          <div className="grid">
            <div>
              <h3>Services</h3>
              <ul>
                <li><strong>Eureka Server:</strong> http://localhost:8761</li>
                <li><strong>Restaurant Service:</strong> http://localhost:8081</li>
                <li><strong>Order Service:</strong> http://localhost:8082</li>
                <li><strong>Delivery Service:</strong> http://localhost:8083</li>
                <li><strong>Kafka UI:</strong> http://localhost:8090</li>
              </ul>
            </div>
            <div>
              <h3>Design Patterns Implemented</h3>
              <ul>
                <li><strong>Event Sourcing:</strong> Restaurant events are stored and can be replayed</li>
                <li><strong>Saga Pattern:</strong> Order processing uses choreography-based saga</li>
                <li><strong>Service Discovery:</strong> Services register with Eureka</li>
                <li><strong>CQRS:</strong> Separate read/write models in services</li>
                <li><strong>Event-Driven Architecture:</strong> Services communicate via Kafka events</li>
              </ul>
            </div>
          </div>
          <div>
            <h3>Features</h3>
            <div className="grid">
              <div>
                <h4>Restaurant Service</h4>
                <ul>
                  <li>Create and manage restaurants</li>
                  <li>Add menu items</li>
                  <li>Change restaurant status</li>
                  <li>Event sourcing for all operations</li>
                  <li>View event history</li>
                </ul>
              </div>
              <div>
                <h4>Order Service</h4>
                <ul>
                  <li>Create orders with multiple items</li>
                  <li>Saga orchestration for order processing</li>
                  <li>Track saga state and steps</li>
                  <li>Handle failures and compensation</li>
                  <li>Real-time order status updates</li>
                </ul>
              </div>
              <div>
                <h4>Delivery Service</h4>
                <ul>
                  <li>Manage delivery drivers</li>
                  <li>Automatic driver assignment</li>
                  <li>Track delivery status</li>
                  <li>Driver availability management</li>
                  <li>Event-driven coordination</li>
                </ul>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default App;
