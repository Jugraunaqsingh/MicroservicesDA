import React, { useState, useEffect } from 'react';
import { Card, Form, Button, Alert, Row, Col, Badge, ButtonGroup } from 'react-bootstrap';
import ApiService from '../services/ApiService';

const OrderQueries = ({ onResponse }) => {
  const [orders, setOrders] = useState([]);
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedStatus, setSelectedStatus] = useState('');
  const [customerName, setCustomerName] = useState('');
  const [orderId, setOrderId] = useState('');
  const [minAmount, setMinAmount] = useState('');
  const [maxAmount, setMaxAmount] = useState('');
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState('');
  const [messageType, setMessageType] = useState('');

  const showMessage = (msg, type) => {
    setMessage(msg);
    setMessageType(type);
    setTimeout(() => {
      setMessage('');
      setMessageType('');
    }, 3000);
  };

  const getAllOrders = async () => {
    setLoading(true);
    try {
      const response = await ApiService.getAllOrders();
      setOrders(response.data || []);
      onResponse(response);
      showMessage(`Found ${response.data?.length || 0} orders`, 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Failed to fetch orders: ' + error.message, 'danger');
      setOrders([]);
    } finally {
      setLoading(false);
    }
  };

  const getOrderById = async () => {
    setLoading(true);
    try {
      const response = await ApiService.getOrderById(orderId);
      setOrders(response.data ? [response.data] : []);
      onResponse(response);
      showMessage('Order found successfully', 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Order not found', 'warning');
      setOrders([]);
    } finally {
      setLoading(false);
    }
  };

  const getOrdersByCustomer = async () => {
    setLoading(true);
    try {
      const response = await ApiService.getOrdersByCustomer(customerName);
      setOrders(response.data || []);
      onResponse(response);
      showMessage(`Found ${response.data?.length || 0} orders for ${customerName}`, 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Failed to fetch orders: ' + error.message, 'danger');
      setOrders([]);
    } finally {
      setLoading(false);
    }
  };

  const getOrdersByStatus = async () => {
    setLoading(true);
    try {
      const response = await ApiService.getOrdersByStatus(selectedStatus);
      setOrders(response.data || []);
      onResponse(response);
      showMessage(`Found ${response.data?.length || 0} orders with status ${selectedStatus}`, 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Failed to fetch orders: ' + error.message, 'danger');
      setOrders([]);
    } finally {
      setLoading(false);
    }
  };

  const searchOrders = async () => {
    setLoading(true);
    try {
      const response = await ApiService.searchOrders(searchTerm);
      setOrders(response.data || []);
      onResponse(response);
      showMessage(`Found ${response.data?.length || 0} orders matching "${searchTerm}"`, 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Search failed: ' + error.message, 'danger');
      setOrders([]);
    } finally {
      setLoading(false);
    }
  };

  const getRecentOrders = async () => {
    setLoading(true);
    try {
      const response = await ApiService.getRecentOrders();
      setOrders(response.data || []);
      onResponse(response);
      showMessage(`Found ${response.data?.length || 0} recent orders`, 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Failed to fetch recent orders: ' + error.message, 'danger');
      setOrders([]);
    } finally {
      setLoading(false);
    }
  };

  const getOrdersByAmountRange = async () => {
    setLoading(true);
    try {
      const response = await ApiService.getOrdersByAmountRange(minAmount, maxAmount);
      setOrders(response.data || []);
      onResponse(response);
      showMessage(`Found ${response.data?.length || 0} orders in amount range`, 'success');
    } catch (error) {
      onResponse(error.response?.data || { error: error.message });
      showMessage('Failed to fetch orders: ' + error.message, 'danger');
      setOrders([]);
    } finally {
      setLoading(false);
    }
  };

  const getStatusBadgeVariant = (status) => {
    const variants = {
      'PENDING': 'warning',
      'CONFIRMED': 'info',
      'PROCESSING': 'primary',
      'SHIPPED': 'secondary',
      'DELIVERED': 'success',
      'CANCELLED': 'danger'
    };
    return variants[status] || 'secondary';
  };

  useEffect(() => {
    getAllOrders();
  }, []);

  return (
    <div>
      {message && (
        <Alert variant={messageType} className="mb-3">
          {message}
        </Alert>
      )}

      {/* Query Controls */}
      <Card className="form-section">
        <Card.Header>
          <h4>🔍 Query Controls</h4>
        </Card.Header>
        <Card.Body>
          {/* Quick Actions */}
          <div className="mb-4">
            <h6>Quick Queries:</h6>
            <ButtonGroup className="mb-3">
              <Button variant="outline-primary" onClick={getAllOrders} disabled={loading}>
                All Orders
              </Button>
              <Button variant="outline-success" onClick={getRecentOrders} disabled={loading}>
                Recent Orders
              </Button>
            </ButtonGroup>
          </div>

          {/* Search by Term */}
          <Row className="mb-3">
            <Col md={8}>
              <Form.Group>
                <Form.Label>Search Orders</Form.Label>
                <Form.Control
                  type="text"
                  value={searchTerm}
                  onChange={(e) => setSearchTerm(e.target.value)}
                  placeholder="Search by customer name or product name"
                />
              </Form.Group>
            </Col>
            <Col md={4} className="d-flex align-items-end">
              <Button 
                variant="info" 
                onClick={searchOrders} 
                disabled={loading || !searchTerm}
                className="w-100"
              >
                Search
              </Button>
            </Col>
          </Row>

          {/* Get by ID */}
          <Row className="mb-3">
            <Col md={8}>
              <Form.Group>
                <Form.Label>Order ID</Form.Label>
                <Form.Control
                  type="number"
                  value={orderId}
                  onChange={(e) => setOrderId(e.target.value)}
                  placeholder="Enter order ID"
                />
              </Form.Group>
            </Col>
            <Col md={4} className="d-flex align-items-end">
              <Button 
                variant="primary" 
                onClick={getOrderById} 
                disabled={loading || !orderId}
                className="w-100"
              >
                Get by ID
              </Button>
            </Col>
          </Row>

          {/* Get by Customer */}
          <Row className="mb-3">
            <Col md={8}>
              <Form.Group>
                <Form.Label>Customer Name</Form.Label>
                <Form.Control
                  type="text"
                  value={customerName}
                  onChange={(e) => setCustomerName(e.target.value)}
                  placeholder="Enter customer name"
                />
              </Form.Group>
            </Col>
            <Col md={4} className="d-flex align-items-end">
              <Button 
                variant="secondary" 
                onClick={getOrdersByCustomer} 
                disabled={loading || !customerName}
                className="w-100"
              >
                Get by Customer
              </Button>
            </Col>
          </Row>

          {/* Get by Status */}
          <Row className="mb-3">
            <Col md={8}>
              <Form.Group>
                <Form.Label>Order Status</Form.Label>
                <Form.Select
                  value={selectedStatus}
                  onChange={(e) => setSelectedStatus(e.target.value)}
                >
                  <option value="">Select status</option>
                  <option value="PENDING">PENDING</option>
                  <option value="CONFIRMED">CONFIRMED</option>
                  <option value="PROCESSING">PROCESSING</option>
                  <option value="SHIPPED">SHIPPED</option>
                  <option value="DELIVERED">DELIVERED</option>
                  <option value="CANCELLED">CANCELLED</option>
                </Form.Select>
              </Form.Group>
            </Col>
            <Col md={4} className="d-flex align-items-end">
              <Button 
                variant="warning" 
                onClick={getOrdersByStatus} 
                disabled={loading || !selectedStatus}
                className="w-100"
              >
                Get by Status
              </Button>
            </Col>
          </Row>

          {/* Get by Amount Range */}
          <Row className="mb-3">
            <Col md={4}>
              <Form.Group>
                <Form.Label>Min Amount ($)</Form.Label>
                <Form.Control
                  type="number"
                  value={minAmount}
                  onChange={(e) => setMinAmount(e.target.value)}
                  placeholder="0"
                  step="0.01"
                />
              </Form.Group>
            </Col>
            <Col md={4}>
              <Form.Group>
                <Form.Label>Max Amount ($)</Form.Label>
                <Form.Control
                  type="number"
                  value={maxAmount}
                  onChange={(e) => setMaxAmount(e.target.value)}
                  placeholder="1000"
                  step="0.01"
                />
              </Form.Group>
            </Col>
            <Col md={4} className="d-flex align-items-end">
              <Button 
                variant="success" 
                onClick={getOrdersByAmountRange} 
                disabled={loading || !minAmount || !maxAmount}
                className="w-100"
              >
                Get by Amount
              </Button>
            </Col>
          </Row>
        </Card.Body>
      </Card>

      {/* Results */}
      <Card className="form-section">
        <Card.Header className="d-flex justify-content-between align-items-center">
          <h4>📋 Query Results</h4>
          <Badge bg="info">{orders.length} orders</Badge>
        </Card.Header>
        <Card.Body>
          {loading && (
            <div className="text-center py-4">
              <div className="spinner-border" role="status">
                <span className="visually-hidden">Loading...</span>
              </div>
              <p className="mt-2">Loading orders...</p>
            </div>
          )}

          {!loading && orders.length === 0 && (
            <div className="text-center py-4 text-muted">
              <p>No orders found. Try a different query.</p>
            </div>
          )}

          {!loading && orders.length > 0 && (
            <div className="order-grid">
              {orders.map((order, index) => (
                <div key={order.id || index} className="order-item">
                  <div className="order-header">
                    <div className="order-id">
                      Order #{order.orderId || order.id}
                    </div>
                    <Badge 
                      bg={getStatusBadgeVariant(order.status)} 
                      className="status-badge"
                    >
                      {order.status}
                    </Badge>
                  </div>
                  
                  <div className="order-details">
                    <strong>Customer:</strong> {order.customerName}
                  </div>
                  <div className="order-details">
                    <strong>Product:</strong> {order.productName}
                  </div>
                  <div className="order-details">
                    <strong>Quantity:</strong> {order.quantity}
                  </div>
                  <div className="order-details">
                    <strong>Price:</strong> ${order.price}
                  </div>
                  <div className="order-details">
                    <strong>Created:</strong> {new Date(order.createdAt).toLocaleString()}
                  </div>
                  
                  <div className="amount">
                    Total: ${order.totalAmount}
                  </div>
                  
                  {order.customerEmail && (
                    <div className="order-details">
                      <strong>Email:</strong> {order.customerEmail}
                    </div>
                  )}
                </div>
              ))}
            </div>
          )}
        </Card.Body>
      </Card>
    </div>
  );
};

export default OrderQueries;
