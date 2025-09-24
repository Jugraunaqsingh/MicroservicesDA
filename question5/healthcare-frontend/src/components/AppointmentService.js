import React, { useState, useEffect } from 'react';
import ApiService from '../services/ApiService';

function AppointmentService({ onResponse }) {
  const [appointments, setAppointments] = useState([]);
  const [patients, setPatients] = useState([]);
  const [loading, setLoading] = useState(false);
  const [formData, setFormData] = useState({
    patientId: '',
    doctorName: '',
    appointmentTime: '',
    reason: ''
  });
  const [message, setMessage] = useState(null);
  const [selectedAppointment, setSelectedAppointment] = useState(null);
  const [showHistory, setShowHistory] = useState(false);
  const [appointmentHistory, setAppointmentHistory] = useState([]);

  useEffect(() => {
    loadAppointments();
    loadPatients();
  }, []);

  const loadAppointments = async () => {
    setLoading(true);
    const response = await ApiService.getAllAppointments();
    onResponse(response);
    if (response.data && response.data.data) {
      setAppointments(response.data.data);
    }
    setLoading(false);
  };

  const loadPatients = async () => {
    const response = await ApiService.getAllPatients();
    if (response.data && response.data.data) {
      setPatients(response.data.data);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    
    const appointmentData = {
      ...formData,
      patientId: parseInt(formData.patientId),
      appointmentTime: formData.appointmentTime
    };
    
    const response = await ApiService.scheduleAppointment(appointmentData);
    onResponse(response);
    
    if (response.data && response.data.status === 'success') {
      setMessage({ type: 'success', text: 'Appointment scheduled successfully' });
      resetForm();
      loadAppointments();
    } else {
      setMessage({ type: 'error', text: response.data.message || 'Scheduling failed' });
    }
    
    setLoading(false);
  };

  const handleStatusUpdate = async (appointmentId, status, notes) => {
    setLoading(true);
    const response = await ApiService.updateAppointmentStatus(appointmentId, { status, notes });
    onResponse(response);
    
    if (response.data && response.data.status === 'success') {
      setMessage({ type: 'success', text: 'Appointment status updated successfully' });
      loadAppointments();
    } else {
      setMessage({ type: 'error', text: response.data.message || 'Update failed' });
    }
    
    setLoading(false);
  };

  const handleCancel = async (appointmentId, reason) => {
    if (window.confirm('Are you sure you want to cancel this appointment?')) {
      setLoading(true);
      const response = await ApiService.cancelAppointment(appointmentId, reason || 'Cancelled by user');
      onResponse(response);
      
      if (response.data && response.data.status === 'success') {
        setMessage({ type: 'success', text: 'Appointment cancelled successfully' });
        loadAppointments();
      } else {
        setMessage({ type: 'error', text: response.data.message || 'Cancellation failed' });
      }
      
      setLoading(false);
    }
  };

  const showAppointmentHistory = async (appointmentId) => {
    setLoading(true);
    const response = await ApiService.getAppointmentHistory(appointmentId);
    onResponse(response);
    
    if (response.data && response.data.data) {
      setAppointmentHistory(response.data.data);
      setShowHistory(true);
    }
    
    setLoading(false);
  };

  const resetForm = () => {
    setFormData({
      patientId: '',
      doctorName: '',
      appointmentTime: '',
      reason: ''
    });
  };

  const handleInputChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const getStatusBadgeClass = (status) => {
    switch (status) {
      case 'SCHEDULED': return 'status-scheduled';
      case 'COMPLETED': return 'status-completed';
      case 'CANCELLED': return 'status-cancelled';
      default: return 'status-scheduled';
    }
  };

  const getPatientName = (patientId) => {
    const patient = patients.find(p => p.id === patientId);
    return patient ? `${patient.firstName} ${patient.lastName}` : `Patient ID: ${patientId}`;
  };

  return (
    <div>
      <h2>Appointment Management (Event Sourcing)</h2>
      
      {message && (
        <div className={`alert alert-${message.type}`}>
          {message.text}
        </div>
      )}

      <div className="form-container">
        <h3>Schedule New Appointment</h3>
        <form onSubmit={handleSubmit}>
          <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '15px' }}>
            <div className="form-group">
              <label>Patient</label>
              <select
                name="patientId"
                value={formData.patientId}
                onChange={handleInputChange}
                required
              >
                <option value="">Select a patient</option>
                {patients.map(patient => (
                  <option key={patient.id} value={patient.id}>
                    {patient.firstName} {patient.lastName} ({patient.email})
                  </option>
                ))}
              </select>
            </div>
            
            <div className="form-group">
              <label>Doctor Name</label>
              <input
                type="text"
                name="doctorName"
                value={formData.doctorName}
                onChange={handleInputChange}
                required
                placeholder="Dr. Smith"
              />
            </div>
            
            <div className="form-group">
              <label>Appointment Date & Time</label>
              <input
                type="datetime-local"
                name="appointmentTime"
                value={formData.appointmentTime}
                onChange={handleInputChange}
                required
                min={new Date().toISOString().slice(0, 16)}
              />
            </div>
            
            <div className="form-group">
              <label>Reason</label>
              <input
                type="text"
                name="reason"
                value={formData.reason}
                onChange={handleInputChange}
                required
                placeholder="Regular checkup, consultation, etc."
              />
            </div>
          </div>
          
          <button type="submit" className="btn btn-primary" disabled={loading}>
            {loading ? 'Scheduling...' : 'Schedule Appointment'}
          </button>
        </form>
      </div>

      <div className="data-list">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '15px' }}>
          <h3>All Appointments ({appointments.length})</h3>
          <button className="btn btn-primary" onClick={loadAppointments} disabled={loading}>
            {loading ? 'Loading...' : 'Refresh'}
          </button>
        </div>
        
        {loading && <div className="loading">Loading appointments...</div>}
        
        {appointments.map(appointment => (
          <div key={appointment.id} className="data-item">
            <h4>
              {getPatientName(appointment.patientId)} - Dr. {appointment.doctorName}
              <span className={`status-badge ${getStatusBadgeClass(appointment.status)}`}>
                {appointment.status}
              </span>
            </h4>
            <p><strong>Date & Time:</strong> {new Date(appointment.appointmentTime).toLocaleString()}</p>
            <p><strong>Reason:</strong> {appointment.reason}</p>
            {appointment.notes && <p><strong>Notes:</strong> {appointment.notes}</p>}
            <p><strong>Created:</strong> {new Date(appointment.createdAt).toLocaleString()}</p>
            
            <div style={{ marginTop: '10px' }}>
              {appointment.status === 'SCHEDULED' && (
                <>
                  <button 
                    className="btn btn-success" 
                    onClick={() => handleStatusUpdate(appointment.id, 'COMPLETED', 'Appointment completed successfully')}
                    disabled={loading}
                  >
                    Mark Completed
                  </button>
                  <button 
                    className="btn btn-danger" 
                    onClick={() => handleCancel(appointment.id)}
                    disabled={loading}
                  >
                    Cancel
                  </button>
                </>
              )}
              
              <button 
                className="btn btn-secondary" 
                onClick={() => showAppointmentHistory(appointment.id)}
                disabled={loading}
              >
                View History
              </button>
            </div>
          </div>
        ))}
        
        {appointments.length === 0 && !loading && (
          <div className="data-item">
            <p>No appointments found. Schedule a new appointment to get started.</p>
          </div>
        )}
      </div>

      {showHistory && (
        <div className="payload-viewer">
          <div className="payload-header">
            Event History
            <button 
              style={{ float: 'right', background: 'none', border: 'none', fontSize: '18px', cursor: 'pointer' }}
              onClick={() => setShowHistory(false)}
            >
              ×
            </button>
          </div>
          <div className="payload-content">
            {appointmentHistory.map((event, index) => (
              <div key={event.id} style={{ 
                backgroundColor: '#fff', 
                border: '1px solid #ddd', 
                borderRadius: '4px', 
                padding: '10px', 
                marginBottom: '10px' 
              }}>
                <h4>{event.eventType}</h4>
                <p><strong>Timestamp:</strong> {new Date(event.timestamp).toLocaleString()}</p>
                <p><strong>Version:</strong> {event.version}</p>
                <div className="payload-json">
                  {JSON.stringify(JSON.parse(event.eventData), null, 2)}
                </div>
              </div>
            ))}
          </div>
        </div>
      )}
    </div>
  );
}

export default AppointmentService;
