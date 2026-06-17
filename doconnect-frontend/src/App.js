import {
 
  BrowserRouter,
 
  Routes,
 
  Route
 
} from "react-router-dom";
 
import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";
import AskQuestion from "./pages/AskQuestion";
import RecommendationPage from "./pages/RecommendationPage";
import AIAnswerPage from "./pages/AIAnswerPage";
import ChatRoom from "./pages/ChatRoom";
import ModerationPage from "./pages/ModerationPage";
import AnalyticsPage from "./pages/AnalyticsPage";
import NotFound from "./pages/NotFound";
 
import NavbarComponent
from "./components/NavbarComponent";
 
function App() {
 
  return (
 
    <BrowserRouter>
 
      <NavbarComponent/>
 
      <Routes>
 
        <Route path="/"
               element={<Login/>}/>
 
        <Route path="/register"
               element={<Register/>}/>
 
        <Route path="/dashboard"
               element={<Dashboard/>}/>
 
        <Route path="/ask"
               element={<AskQuestion/>}/>
 
        <Route path="/recommend"
               element={<RecommendationPage/>}/>
 
        <Route path="/ai-answer"
               element={<AIAnswerPage/>}/>
 
        <Route path="/chat"
               element={<ChatRoom/>}/>
 
        <Route path="/moderation"
               element={<ModerationPage/>}/>
 
        <Route path="/analytics"
               element={<AnalyticsPage/>}/>
 
        <Route path="*"
               element={<NotFound/>}/>
 
      </Routes>
 
    </BrowserRouter>
  );
}
 
export default App;
 