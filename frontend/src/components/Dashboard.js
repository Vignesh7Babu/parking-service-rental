import React from "react";
import { Link } from "react-router-dom";

function Dashboard() {
  return (
    <div>
      <h2>Host Dashboard</h2>
      <ul>
        <li><a href="/add-parking">Add Parking Space</a></li>
        <li><a href="/search">Search Parking (public)</a></li>
        <li>
          <button onClick={() => {
            localStorage.clear();
            window.location.href = "/";
          }}>
            Logout
          </button>
        </li>
      </ul>
    </div>
  );
}

export default Dashboard;

