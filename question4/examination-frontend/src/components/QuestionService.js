import React, { useState } from 'react';
import ApiService from '../services/ApiService';
import PayloadViewer from './PayloadViewer';

const QuestionService = () => {
  const [responses, setResponses] = useState({});
  const [loading, setLoading] = useState({});
  const [questionId, setQuestionId] = useState('1');
  const [subject, setSubject] = useState('Java');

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
      <h2 style={{ color: '#1976d2', borderBottom: '2px solid #1976d2', paddingBottom: '10px' }}>
        Question Service (Circuit Breaker Pattern)
      </h2>
      
      <div style={{ marginBottom: '20px' }}>
        <button 
          onClick={() => handleApiCall('getAllQuestions', () => ApiService.getAllQuestions())}
          disabled={loading.getAllQuestions}
          style={{ margin: '5px', padding: '10px 15px', borderRadius: '4px', border: '1px solid #1976d2', backgroundColor: '#1976d2', color: 'white', cursor: 'pointer' }}
        >
          Get All Questions
        </button>
        
        <div style={{ display: 'inline-block', margin: '5px' }}>
          <input 
            type="number" 
            value={questionId} 
            onChange={(e) => setQuestionId(e.target.value)}
            placeholder="Question ID"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <button 
            onClick={() => handleApiCall('getQuestionById', () => ApiService.getQuestionById(questionId), { questionId })}
            disabled={loading.getQuestionById}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #1976d2', backgroundColor: '#1976d2', color: 'white', cursor: 'pointer' }}
          >
            Get Question by ID
          </button>
        </div>
        
        <div style={{ display: 'inline-block', margin: '5px' }}>
          <select 
            value={subject} 
            onChange={(e) => setSubject(e.target.value)}
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          >
            <option value="Java">Java</option>
            <option value="Spring">Spring</option>
            <option value="Architecture">Architecture</option>
            <option value="Design Patterns">Design Patterns</option>
          </select>
          <button 
            onClick={() => handleApiCall('getQuestionsBySubject', () => ApiService.getQuestionsBySubject(subject), { subject })}
            disabled={loading.getQuestionsBySubject}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #1976d2', backgroundColor: '#1976d2', color: 'white', cursor: 'pointer' }}
          >
            Get Questions by Subject
          </button>
        </div>

        <button 
          onClick={() => handleApiCall('questionServiceHealth', () => ApiService.getQuestionServiceHealth())}
          disabled={loading.questionServiceHealth}
          style={{ margin: '5px', padding: '10px 15px', borderRadius: '4px', border: '1px solid #4caf50', backgroundColor: '#4caf50', color: 'white', cursor: 'pointer' }}
        >
          Health Check
        </button>
      </div>

      <div>
        {Object.entries(responses).map(([operation, data]) => (
          <PayloadViewer 
            key={operation}
            title={`${operation} - Question Service`}
            request={data.request}
            response={data.response}
            isLoading={loading[operation]}
          />
        ))}
      </div>
    </div>
  );
};

export default QuestionService;
