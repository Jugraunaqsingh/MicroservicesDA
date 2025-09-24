const API_BASE_URL = 'http://localhost:8080';

class ApiService {
  async request(endpoint, options = {}) {
    const url = `${API_BASE_URL}${endpoint}`;
    const config = {
      headers: {
        'Content-Type': 'application/json',
        ...options.headers,
      },
      ...options,
    };

    if (config.body && typeof config.body === 'object') {
      config.body = JSON.stringify(config.body);
    }

    try {
      const response = await fetch(url, config);
      const data = await response.json();
      
      return {
        status: response.status,
        statusText: response.statusText,
        data: data,
        headers: Object.fromEntries(response.headers.entries()),
        url: url,
        method: config.method || 'GET'
      };
    } catch (error) {
      return {
        status: 0,
        statusText: 'Network Error',
        data: { status: 'error', message: error.message },
        headers: {},
        url: url,
        method: config.method || 'GET'
      };
    }
  }

  // Patient Service Methods
  async getAllPatients() {
    return this.request('/api/patients');
  }

  async getPatientById(id) {
    return this.request(`/api/patients/${id}`);
  }

  async createPatient(patientData) {
    return this.request('/api/patients', {
      method: 'POST',
      body: patientData,
    });
  }

  async updatePatient(id, patientData) {
    return this.request(`/api/patients/${id}`, {
      method: 'PUT',
      body: patientData,
    });
  }

  async deletePatient(id) {
    return this.request(`/api/patients/${id}`, {
      method: 'DELETE',
    });
  }

  // Appointment Service Methods
  async getAllAppointments() {
    return this.request('/api/appointments');
  }

  async getAppointmentById(id) {
    return this.request(`/api/appointments/${id}`);
  }

  async scheduleAppointment(appointmentData) {
    return this.request('/api/appointments', {
      method: 'POST',
      body: appointmentData,
    });
  }

  async updateAppointmentStatus(id, statusData) {
    return this.request(`/api/appointments/${id}/status`, {
      method: 'PUT',
      body: statusData,
    });
  }

  async cancelAppointment(id, reason) {
    return this.request(`/api/appointments/${id}`, {
      method: 'DELETE',
      body: { reason },
    });
  }

  async getAppointmentHistory(id) {
    return this.request(`/api/appointments/${id}/history`);
  }
}

export default new ApiService();
