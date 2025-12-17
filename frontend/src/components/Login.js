import React, { useState } from "react";
import { useNavigate } from "react-router-dom";


function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();


  const handleLogin = async () => {
	 try {
	    const response = await fetch("http://localhost:8080/api/auth/login", {
	      method: "POST",
	      headers: {
	        "Content-Type": "application/json",
	      },
	      body: JSON.stringify({
	        email,
	        password,
	      }),
	    });

	    if (!response.ok) {
	      alert("Login failed");
	      return;
	    }

	    const data = await response.json();

	    // SAVE AUTH DATA
	    localStorage.setItem("token", data.token);
	    localStorage.setItem("role", data.role);

	    console.log("Login success:", data);

	    // ROLE BASED REDIRECT (React way ✅)
	    if (data.role === "HOST") {
	      navigate("/dashboard");
	    } else if (data.role === "CONSUMER") {
	      navigate("/consumer");
	    } else {
	      alert("Unknown role");
	    }

	  } catch (err) {
	    console.error("Network error:", err);
	    alert("Server error");
	  }
	};


  return (
    <div>
      <h3>Login</h3>

      <input
        type="email"
        placeholder="Email"
        value={email}
        onChange={(e) => setEmail(e.target.value)}
      />
      <br /><br />

      <input
        type="password"
        placeholder="Password"
        value={password}
        onChange={(e) => setPassword(e.target.value)}
      />
      <br /><br />

      {/* 👇 BUTTON USES THE LOGIC */}
      <button onClick={handleLogin}>Login</button>
	  <p>
	    New user? <a href="/signup">Signup</a>
	  </p>
    </div>
  );
}

export default Login;
