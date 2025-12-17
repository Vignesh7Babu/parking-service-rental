import { BrowserRouter, Routes, Route } from "react-router-dom";
import Login from "./components/Login";
import Dashboard from "./components/Dashboard";
import ConsumerDashboard from "./components/ConsumerDashboard";
import SearchParking from "./components/SearchParking";
import ProtectedRoute from "./components/ProtectedRoute";
import AddParking from "./components/AddParking";
import Signup from "./components/Signup";


function App() {
  return (
    <BrowserRouter>
      <Routes>

        {/* Public */}
        <Route path="/" element={<Login />} />

        {/* HOST */}
        <Route
          path="/dashboard"
          element={
            <ProtectedRoute role="HOST">
              <Dashboard />
            </ProtectedRoute>
          }
        />

        {/* CONSUMER */}
        <Route
          path="/consumer"
          element={
            <ProtectedRoute role="CONSUMER">
              <ConsumerDashboard />
            </ProtectedRoute>
          }
        />

        {/* Search (public or consumer – your choice) */}
		<Route
		  path="/search"
		  element={
		    <ProtectedRoute role="CONSUMER">
		      <SearchParking />
		    </ProtectedRoute>
		  }
		/>
		<Route
		  path="/add-parking"
		  element={
		    <ProtectedRoute role="HOST">
		      <AddParking />
		    </ProtectedRoute>
		  }
		/>
		<Route path="/signup" element={<Signup/>}/>


      </Routes>
    </BrowserRouter>
  );
}

export default App;
