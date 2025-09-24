import React, { useState } from 'react';
import PatientService from './components/PatientService';
import AppointmentService from './components/AppointmentService';
import PayloadViewer from './components/PayloadViewer';

function App() {
  const [activeTab, setActiveTab] = useState('patients');
  const [lastResponse, setLastResponse] = useState(null);

  const handleResponse = (response) => {
    setLastResponse(response);
  };

  return (
    <div className="container">
      <h1 style={{ 
        textAlign: 'center', 
        color: '#333', 
        marginBottom: '30px',
        fontSize: '2.5rem',
        fontWeight: '300'
      }}>
        Healthcare Portal
      </h1>
      
      <div className="nav-tabs">
        <button 
          className={`nav-tab ${activeTab === 'patients' ? 'active' : ''}`}
          onClick={() => setActiveTab('patients')}
        >
          Patient Records
        </button>
        <button 
          className={`nav-tab ${activeTab === 'appointments' ? 'active' : ''}`}
          onClick={() => setActiveTab('appointments')}
        >
          Appointments
        </button>
      </div>

      <div className="service-container">
        {activeTab === 'patients' && (
          <PatientService onResponse={handleResponse} />
        )}
        {activeTab === 'appointments' && (
          <AppointmentService onResponse={handleResponse} />
        )}
      </div>

      <PayloadViewer response={lastResponse} />
    </div>
  );
}

export default App;
