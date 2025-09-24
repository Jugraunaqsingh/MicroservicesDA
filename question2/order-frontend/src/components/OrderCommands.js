import React, { useState } from 'react';
import { Card, Form, Button, Alert, Row, Col, ButtonGroup } from 'react-bootstrap';
import ApiService from '../services/ApiService';

const OrderCommands = ({ onResponse }) => {
  const [formData, setFormData] = useState({
    customerName: '',
    productName: '',
    quantity: 1,
    price: 0
  });
  const [orderId, setOrderId] = useState('');
  const [status, setStatus] = useState('CONFIRMED');
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState('');
  const [messageType, setMessageType] = useState('');

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  const showMessage = (msg, type) => {
    setMessage(msg);
    setMessageType(type);
    setTimeout(() => {
      setMessage('');
      setMessageType('');
    }, 5000);
  };

  const createOrder = async () => {
    setLoading(true);
    try {
      const response = await ApiService.createOrder(formData);
      onResponse(response);
      showMessage('Order created successfully!', 'success');
      
      // Reset form
      setFormData({
        customerName: '',
        productName: '',
        quantity: 1,
        price: 0
      });
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Failed to create order: ' + error.message, 'danger');
    } finally {
      setLoading(false);
    }
  };

  const updateOrderStatus = async () => {
    setLoading(true);
    try {
      const response = await ApiService.updateOrderStatus(orderId, status);
      onResponse(response);
      showMessage('Order status updated successfully!', 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Failed to update order status: ' + error.message, 'danger');
    } finally {
      setLoading(false);
    }
  };

  const cancelOrder = async () => {
    setLoading(true);
    try {
      const response = await ApiService.cancelOrder(orderId);
      onResponse(response);
      showMessage('Order cancelled successfully!', 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Failed to cancel order: ' + error.message, 'danger');
    } finally {
      setLoading(false);
    }
  };

  const fillSampleData = () => {
    const samples = [
      { customerName: 'John Doe', productName: 'Laptop', quantity: 1, price: 999.99 },
      { customerName: 'Jane Smith', productName: 'Smartphone', quantity: 2, price: 599.99 },
      { customerName: 'Bob Johnson', productName: 'Headphones', quantity: 3, price: 149.99 },
      { customerName: 'Alice Brown', productName: 'Tablet', quantity: 1, price: 449.99 },
      { customerName: 'Charlie Wilson', productName: 'Smart Watch', quantity: 1, price: 299.99 }
    ];
    
    const randomSample = samples[Math.floor(Math.random() * samples.length)];
    setFormData(randomSample);
  };

  return (
    <div>
      {message && (
        <Alert variant={messageType} className="mb-3">
          {message}
        </Alert>
      )}

      {/* Create Order Section */}
      <Card className="form-section">
        <Card.Header>
          <h4>🆕 Create New Order</h4>
        </Card.Header>
        <Card.Body>
          <Row>
            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>Customer Name</Form.Label>
                <Form.Control
                  type="text"
                  name="customerName"
                  value={formData.customerName}
                  onChange={handleInputChange}
                  placeholder="Enter customer name"
                />
              </Form.Group>
            </Col>
            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>Product Name</Form.Label>
                <Form.Control
                  type="text"
                  name="productName"
                  value={formData.productName}
                  onChange={handleInputChange}
                  placeholder="Enter product name"
                />
              </Form.Group>
            </Col>
          </Row>
          <Row>
            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>Quantity</Form.Label>
                <Form.Control
                  type="number"
                  name="quantity"
                  value={formData.quantity}
                  onChange={handleInputChange}
                  min="1"
                />
              </Form.Group>
            </Col>
            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>Price ($)</Form.Label>
                <Form.Control
                  type="number"
                  name="price"
                  value={formData.price}
                  onChange={handleInputChange}
                  step="0.01"
                  min="0"
                />
              </Form.Group>
            </Col>
          </Row>
          <div className="d-flex gap-2">
            <Button
              variant="primary"
              onClick={createOrder}
              disabled={loading || !formData.customerName || !formData.productName}
            >
              {loading ? 'Creating...' : 'Create Order'}
            </Button>
            <Button variant="outline-secondary" onClick={fillSampleData}>
              Fill Sample Data
            </Button>
          </div>
        </Card.Body>
      </Card>

      {/* Update Order Status Section */}
      <Card className="form-section">
        <Card.Header>
          <h4>📝 Update Order Status</h4>
        </Card.Header>
        <Card.Body>
          <Row>
            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>Order ID</Form.Label>
                <Form.Control
                  type="number"
                  value={orderId}
                  onChange={(e) => setOrderId(e.target.value)}
                  placeholder="Enter order ID"
                />
              </Form.Group>
            </Col>
            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>New Status</Form.Label>
                <Form.Select
                  value={status}
                  onChange={(e) => setStatus(e.target.value)}
                >
                  <option value="PENDING">PENDING</option>
                  <option value="CONFIRMED">CONFIRMED</option>
                  <option value="PROCESSING">PROCESSING</option>
                  <option value="SHIPPED">SHIPPED</option>
                  <option value="DELIVERED">DELIVERED</option>
                  <option value="CANCELLED">CANCELLED</option>
                </Form.Select>
              </Form.Group>
            </Col>
          </Row>
          <Button
            variant="warning"
            onClick={updateOrderStatus}
            disabled={loading || !orderId}
          >
            {loading ? 'Updating...' : 'Update Status'}
          </Button>
        </Card.Body>
      </Card>

      {/* Cancel Order Section */}
      <Card className="form-section">
        <Card.Header>
          <h4>❌ Cancel Order</h4>
        </Card.Header>
        <Card.Body>
          <Row>
            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>Order ID to Cancel</Form.Label>
                <Form.Control
                  type="number"
                  value={orderId}
                  onChange={(e) => setOrderId(e.target.value)}
                  placeholder="Enter order ID"
                />
              </Form.Group>
            </Col>
          </Row>
          <Button
            variant="danger"
            onClick={cancelOrder}
            disabled={loading || !orderId}
          >
            {loading ? 'Cancelling...' : 'Cancel Order'}
          </Button>
        </Card.Body>
      </Card>

      {/* Quick Actions */}
      <Card className="form-section">
        <Card.Header>
          <h4>⚡ Quick Actions</h4>
        </Card.Header>
        <Card.Body>
          <p className="text-muted mb-3">Test the Bulkhead pattern by creating multiple orders quickly:</p>
          <ButtonGroup>
            <Button
              variant="outline-primary"
              onClick={() => {
                for (let i = 0; i < 5; i++) {
                  setTimeout(() => {
                    fillSampleData();
                    createOrder();
                  }, i * 500);
                }
              }}
              disabled={loading}
            >
              Create 5 Sample Orders
            </Button>
            <Button
              variant="outline-info"
              onClick={() => {
                for (let i = 0; i < 10; i++) {
                  setTimeout(() => {
                    fillSampleData();
                    createOrder();
                  }, i * 200);
                }
              }}
              disabled={loading}
            >
              Stress Test (10 Orders)
            </Button>
          </ButtonGroup>
        </Card.Body>
      </Card>
    </div>
  );
};

export default OrderCommands;
