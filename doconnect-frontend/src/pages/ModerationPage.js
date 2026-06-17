import React, { useState } from "react";
import { checkModeration }
from "../services/ModerationService";
 
function ModerationPage() {
 
  const [content, setContent] =
    useState("");
 
  const [status, setStatus] =
    useState("");
 
  const checkContent = () => {
 
    checkModeration({
 
      content: content
 
    })
 
    .then((response) => {
 
      setStatus(
 
        response.data.status +
 
        " : " +
 
        response.data.flaggedWord
      );
    })
 
    .catch(() => {
 
      alert("Error");
    });
  };
 
  return (
 
    <div className="container mt-5">
 
      <h2>Content Moderation</h2>
 
      <textarea
        className="form-control"
 
        onChange={(e) =>
          setContent(
            e.target.value
          )
        }
      >
      </textarea>
 
      <br />
 
      <button
        className="btn btn-danger"
 
        onClick={checkContent}
      >
 
        Check Content
 
      </button>
 
      <br /><br />
 
      <div className="alert alert-warning">
 
        {status}
 
      </div>
 
    </div>
  );
}
 
export default ModerationPage;
 