import React, { useState } from 'react';
import { Card, Badge, Button, Collapse } from 'react-bootstrap';

const PayloadViewer = ({ response }) => {
  const [showRaw, setShowRaw] = useState(false);

  const formatTimestamp = (timestamp) => {
    if (!timestamp) return 'N/A';
    return new Date(timestamp).toLocaleString();
  };

  const getStatusBadge = (success) => {
    return success ? 
      <Badge bg="success">Success</Badge> : 
      <Badge bg="danger">Error</Badge>;
  };

  const formatJson = (obj) => {
    return JSON.stringify(obj, null, 2);
  };

  const copyToClipboard = (text) => {
    navigator.clipboard.writeText(text);
  };

  if (!response) {
    return (
      <Card className="response-section">
        <Card.Header>
          <h5>📡 API Response</h5>
        </Card.Header>
        <Card.Body>
          <div className="text-center text-muted py-4">
            <p>No response yet. Make an API call to see the response here.</p>
          </div>
        </Card.Body>
      </Card>
    );
  }

  return (
    <Card className="response-section">
      <Card.Header className="d-flex justify-content-between align-items-center">
        <h5>📡 API Response</h5>
        {getStatusBadge(response.success !== false)}
      </Card.Header>
      <Card.Body>
        {/* Response Summary */}
        <div className="mb-3">
          <div className="d-flex justify-content-between align-items-center mb-2">
            <strong>Status:</strong>
            {getStatusBadge(response.success !== false)}
          </div>
          
          {response.message && (
            <div className="mb-2">
              <strong>Message:</strong>
              <div className="text-muted">{response.message}</div>
            </div>
          )}
          
          <div className="mb-2">
            <strong>Timestamp:</strong>
            <div className="text-muted">
              {formatTimestamp(response.timestamp || response.requestTime)}
            </div>
          </div>

          {response.count !== undefined && (
            <div className="mb-2">
              <strong>Count:</strong>
              <Badge bg="info">{response.count}</Badge>
            </div>
          )}
        </div>

        {/* Data Preview */}
        {response.data && (
          <div className="mb-3">
            <strong>Data Preview:</strong>
            <div className="json-viewer mt-2" style={{ maxHeight: '200px' }}>
              {Array.isArray(response.data) ? (
                <div>
                  <Badge bg="secondary">{response.data.length} items</Badge>
                  {response.data.length > 0 && (
                    <div className="mt-2">
                      <strong>First item:</strong>
                      <pre className="mt-1">
                        {formatJson(response.data[0])}
                      </pre>
                    </div>
                  )}
                </div>
              ) : (
                <pre>{formatJson(response.data)}</pre>
              )}
            </div>
          </div>
        )}

        {/* Error Details */}
        {response.error && (
          <div className="mb-3">
            <strong>Error:</strong>
            <div className="text-danger mt-2">
              {response.error}
            </div>
          </div>
        )}

        {/* Toggle Raw Response */}
        <div className="d-flex gap-2 mb-3">
          <Button
            variant="outline-secondary"
            size="sm"
            onClick={() => setShowRaw(!showRaw)}
          >
            {showRaw ? 'Hide' : 'Show'} Raw Response
          </Button>
          <Button
            variant="outline-info"
            size="sm"
            onClick={() => copyToClipboard(formatJson(response))}
          >
            Copy Response
          </Button>
        </div>

        {/* Raw Response */}
        <Collapse in={showRaw}>
          <div>
            <strong>Raw Response:</strong>
            <div className="json-viewer mt-2">
              <pre>{formatJson(response)}</pre>
            </div>
          </div>
        </Collapse>

        {/* Response Stats */}
        <div className="mt-3 pt-3 border-top">
          <div className="row text-center">
            <div className="col">
              <div className="metric-card">
                <span className="metric-number">
                  {response.success !== false ? '✅' : '❌'}
                </span>
                <div className="metric-label">Status</div>
              </div>
            </div>
            {response.count !== undefined && (
              <div className="col">
                <div className="metric-card">
                  <span className="metric-number">{response.count}</span>
                  <div className="metric-label">Records</div>
                </div>
              </div>
            )}
            <div className="col">
              <div className="metric-card">
                <span className="metric-number">
                  {Object.keys(response).length}
                </span>
                <div className="metric-label">Fields</div>
              </div>
            </div>
          </div>
        </div>
      </Card.Body>
    </Card>
  );
};

export default PayloadViewer;
