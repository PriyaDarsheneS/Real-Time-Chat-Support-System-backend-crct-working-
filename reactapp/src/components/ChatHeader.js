import React from 'react';

function ChatHeader({ session, agent, onEndChat }) {
  const getAgentName = () => {
    if (!session.agentId) return 'Waiting for Agent...';
    return agent?.name || 'Support Agent';
  };

  const isAgentOnline = agent?.available === true;

  return (
    <div className="chat-header">
      <div className="chat-header-title">
        <h2>Chat Session #{session.id}</h2>
        <div className="agent-status">
          <div className={`status-indicator ${isAgentOnline ? '' : 'offline'}`}></div>
          <span>{getAgentName()}</span>
          <span style={{ color: isAgentOnline ? '#4caf50' : '#999' }}>
            {isAgentOnline ? 'Online' : 'Offline'}
          </span>
        </div>
      </div>
      <div className="chat-header-actions">
        <button className="btn-end-chat" onClick={onEndChat}>
          End Chat
        </button>
      </div>
    </div>
  );
}

export default ChatHeader;
