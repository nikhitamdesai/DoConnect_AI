import { Link } from "react-router-dom";
 
function Dashboard() {
 
  return (
 
    <div className="container mt-5">
 
      <h2>DoConnect AI Dashboard</h2>
 
      <div className="row">
 
        <div className="col-md-4">
 
          <Link to="/ask"
                className="btn btn-primary w-100">
 
            Ask Question
 
          </Link>
 
        </div>
 
        <div className="col-md-4">
 
          <Link to="/recommend"
                className="btn btn-warning w-100">
 
            AI Recommendations
 
          </Link>
 
        </div>
 
        <div className="col-md-4">
 
          <Link to="/ai-answer"
                className="btn btn-info w-100">
 
            AI Answer Assistant
 
          </Link>
 
        </div>
 
      </div>
 
      <br />
 
      <div className="row">
 
        <div className="col-md-4">
 
          <Link to="/chat"
                className="btn btn-dark w-100">
 
            Chat Room
 
          </Link>
 
        </div>
 
        <div className="col-md-4">
 
          <Link to="/moderation"
                className="btn btn-danger w-100">
 
            Moderation Panel
 
          </Link>
 
        </div>
 
        <div className="col-md-4">
 
          <Link to="/analytics"
                className="btn btn-success w-100">
 
            Analytics Dashboard
 
          </Link>
 
        </div>
 
      </div>
 
    </div>
  );
}
 
export default Dashboard;
 