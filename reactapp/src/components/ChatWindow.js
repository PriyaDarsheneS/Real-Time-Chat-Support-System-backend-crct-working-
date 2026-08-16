import React, { useState, useEffect, useRef } from 'react';
import './ChatWindow.css';
import ChatHeader from './ChatHeader';
import MessageList from './MessageList';
import MessageInput from './MessageInput';

function ChatWindow({ session, apiBaseUrl }) {
  const [messages, setMessages] = useState([]);
  const [agent, setAgent] = useState(null);
  const [loading, setLoading] = useState(false);
  const [sending, setSending] = useState(false);
  const messagesEndRef = useRef(null);

  useEffect(() => {
    fetchMessages();
    fetchAgentStatus();
    const interval = setInterval(() => {
      fetchMessages();
      fetchAgentStatus();
    }, 3000);
    return () => clearInterval(interval);
  }, [session.id]);

  useEffect(() => {
    scrollToBottom();
  }, [messages]);

  const scrollToBottom = () => {
    messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
  };

  const fetchMessages = async () => {
    try {
      setLoading(true);
      const response = await fetch(`${apiBaseUrl}/messages/session/${session.id}`);
      const data = await response.json();
      setMessages(data);
    } catch (error) {
      console.error('Error fetching messages:', error);
    } finally {
      setLoading(false);
    }
  };

  const fetchAgentStatus = async () => {
    try {
      if (session.agentId) {
        const response = await fetch(`${apiBaseUrl}/availability/${session.agentId}`);
        const data = await response.json();
        setAgent(data);
      }
    } catch (error) {
      console.error('Error fetching agent status:', error);
    }
  };

  const handleSendMessage = async (content) => {
    try {
      setSending(true);
      const newMessage = {
        sessionId: session.id,
        senderId: session.userId,
        receiverId: session.agentId || 'SYSTEM',
        content: content,
        messageType: 'TEXT'
      };

      const response = await fetch(`${apiBaseUrl}/messages`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(newMessage)
      });

      if (response.ok) {
        await fetchMessages();
      }
    } catch (error) {
      console.error('Error sending message:', error);
    } finally {
      setSending(false);
    }
  };

  const handleEndChat = async () => {
    try {
      const response = await fetch(`${apiBaseUrl}/sessions/${session.id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ ...session, status: 'CLOSED' })
      });
      if (response.ok) {
        window.location.reload();
      }
    } catch (error) {
      console.error('Error ending chat:', error);
    }
  };

  return (
    <div className="chat-window">
      <ChatHeader
        session={session}
        agent={agent}
        onEndChat={handleEndChat}
      />
      <MessageList messages={messages} currentUserId={session.userId} />
      <div ref={messagesEndRef} />
      <MessageInput onSendMessage={handleSendMessage} isLoading={sending} />
    </div>
  );
}

export default ChatWindow;
