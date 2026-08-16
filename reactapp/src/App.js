import React, { useState, useEffect } from 'react';
import './App.css';
import ChatWindow from './components/ChatWindow';
import SessionOverview from './components/SessionOverview';

function App() {
  const [activeTab, setActiveTab] = useState('chat');
  const [sessions, setSessions] = useState([]);
  const [currentSession, setCurrentSession] = useState(null);
  const [loading, setLoading] = useState(false);

  const API_BASE_URL = 'http://localhost:8080/api';

  useEffect(() => {
    fetchSessions();
  }, []);

  const fetchSessions = async () => {
    try {
      setLoading(true);
      const response = await fetch(`${API_BASE_URL}/sessions`);
      const data = await response.json();
      setSessions(data);
      if (data.length > 0) {
        setCurrentSession(data[0]);
      }
    } catch (error) {
      console.error('Error fetching sessions:', error);
    } finally {
      setLoading(false);
    }
  };

  const createNewSession = async () => {
    try {
      const newSession = {
        userId: 'user_' + Date.now(),
        agentId: null,
        status: 'WAITING'
      };
      const response = await fetch(`${API_BASE_URL}/sessions`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(newSession)
      });
      const data = await response.json();
      setSessions([...sessions, data]);
      setCurrentSession(data);
    } catch (error) {
      console.error('Error creating session:', error);
    }
  };

  return (
    <div className="app-container">
      <header className="app-header">
        <div className="header-content">
          <h1>💬 Real-Time Chat Support</h1>
          <div className="header-actions">
            <button className="btn-primary" onClick={createNewSession}>
              Start New Chat
            </button>
          </div>
        </div>
      </header>

      <div className="app-content">
        <aside className="sidebar">
          <div className="sessions-panel">
            <h2>Active Sessions</h2>
            <div className="sessions-list">
              {sessions.length === 0 ? (
                <p className="empty-state">No active sessions</p>
              ) : (
                sessions.map(session => (
                  <div
                    key={session.id}
                    className={`session-card ${currentSession?.id === session.id ? 'active' : ''}`}
                    onClick={() => setCurrentSession(session)}
                  >
                    <div className="session-header">
                      <span className={`status-badge ${session.status?.toLowerCase()}`}>
                        {session.status}
                      </span>
                      <small>#{session.id}</small>
                    </div>
                    <p className="session-user">User: {session.userId}</p>
                    <small className="session-time">
                      {new Date(session.createdDate).toLocaleTimeString()}
                    </small>
                  </div>
                ))
              )}
            </div>
          </div>
        </aside>

        <main className="main-content">
          <div className="tabs">
            <button
              className={`tab-button ${activeTab === 'chat' ? 'active' : ''}`}
              onClick={() => setActiveTab('chat')}
            >
              💬 Chat
            </button>
            <button
              className={`tab-button ${activeTab === 'overview' ? 'active' : ''}`}
              onClick={() => setActiveTab('overview')}
            >
              📊 Overview
            </button>
          </div>

          <div className="tab-content">
            {activeTab === 'chat' ? (
              currentSession ? (
                <ChatWindow session={currentSession} apiBaseUrl={API_BASE_URL} />
              ) : (
                <div className="empty-state-container">
                  <p>👋 Select or create a chat session to begin</p>
                  <button className="btn-primary" onClick={createNewSession}>
                    Create New Session
                  </button>
                </div>
              )
            ) : (
              <SessionOverview sessions={sessions} />
            )}
          </div>
        </main>
      </div>
    </div>
  );
}

export default App;
