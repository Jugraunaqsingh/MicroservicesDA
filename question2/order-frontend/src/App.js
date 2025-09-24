import React, { useState } from 'react';
import { Container, Navbar, Nav, Tab, Tabs } from 'react-bootstrap';
import OrderCommands from './components/OrderCommands';
import OrderQueries from './components/OrderQueries';
import PayloadViewer from './components/PayloadViewer';
import './App.css';

function App() {
  const [activeTab, setActiveTab] = useState('commands');
  const [lastResponse, setLastResponse] = useState(null);

  const handleResponseUpdate = (response) => {
    setLastResponse({
      ...response,
      timestamp: new Date().toISOString()
    });
  };

  return (
    <div className="App">
      <Navbar bg="dark" variant="dark" expand="lg" className="mb-4">
        <Container>
          <Navbar.Brand href="#home">
            📦 Order Management System (CQRS)
          </Navbar.Brand>
          <Navbar.Toggle aria-controls="basic-navbar-nav" />
          <Navbar.Collapse id="basic-navbar-nav">
            <Nav className="me-auto">
              <Nav.Link href="#commands" active={activeTab === 'commands'}>
                Commands (Write)
              </Nav.Link>
              <Nav.Link href="#queries" active={activeTab === 'queries'}>
                Queries (Read)
              </Nav.Link>
            </Nav>
          </Navbar.Collapse>
        </Container>
      </Navbar>

      <Container fluid>
        <div className="row">
          <div className="col-md-8">
            <Tabs
              activeKey={activeTab}
              onSelect={(k) => setActiveTab(k)}
              className="mb-3"
            >
              <Tab eventKey="commands" title="🔧 Order Commands (H2 Database)">
                <OrderCommands onResponse={handleResponseUpdate} />
              </Tab>
              <Tab eventKey="queries" title="🔍 Order Queries (MongoDB)">
                <OrderQueries onResponse={handleResponseUpdate} />
              </Tab>
            </Tabs>
          </div>
          <div className="col-md-4">
            <PayloadViewer response={lastResponse} />
          </div>
        </div>
      </Container>
    </div>
  );
}

export default App;
