import React from 'react';
import './SessionOverview.css';

function SessionOverview({ sessions }) {
  const stats = {
    total: sessions.length,
    active: sessions.filter(s => s.status === 'CONNECTED').length,
    waiting: sessions.filter(s => s.status === 'WAITING').length,
    closed: sessions.filter(s => s.status === 'CLOSED').length
  };

  const getStatusColor = (status) => {
    switch (status) {
      case 'CONNECTED':
        return '#4caf50';
      case 'WAITING':
        return '#ff9800';
      case 'CLOSED':
        return '#f44336';
      default:
        return '#999';
    }
  };

  return (
    <div className="overview-container">
      <div className="stats-grid">
        <div className="stat-card">
          <div className="stat-icon" style={{ background: '#667eea' }}>📊</div>
          <div className="stat-info">
            <h3>Total Sessions</h3>
            <p className="stat-number">{stats.total}</p>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon" style={{ background: '#4caf50' }}>✅</div>
          <div className="stat-info">
            <h3>Active</h3>
            <p className="stat-number">{stats.active}</p>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon" style={{ background: '#ff9800' }}>⏳</div>
          <div className="stat-info">
            <h3>Waiting</h3>
            <p className="stat-number">{stats.waiting}</p>
          </div>
        </div>

        <div className="stat-card">
          <div className="stat-icon" style={{ background: '#f44336' }}>✕</div>
          <div className="stat-info">
            <h3>Closed</h3>
            <p className="stat-number">{stats.closed}</p>
          </div>
        </div>
      </div>

      <div className="sessions-table-container">
        <h2>All Sessions</h2>
        {sessions.length === 0 ? (
          <p className="no-data">No sessions yet</p>
        ) : (
          <table className="sessions-table">
            <thead>
              <tr>
                <th>Session ID</th>
                <th>User ID</th>
                <th>Status</th>
                <th>Created</th>
                <th>Duration</th>
              </tr>
            </thead>
            <tbody>
              {sessions.map(session => (
                <tr key={session.id}>
                  <td>#{session.id}</td>
                  <td>{session.userId}</td>
                  <td>
                    <span
                      className="status-tag"
                      style={{ background: getStatusColor(session.status) }}
                    >
                      {session.status}
                    </span>
                  </td>
                  <td>{new Date(session.createdDate).toLocaleString()}</td>
                  <td>
                    {session.closedDate
                      ? Math.round(
                        (new Date(session.closedDate) - new Date(session.createdDate)) / 1000
                      ) + 's'
                      : 'Active'}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
}

export default SessionOverview;
