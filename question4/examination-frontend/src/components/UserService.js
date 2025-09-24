import React, { useState } from 'react';
import ApiService from '../services/ApiService';
import PayloadViewer from './PayloadViewer';

const UserService = () => {
  const [responses, setResponses] = useState({});
  const [loading, setLoading] = useState({});
  const [username, setUsername] = useState('john_doe');
  const [password, setPassword] = useState('password');
  const [userId, setUserId] = useState('1');
  const [role, setRole] = useState('STUDENT');
  const [newUser, setNewUser] = useState({
    username: 'test_user',
    email: 'test@example.com',
    fullName: 'Test User',
    role: 'STUDENT'
  });

  const handleApiCall = async (operation, apiCall, requestData = null) => {
    setLoading(prev => ({ ...prev, [operation]: true }));
    try {
      const response = await apiCall();
      setResponses(prev => ({ 
        ...prev, 
        [operation]: { request: requestData, response } 
      }));
    } catch (error) {
      setResponses(prev => ({ 
        ...prev, 
        [operation]: { 
          request: requestData, 
          response: { success: false, error: error.message } 
        } 
      }));
    } finally {
      setLoading(prev => ({ ...prev, [operation]: false }));
    }
  };

  return (
    <div style={{ padding: '20px' }}>
      <h2 style={{ color: '#9c27b0', borderBottom: '2px solid #9c27b0', paddingBottom: '10px' }}>
        User Service (Retry Pattern)
      </h2>
      
      <div style={{ marginBottom: '20px' }}>
        <div style={{ marginBottom: '10px' }}>
          <input 
            type="text" 
            value={username} 
            onChange={(e) => setUsername(e.target.value)}
            placeholder="Username"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <input 
            type="password" 
            value={password} 
            onChange={(e) => setPassword(e.target.value)}
            placeholder="Password"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <button 
            onClick={() => handleApiCall('authenticate', () => ApiService.authenticate(username, password), { username, password: '***' })}
            disabled={loading.authenticate}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #9c27b0', backgroundColor: '#9c27b0', color: 'white', cursor: 'pointer' }}
          >
            Authenticate
          </button>
        </div>
        
        <div style={{ marginBottom: '10px' }}>
          <input 
            type="number" 
            value={userId} 
            onChange={(e) => setUserId(e.target.value)}
            placeholder="User ID"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <button 
            onClick={() => handleApiCall('getUserById', () => ApiService.getUserById(userId), { userId })}
            disabled={loading.getUserById}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #9c27b0', backgroundColor: '#9c27b0', color: 'white', cursor: 'pointer' }}
          >
            Get User by ID
          </button>
        </div>
        
        <div style={{ marginBottom: '10px' }}>
          <input 
            type="text" 
            value={newUser.username} 
            onChange={(e) => setNewUser({...newUser, username: e.target.value})}
            placeholder="Username"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <input 
            type="email" 
            value={newUser.email} 
            onChange={(e) => setNewUser({...newUser, email: e.target.value})}
            placeholder="Email"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <input 
            type="text" 
            value={newUser.fullName} 
            onChange={(e) => setNewUser({...newUser, fullName: e.target.value})}
            placeholder="Full Name"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <select 
            value={newUser.role} 
            onChange={(e) => setNewUser({...newUser, role: e.target.value})}
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          >
            <option value="STUDENT">STUDENT</option>
            <option value="INSTRUCTOR">INSTRUCTOR</option>
            <option value="ADMIN">ADMIN</option>
          </select>
          <button 
            onClick={() => handleApiCall('createUser', () => ApiService.createUser(newUser.username, newUser.email, newUser.fullName, newUser.role), newUser)}
            disabled={loading.createUser}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #9c27b0', backgroundColor: '#9c27b0', color: 'white', cursor: 'pointer' }}
          >
            Create User
          </button>
        </div>
        
        <div style={{ marginBottom: '10px' }}>
          <button 
            onClick={() => handleApiCall('getAllUsers', () => ApiService.getAllUsers())}
            disabled={loading.getAllUsers}
            style={{ padding: '8px 15px', marginRight: '5px', borderRadius: '4px', border: '1px solid #9c27b0', backgroundColor: '#9c27b0', color: 'white', cursor: 'pointer' }}
          >
            Get All Users
          </button>
          
          <select 
            value={role} 
            onChange={(e) => setRole(e.target.value)}
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          >
            <option value="STUDENT">STUDENT</option>
            <option value="INSTRUCTOR">INSTRUCTOR</option>
            <option value="ADMIN">ADMIN</option>
          </select>
          <button 
            onClick={() => handleApiCall('getUsersByRole', () => ApiService.getUsersByRole(role), { role })}
            disabled={loading.getUsersByRole}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #9c27b0', backgroundColor: '#9c27b0', color: 'white', cursor: 'pointer' }}
          >
            Get Users by Role
          </button>
        </div>

        <button 
          onClick={() => handleApiCall('userServiceHealth', () => ApiService.getUserServiceHealth())}
          disabled={loading.userServiceHealth}
          style={{ margin: '5px', padding: '10px 15px', borderRadius: '4px', border: '1px solid #4caf50', backgroundColor: '#4caf50', color: 'white', cursor: 'pointer' }}
        >
          Health Check
        </button>
      </div>

      <div>
        {Object.entries(responses).map(([operation, data]) => (
          <PayloadViewer 
            key={operation}
            title={`${operation} - User Service`}
            request={data.request}
            response={data.response}
            isLoading={loading[operation]}
          />
        ))}
      </div>
    </div>
  );
};

export default UserService;
