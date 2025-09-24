import React, { useState } from 'react';
import ApiService from '../services/ApiService';
import PayloadViewer from './PayloadViewer';

const ResultService = () => {
  const [responses, setResponses] = useState({});
  const [loading, setLoading] = useState({});
  const [userId, setUserId] = useState('1');
  const [examId, setExamId] = useState('1');
  const [resultId, setResultId] = useState('1');
  const [answers, setAnswers] = useState('{"1": "Programming Language", "2": "Framework"}');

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

  const handleSubmitExam = () => {
    try {
      const parsedAnswers = JSON.parse(answers);
      const requestData = { userId, examId, answers: parsedAnswers };
      handleApiCall('submitExam', () => ApiService.submitExam(userId, examId, parsedAnswers), requestData);
    } catch (error) {
      alert('Invalid JSON format for answers');
    }
  };

  return (
    <div style={{ padding: '20px' }}>
      <h2 style={{ color: '#ff9800', borderBottom: '2px solid #ff9800', paddingBottom: '10px' }}>
        Result Service (Bulkhead Pattern)
      </h2>
      
      <div style={{ marginBottom: '20px' }}>
        <div style={{ marginBottom: '10px' }}>
          <input 
            type="number" 
            value={userId} 
            onChange={(e) => setUserId(e.target.value)}
            placeholder="User ID"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <input 
            type="number" 
            value={examId} 
            onChange={(e) => setExamId(e.target.value)}
            placeholder="Exam ID"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <textarea 
            value={answers} 
            onChange={(e) => setAnswers(e.target.value)}
            placeholder='Answers JSON: {"1": "answer1", "2": "answer2"}'
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px', width: '300px', height: '60px' }}
          />
          <button 
            onClick={handleSubmitExam}
            disabled={loading.submitExam}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #ff9800', backgroundColor: '#ff9800', color: 'white', cursor: 'pointer' }}
          >
            Submit Exam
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
            onClick={() => handleApiCall('getUserResults', () => ApiService.getUserResults(userId), { userId })}
            disabled={loading.getUserResults}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #ff9800', backgroundColor: '#ff9800', color: 'white', cursor: 'pointer' }}
          >
            Get User Results
          </button>
        </div>
        
        <div style={{ marginBottom: '10px' }}>
          <input 
            type="number" 
            value={resultId} 
            onChange={(e) => setResultId(e.target.value)}
            placeholder="Result ID"
            style={{ padding: '8px', marginRight: '5px', border: '1px solid #ddd', borderRadius: '4px' }}
          />
          <button 
            onClick={() => handleApiCall('getResultById', () => ApiService.getResultById(resultId), { resultId })}
            disabled={loading.getResultById}
            style={{ padding: '8px 15px', marginRight: '5px', borderRadius: '4px', border: '1px solid #ff9800', backgroundColor: '#ff9800', color: 'white', cursor: 'pointer' }}
          >
            Get Result by ID
          </button>
          <button 
            onClick={() => handleApiCall('getDetailedReport', () => ApiService.getDetailedReport(resultId), { resultId })}
            disabled={loading.getDetailedReport}
            style={{ padding: '8px 15px', borderRadius: '4px', border: '1px solid #ff9800', backgroundColor: '#ff9800', color: 'white', cursor: 'pointer' }}
          >
            Get Detailed Report
          </button>
        </div>

        <button 
          onClick={() => handleApiCall('resultServiceHealth', () => ApiService.getResultServiceHealth())}
          disabled={loading.resultServiceHealth}
          style={{ margin: '5px', padding: '10px 15px', borderRadius: '4px', border: '1px solid #4caf50', backgroundColor: '#4caf50', color: 'white', cursor: 'pointer' }}
        >
          Health Check
        </button>
      </div>

      <div>
        {Object.entries(responses).map(([operation, data]) => (
          <PayloadViewer 
            key={operation}
            title={`${operation} - Result Service`}
            request={data.request}
            response={data.response}
            isLoading={loading[operation]}
          />
        ))}
      </div>
    </div>
  );
};

export default ResultService;
