import React, { useState } from "react";
import { saveQuestion } from "../services/QuestionService";
 
function AskQuestion() {
 
  const [question, setQuestion] = useState({
 
    title: "",
    description: "",
    tag: ""
  });
 
  const handleSubmit = () => {
    if(question.title.trim() === ""){
      alert("Title cannot be empty");
      return;
    }
    if(question.description.trim() === ""){
      alert("Description required");
      return;
    }
    if(question.tag.trim() === ""){
      alert("Tag is required");
      return;
    }
 
    saveQuestion(question)
 
      .then(() => {
 
        alert("Question Submitted Successfully");
      })
 
      .catch(() => {
 
        alert("Error while submitting");
      });
  };
 
  return (
 
    <div className="container mt-5">
 
      <h2>Ask Technical Question</h2>
 
      <input
        className="form-control"
        placeholder="Question Title"
 
        onChange={(e) =>
          setQuestion({
            ...question,
            title: e.target.value
          })
        }
      />
 
      <br />
 
      <textarea
        className="form-control"
        placeholder="Question Description"
 
        onChange={(e) =>
          setQuestion({
            ...question,
            description: e.target.value
          })
        }
      >
      </textarea>
 
      <br />
 
      <input
        className="form-control"
        placeholder="Enter Tag (java/react/sql)"
 
        onChange={(e) =>
          setQuestion({
            ...question,
            tag: e.target.value
          })
        }
      />
 
      <br />
 
      <button
        className="btn btn-primary"
        onClick={handleSubmit}
      >
 
        Submit Question
 
      </button>
 
    </div>
  );
}
 
export default AskQuestion;
 