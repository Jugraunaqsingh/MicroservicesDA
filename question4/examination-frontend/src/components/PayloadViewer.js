import React from 'react';

const PayloadViewer = ({ title, request, response, isLoading }) => {
  return (
    <div style={{ 
      border: '1px solid #ddd', 
      borderRadius: '8px', 
      padding: '15px', 
      margin: '10px 0',
      backgroundColor: '#f9f9f9'
    }}>
      <h4 style={{ margin: '0 0 10px 0', color: '#333' }}>{title}</h4>
      
      {isLoading && (
        <div style={{ 
          padding: '10px', 
          backgroundColor: '#fff3cd', 
          border: '1px solid #ffeaa7',
          borderRadius: '4px',
          color: '#856404',
          marginBottom: '10px'
        }}>
          Loading...
        </div>
      )}

      {request && (
        <div style={{ marginBottom: '10px' }}>
          <strong>Request:</strong>
          <pre style={{ 
            backgroundColor: '#e3f2fd', 
            padding: '10px', 
            borderRadius: '4px',
            margin: '5px 0',
            fontSize: '12px',
            overflow: 'auto'
          }}>
            {JSON.stringify(request, null, 2)}
          </pre>
        </div>
      )}

      {response && (
        <div>
          <strong>Response:</strong>
          <pre style={{ 
            backgroundColor: response.success ? '#e8f5e8' : '#ffebee', 
            padding: '10px', 
            borderRadius: '4px',
            margin: '5px 0',
            fontSize: '12px',
            overflow: 'auto',
            border: `1px solid ${response.success ? '#4caf50' : '#f44336'}`
          }}>
            {JSON.stringify(response, null, 2)}
          </pre>
        </div>
      )}
    </div>
  );
};

export default PayloadViewer;
