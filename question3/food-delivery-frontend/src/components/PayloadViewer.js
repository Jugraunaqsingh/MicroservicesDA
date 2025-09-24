import React from 'react';

const PayloadViewer = ({ title, data, className = '' }) => {
  const formatPayload = (obj) => {
    try {
      return JSON.stringify(obj, null, 2);
    } catch (error) {
      return String(obj);
    }
  };

  return (
    <div className={`payload-section ${className}`}>
      <h4>{title}</h4>
      <div className="payload-viewer">
        {formatPayload(data)}
      </div>
    </div>
  );
};

export default PayloadViewer;
