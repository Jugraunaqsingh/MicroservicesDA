import React, { useState, useEffect } from 'react';
import ApiService from '../services/ApiService';

function PatientService({ onResponse }) {
  const [patients, setPatients] = useState([]);
  const [loading, setLoading] = useState(false);
  const [formData, setFormData] = useState({
    firstName: '',
    lastName: '',
    email: '',
    phoneNumber: '',
    dateOfBirth: '',
    medicalHistory: ''
  });
  const [editingId, setEditingId] = useState(null);
  const [message, setMessage] = useState(null);

  useEffect(() => {
    loadPatients();
  }, []);

  const loadPatients = async () => {
    setLoading(true);
    const response = await ApiService.getAllPatients();
    onResponse(response);
    if (response.data && response.data.data) {
      setPatients(response.data.data);
    }
    setLoading(false);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    
    // Ensure date is in proper format (YYYY-MM-DD)
    const submissionData = {
      ...formData,
      dateOfBirth: formData.dateOfBirth // HTML date input already provides YYYY-MM-DD format
    };
    
    let response;
    if (editingId) {
      response = await ApiService.updatePatient(editingId, submissionData);
    } else {
      response = await ApiService.createPatient(submissionData);
    }
    
    onResponse(response);
    
    if (response.data && response.data.status === 'success') {
      setMessage({ type: 'success', text: response.data.message });
      resetForm();
      loadPatients();
    } else {
      setMessage({ type: 'error', text: response.data.message || 'Operation failed' });
    }
    
    setLoading(false);
  };

  const handleEdit = (patient) => {
    setFormData({
      firstName: patient.firstName,
      lastName: patient.lastName,
      email: patient.email,
      phoneNumber: patient.phoneNumber,
      dateOfBirth: patient.dateOfBirth,
      medicalHistory: patient.medicalHistory || ''
    });
    setEditingId(patient.id);
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this patient?')) {
      setLoading(true);
      const response = await ApiService.deletePatient(id);
      onResponse(response);
      
      if (response.data && response.data.status === 'success') {
        setMessage({ type: 'success', text: 'Patient deleted successfully' });
        loadPatients();
      } else {
        setMessage({ type: 'error', text: response.data.message || 'Delete failed' });
      }
      
      setLoading(false);
    }
  };

  const resetForm = () => {
    setFormData({
      firstName: '',
      lastName: '',
      email: '',
      phoneNumber: '',
      dateOfBirth: '',
      medicalHistory: ''
    });
    setEditingId(null);
  };

  const handleInputChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  return (
    <div>
      <h2>Patient Records (CQRS Pattern)</h2>
      
      {message && (
        <div className={`alert alert-${message.type}`}>
          {message.text}
        </div>
      )}

      <div className="form-container">
        <h3>{editingId ? 'Update Patient' : 'Add New Patient'}</h3>
        <form onSubmit={handleSubmit}>
          <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '15px' }}>
            <div className="form-group">
              <label>First Name</label>
              <input
                type="text"
                name="firstName"
                value={formData.firstName}
                onChange={handleInputChange}
                required
              />
            </div>
            
            <div className="form-group">
              <label>Last Name</label>
              <input
                type="text"
                name="lastName"
                value={formData.lastName}
                onChange={handleInputChange}
                required
              />
            </div>
            
            <div className="form-group">
              <label>Email</label>
              <input
                type="email"
                name="email"
                value={formData.email}
                onChange={handleInputChange}
                required
              />
            </div>
            
            <div className="form-group">
              <label>Phone Number</label>
              <input
                type="tel"
                name="phoneNumber"
                value={formData.phoneNumber}
                onChange={handleInputChange}
                required
              />
            </div>
            
            <div className="form-group">
              <label>Date of Birth</label>
              <input
                type="date"
                name="dateOfBirth"
                value={formData.dateOfBirth}
                onChange={handleInputChange}
                required
              />
            </div>
          </div>
          
          <div className="form-group">
            <label>Medical History</label>
            <textarea
              name="medicalHistory"
              value={formData.medicalHistory}
              onChange={handleInputChange}
              placeholder="Enter medical history..."
            />
          </div>
          
          <button type="submit" className="btn btn-primary" disabled={loading}>
            {loading ? 'Saving...' : (editingId ? 'Update Patient' : 'Add Patient')}
          </button>
          
          {editingId && (
            <button type="button" className="btn btn-secondary" onClick={resetForm}>
              Cancel
            </button>
          )}
        </form>
      </div>

      <div className="data-list">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '15px' }}>
          <h3>All Patients ({patients.length})</h3>
          <button className="btn btn-primary" onClick={loadPatients} disabled={loading}>
            {loading ? 'Loading...' : 'Refresh'}
          </button>
        </div>
        
        {loading && <div className="loading">Loading patients...</div>}
        
        {patients.map(patient => (
          <div key={patient.id} className="data-item">
            <h4>{patient.firstName} {patient.lastName}</h4>
            <p><strong>Email:</strong> {patient.email}</p>
            <p><strong>Phone:</strong> {patient.phoneNumber}</p>
            <p><strong>Date of Birth:</strong> {patient.dateOfBirth}</p>
            {patient.medicalHistory && (
              <p><strong>Medical History:</strong> {patient.medicalHistory}</p>
            )}
            <p><strong>Created:</strong> {new Date(patient.createdAt).toLocaleString()}</p>
            
            <div style={{ marginTop: '10px' }}>
              <button 
                className="btn btn-primary" 
                onClick={() => handleEdit(patient)}
                disabled={loading}
              >
                Edit
              </button>
              <button 
                className="btn btn-danger" 
                onClick={() => handleDelete(patient.id)}
                disabled={loading}
              >
                Delete
              </button>
            </div>
          </div>
        ))}
        
        {patients.length === 0 && !loading && (
          <div className="data-item">
            <p>No patients found. Add a new patient to get started.</p>
          </div>
        )}
      </div>
    </div>
  );
}

export default PatientService;
