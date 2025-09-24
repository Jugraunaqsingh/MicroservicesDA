import axios from 'axios';

const QUESTION_SERVICE_URL = 'http://localhost:8081/api/questions';
const RESULT_SERVICE_URL = 'http://localhost:8082/api/results';
const USER_SERVICE_URL = 'http://localhost:8083/api/users';

class ApiService {
  // Question Service APIs
  async getAllQuestions() {
    try {
      const response = await axios.get(QUESTION_SERVICE_URL);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getQuestionById(id) {
    try {
      const response = await axios.get(`${QUESTION_SERVICE_URL}/${id}`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getQuestionsBySubject(subject) {
    try {
      const response = await axios.get(`${QUESTION_SERVICE_URL}/subject/${subject}`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getQuestionServiceHealth() {
    try {
      const response = await axios.get(`${QUESTION_SERVICE_URL}/health`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  // Result Service APIs
  async submitExam(userId, examId, answers) {
    try {
      const response = await axios.post(`${RESULT_SERVICE_URL}/submit?userId=${userId}&examId=${examId}`, answers);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getUserResults(userId) {
    try {
      const response = await axios.get(`${RESULT_SERVICE_URL}/user/${userId}`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getResultById(id) {
    try {
      const response = await axios.get(`${RESULT_SERVICE_URL}/${id}`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getDetailedReport(id) {
    try {
      const response = await axios.get(`${RESULT_SERVICE_URL}/${id}/report`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getResultServiceHealth() {
    try {
      const response = await axios.get(`${RESULT_SERVICE_URL}/health`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  // User Service APIs
  async authenticate(username, password) {
    try {
      const response = await axios.post(`${USER_SERVICE_URL}/authenticate`, { username, password });
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getUserById(id) {
    try {
      const response = await axios.get(`${USER_SERVICE_URL}/${id}`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async createUser(username, email, fullName, role) {
    try {
      const response = await axios.post(USER_SERVICE_URL, { username, email, fullName, role });
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async updateUserStatus(id, status) {
    try {
      const response = await axios.put(`${USER_SERVICE_URL}/${id}/status`, { status });
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getAllUsers() {
    try {
      const response = await axios.get(USER_SERVICE_URL);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getUsersByRole(role) {
    try {
      const response = await axios.get(`${USER_SERVICE_URL}/role/${role}`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }

  async getUserServiceHealth() {
    try {
      const response = await axios.get(`${USER_SERVICE_URL}/health`);
      return { success: true, data: response.data };
    } catch (error) {
      return { success: false, error: error.message, data: error.response?.data };
    }
  }
}

export default new ApiService();
