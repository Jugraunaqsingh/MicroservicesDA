import React, { useState } from 'react';

function PayloadViewer({ response }) {
  const [isCollapsed, setIsCollapsed] = useState(false);

  if (!response) {
    return null;
  }

  const formatResponse = (response) => {
    return {
      timestamp: new Date().toISOString(),
      request: {
        method: response.method,
        url: response.url,
        status: response.status,
        statusText: response.statusText
      },
      headers: response.headers,
      data: response.data
    };
  };

  const getStatusColor = (status) => {
    if (status >= 200 && status < 300) return '#28a745';
    if (status >= 400 && status < 500) return '#dc3545';
    if (status >= 500) return '#6f42c1';
    return '#6c757d';
  };

  return (
    <div className="payload-viewer">
      <div 
        className="payload-header" 
        style={{ cursor: 'pointer', userSelect: 'none' }}
        onClick={() => setIsCollapsed(!isCollapsed)}
      >
        <span>API Response Payload</span>
        <span style={{ 
          float: 'right', 
          color: getStatusColor(response.status),
          fontWeight: 'bold'
        }}>
          {response.status} {response.statusText}
        </span>
        <span style={{ float: 'right', marginRight: '10px' }}>
          {isCollapsed ? '▼' : '▲'}
        </span>
      </div>
      
      {!isCollapsed && (
        <div className="payload-content">
          <div style={{ marginBottom: '10px' }}>
            <strong>Method:</strong> {response.method} | 
            <strong> URL:</strong> {response.url} | 
            <strong> Time:</strong> {new Date().toLocaleTimeString()}
          </div>
          
          <div className="payload-json">
            {JSON.stringify(formatResponse(response), null, 2)}
          </div>
        </div>
      )}
    </div>
  );
}

export default PayloadViewer;
