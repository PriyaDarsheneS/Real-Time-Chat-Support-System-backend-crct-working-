import React from 'react';

function MessageList({ messages, currentUserId }) {
  if (messages.length === 0) {
    return (
      <div className="messages-container">
        <div className="empty-messages">
          <p>No messages yet. Start the conversation!</p>
        </div>
      </div>
    );
  }

  const formatTime = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
  };

  const getInitial = (userId) => {
    return userId ? userId.charAt(0).toUpperCase() : 'U';
  };

  return (
    <div className="messages-container">
      {messages.map((msg) => (
        <div
          key={msg.id}
          className={`message ${msg.senderId === currentUserId ? 'sent' : 'received'}`}
        >
          {msg.senderId !== currentUserId && (
            <div className="message-avatar">{getInitial(msg.senderId)}</div>
          )}
          <div className="message-content">
            <div className="message-bubble">{msg.content}</div>
            <div className="message-time">{formatTime(msg.timestamp)}</div>
          </div>
          {msg.senderId === currentUserId && (
            <div className="message-avatar">{getInitial(msg.senderId)}</div>
          )}
        </div>
      ))}
    </div>
  );
}

export default MessageList;
