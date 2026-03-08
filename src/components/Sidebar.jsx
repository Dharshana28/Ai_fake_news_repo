import { Link } from "react-router-dom";

export default function Sidebar() {
  return (
    <div className="sidebar">
      <h2 className="logo">AI News Guard</h2>

      <nav>
        <Link to="/">Analyze</Link>
        <Link to="/history">History</Link>
        <Link to="/analytics">Analytics</Link>
        <Link to="/compare">Compare</Link>
      </nav>
    </div>
  );
}