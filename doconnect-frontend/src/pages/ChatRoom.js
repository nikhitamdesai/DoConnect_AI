import React, { useState } from "react";
 
function ChatRoom() {
 
  const [message, setMessage] =
    useState("");
 
  const [messages, setMessages] =
    useState([]);
 
  const sendMessage = () => {
 
    if (message !== "") {
 
      setMessages([
        ...messages,
        message
      ]);
 
      setMessage("");
    }
  };
 
  return (
 
    <div className="container mt-5">
 
      <h2>Real Time Discussion Chat</h2>
 
      <input
        className="form-control"
 
        value={message}
 
        placeholder="Type Message"
 
        onChange={(e) =>
          setMessage(e.target.value)
        }
      />
 
      <br />
 
      <button
        className="btn btn-dark"
 
        onClick={sendMessage}
      >
 
        Send Message
 
      </button>
 
      <br /><br />
 
      <div className="card p-3">
 
        {messages.map((msg, index) => (
 
          <p key={index}>
 
            User : {msg}
 
          </p>
        ))}
 
      </div>
 
    </div>
  );
}
 
export default ChatRoom;
 