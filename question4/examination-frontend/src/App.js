import React, { useState } from 'react';
import QuestionService from './components/QuestionService';
import ResultService from './components/ResultService';
import UserService from './components/UserService';
import './App.css';

function App() {
  const [activeTab, setActiveTab] = useState('questions');

  const tabStyle = {
    padding: '12px 24px',
    margin: '0 5px',
    border: 'none',
    borderRadius: '8px 8px 0 0',
    cursor: 'pointer',
    fontSize: '16px',
    fontWeight: 'bold',
    transition: 'all 0.3s ease'
  };

  const activeTabStyle = {
    ...tabStyle,
    backgroundColor: '#1976d2',
    color: 'white',
    borderBottom: '3px solid #1976d2'
  };

  const inactiveTabStyle = {
    ...tabStyle,
    backgroundColor: '#f5f5f5',
    color: '#666',
    borderBottom: '3px solid transparent'
  };

  return (
    <div className="App">
      <header style={{ 
        backgroundColor: '#1976d2', 
        color: 'white', 
        padding: '20px', 
        textAlign: 'center',
        boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
      }}>
        <h1 style={{ margin: 0, fontSize: '2.5em' }}>Online Examination Platform</h1>
        <p style={{ margin: '10px 0 0 0', fontSize: '1.2em', opacity: 0.9 }}>
          Microservices with Resilience Patterns Demo
        </p>
      </header>

      <nav style={{ 
        backgroundColor: '#f8f9fa', 
        padding: '10px 20px',
        boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
      }}>
        <button 
          style={activeTab === 'questions' ? activeTabStyle : inactiveTabStyle}
          onClick={() => setActiveTab('questions')}
        >
          Question Service (Circuit Breaker)
        </button>
        <button 
          style={activeTab === 'results' ? activeTabStyle : inactiveTabStyle}
          onClick={() => setActiveTab('results')}
        >
          Result Service (Bulkhead)
        </button>
        <button 
          style={activeTab === 'users' ? activeTabStyle : inactiveTabStyle}
          onClick={() => setActiveTab('users')}
        >
          User Service (Retry)
        </button>
      </nav>

      <main style={{ 
        maxWidth: '1200px', 
        margin: '0 auto', 
        padding: '20px',
        backgroundColor: 'white'
      }}>
        {activeTab === 'questions' && <QuestionService />}
        {activeTab === 'results' && <ResultService />}
        {activeTab === 'users' && <UserService />}
      </main>

      <footer style={{ 
        backgroundColor: '#f8f9fa', 
        padding: '20px', 
        textAlign: 'center',
        marginTop: '40px',
        borderTop: '1px solid #dee2e6'
      }}>
        <p style={{ margin: 0, color: '#666' }}>
          Resilience Patterns: Circuit Breaker (Question Service) | Bulkhead (Result Service) | Retry (User Service)
        </p>
      </footer>
    </div>
  );
}

export default App;
