import React, { useState } from "react";
import { getRecommendations }
from "../services/RecommendationService";
 
function RecommendationPage() {
 
  const [tag, setTag] = useState("");
 
  const [recommendations,
         setRecommendations] = useState([]);
 
  const handleSearch = () => {
 
    getRecommendations(tag)
 
      .then((response) => {
 
        setRecommendations(response.data);
      })
 
      .catch(() => {
 
        alert("No recommendations found");
      });
  };
 
  return (
 
    <div className="container mt-5">
 
      <h2>AI Question Recommendation</h2>
 
      <input
        className="form-control"
        placeholder="Enter Tag"
 
        onChange={(e) =>
          setTag(e.target.value)
        }
      />
 
      <br />
 
      <button
        className="btn btn-warning"
        onClick={handleSearch}
      >
 
        Get Recommendations
 
      </button>
 
      <br /><br />
 
      <ul className="list-group">
 
        {recommendations.map((item) => (
 
          <li
            key={item.id}
            className="list-group-item"
          >
 
            {item.recommendedQuestion}
 
          </li>
        ))}
 
      </ul>
 
    </div>
  );
}
 
export default RecommendationPage;
 