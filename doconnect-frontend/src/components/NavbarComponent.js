import { Link }
from "react-router-dom";
 
function NavbarComponent() {
 
  return (
 
    <nav className="navbar
                    navbar-expand-lg
                    navbar-dark
                    bg-dark">
 
      <div className="container-fluid">
 
        <Link className="navbar-brand"
              to="/dashboard">
 
          DoConnect AI
 
        </Link>
 
        <div>
 
          <Link to="/dashboard"
                className="btn btn-light m-1">
 
            Dashboard
 
          </Link>
 
          <Link to="/ask"
                className="btn btn-light m-1">
 
            Ask
 
          </Link>
 
          <Link to="/recommend"
                className="btn btn-light m-1">
 
            Recommend
 
          </Link>
 
          <Link to="/chat"
                className="btn btn-light m-1">
 
            Chat
 
          </Link>
 
          <Link to="/analytics"
                className="btn btn-light m-1">
 
            Analytics
 
          </Link>
 
        </div>
 
      </div>
 
    </nav>
  );
}
 
export default NavbarComponent;
 