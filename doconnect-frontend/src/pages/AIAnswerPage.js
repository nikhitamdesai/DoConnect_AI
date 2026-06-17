import React, { useState } from "react";
 
function AIAnswerPage() {
 
  const [question, setQuestion] =
    useState("");
 
  const [answer, setAnswer] =
    useState("");
 
  const generateAnswer = () => {
 
    if (question.toLowerCase()
        .includes("java")) {
 
      setAnswer(
 
        "AI Suggestion: Learn OOP, Collections, Exception Handling and Spring Boot."
      );
    }
 
    else if (question.toLowerCase()
             .includes("react")) {
 
      setAnswer(
 
        "AI Suggestion: Learn Components, Hooks, State Management and Routing."
      );
    }
 
    else {
 
      setAnswer(
 
        "AI Suggestion: Search official documentation and practice coding."
      );
    }
  };
 
  return (
 
    <div className="container mt-5">
 
      <h2>AI Answer Assistant</h2>
 
      <textarea
        className="form-control"
 
        placeholder="Enter Question"
 
        onChange={(e) =>
          setQuestion(
            e.target.value
          )
        }
      >
      </textarea>
 
      <br />
 
      <button
        className="btn btn-info"
        onClick={generateAnswer}
      >
 
        Generate AI Answer
 
      </button>
 
      <br /><br />
 
      <div className="alert alert-success">
 
        {answer}
 
      </div>
 
    </div>
  );
}
 
export default AIAnswerPage;
 