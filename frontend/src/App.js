import React, { useState } from 'react';
import axios from 'axios';
import './App.css';

function App() {
  const [query, setQuery] = useState('');
  const [loading, setLoading] = useState(false);
  const [response, setResponse] = useState(null);
  const [error, setError] = useState(null);

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    if (!query.trim()) {
      setError('Please enter a query');
      return;
    }

    setLoading(true);
    setError(null);
    setResponse(null);

    try {
      const result = await axios.post('/api/query', {
        userQuery: query
      });
      
      setResponse(result.data);
    } catch (err) {
      setError(err.response?.data?.error || err.message || 'Failed to process query');
    } finally {
      setLoading(false);
    }
  };

  const renderTasksTable = (tasks) => {
    if (!tasks || tasks.length === 0) {
      return <p className="no-results">No tasks found</p>;
    }

    return (
      <div className="table-container">
        <table className="results-table">
          <thead>
            <tr>
              <th>Task Number</th>
              <th>Task Name</th>
              <th>Executor</th>
              <th>Status</th>
              <th>Notes</th>
              <th>Created Date</th>
            </tr>
          </thead>
          <tbody>
            {tasks.map((task, index) => (
              <tr key={index}>
                <td>{task.taskNumber}</td>
                <td>{task.taskName}</td>
                <td>{task.taskExecutorName}</td>
                <td>
                  <span className={`status-badge status-${task.taskStatus.toLowerCase()}`}>
                    {task.taskStatus}
                  </span>
                </td>
                <td>{task.taskNotes}</td>
                <td>{new Date(task.createdDate).toLocaleDateString()}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    );
  };

  const renderHistoryTable = (history) => {
    if (!history || history.length === 0) {
      return <p className="no-results">No history found</p>;
    }

    return (
      <div className="table-container">
        <table className="results-table">
          <thead>
            <tr>
              <th>Task Number</th>
              <th>Action</th>
              <th>Action By</th>
              <th>Old Status</th>
              <th>New Status</th>
              <th>Action Date</th>
              <th>Notes</th>
            </tr>
          </thead>
          <tbody>
            {history.map((item, index) => (
              <tr key={index}>
                <td>{item.taskNumber}</td>
                <td>{item.action}</td>
                <td>{item.actionBy}</td>
                <td>{item.oldStatus || '-'}</td>
                <td>{item.newStatus || '-'}</td>
                <td>{new Date(item.actionDate).toLocaleString()}</td>
                <td>{item.notes}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    );
  };

  const exampleQueries = [
    "Show me all open tasks",
    "Tasks assigned to John Doe",
    "Show completed tasks",
    "History of TASK-001",
    "All tasks in progress",
    "Show all task history"
  ];

  return (
    <div className="App">
      <div className="container">
        <header className="app-header">
          <h1>🤖 JavaAIExample</h1>
          <p>AI-Powered Task Query System</p>
          <p className="subtitle">Ask questions in natural language powered by Phi-3 Mini</p>
        </header>

        <div className="query-section">
          <form onSubmit={handleSubmit}>
            <div className="input-group">
              <input
                type="text"
                value={query}
                onChange={(e) => setQuery(e.target.value)}
                placeholder="Ask about tasks in natural language... e.g., 'Show me all open tasks'"
                className="query-input"
                disabled={loading}
              />
              <button 
                type="submit" 
                className="submit-button"
                disabled={loading}
              >
                {loading ? '⏳ Processing...' : '🔍 Search'}
              </button>
            </div>
          </form>

          <div className="examples">
            <p className="examples-title">Try these examples:</p>
            <div className="example-buttons">
              {exampleQueries.map((exampleQuery, index) => (
                <button
                  key={index}
                  className="example-button"
                  onClick={() => setQuery(exampleQuery)}
                  disabled={loading}
                >
                  {exampleQuery}
                </button>
              ))}
            </div>
          </div>
        </div>

        {error && (
          <div className="error-message">
            <strong>❌ Error:</strong> {error}
          </div>
        )}

        {response && !error && (
          <div className="results-section">
            <div className="response-header">
              <h2>Results</h2>
              <div className="response-meta">
                <span className="badge">
                  {response.resultCount} {response.resultCount === 1 ? 'result' : 'results'}
                </span>
                <span className="badge badge-type">
                  Type: {response.dataType}
                </span>
              </div>
            </div>

            {response.interpretation && (
              <div className="interpretation">
                <strong>🤖 AI Interpretation:</strong>
                <pre>{response.interpretation}</pre>
              </div>
            )}

            {response.dataType === 'tasks' && renderTasksTable(response.data)}
            {response.dataType === 'history' && renderHistoryTable(response.data)}
          </div>
        )}

        <footer className="app-footer">
          <p>Powered by Spring Boot + React + H2 Database + Spring AI + Phi-3 Mini (Ollama)</p>
        </footer>
      </div>
    </div>
  );
}

export default App;
