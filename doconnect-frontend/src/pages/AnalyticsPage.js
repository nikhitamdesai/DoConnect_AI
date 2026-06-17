import React,
{ useEffect, useState }
from "react";
 
import { getAnalytics }
from "../services/AnalyticsService";
 
function AnalyticsPage() {
 
  const [data, setData] =
    useState({
 
      totalUsers: 0,
 
      totalQuestions: 0,
 
      totalMessages: 0,
 
      blockedContent: 0
    });
 
  useEffect(() => {
 
    getAnalytics()
 
      .then((response) => {
 
        setData(response.data);
      })
 
      .catch(() => {
 
        alert("Error loading analytics");
      });
 
  }, []);
 
  return (
 
    <div className="container mt-5">
 
      <h2>Analytics Dashboard</h2>
 
      <div className="row">
 
        <div className="col-md-3">
 
          <div className="card p-3">
 
            <h4>Total Users</h4>
 
            <h2>
 
              {data.totalUsers}
 
            </h2>
 
          </div>
 
        </div>
 
        <div className="col-md-3">
 
          <div className="card p-3">
 
            <h4>Questions</h4>
 
            <h2>
 
              {data.totalQuestions}
 
            </h2>
 
          </div>
 
        </div>
 
        <div className="col-md-3">
 
          <div className="card p-3">
 
            <h4>Messages</h4>
 
            <h2>
 
              {data.totalMessages}
 
            </h2>
 
          </div>
 
        </div>
 
        <div className="col-md-3">
 
          <div className="card p-3">
 
            <h4>Blocked Content</h4>
 
            <h2>
 
              {data.blockedContent}
 
            </h2>
 
          </div>
 
        </div>
 
      </div>
 
    </div>
  );
}
 
export default AnalyticsPage;
 