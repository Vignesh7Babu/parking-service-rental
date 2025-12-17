import React, { useState } from "react";

function ConsumerDashboard() {
  const [pincode, setPincode] = useState("");
  const [spaces, setSpaces] = useState([]);

  const searchParking = async () => {
    const res = await fetch(
      `http://localhost:8080/api/search?pincode=${pincode}`
    );
    const data = await res.json();
    setSpaces(data);
  };

  return (
    <div>
      <h2>Search Parking Space</h2>

      <input
        placeholder="Enter Pincode"
        value={pincode}
        onChange={(e) => setPincode(e.target.value)}
      />
      <button onClick={searchParking}>Search</button>

      <hr />

      {spaces.map((s) => (
        <div key={s.id}>
          <p><b>Area:</b> {s.areaName}</p>
          <p><b>Time:</b> {s.availableFrom} - {s.availableTo}</p>
          <p><b>Price:</b> ₹{s.pricePerHour}/hour</p>
          <hr />
        </div>
      ))}
    </div>
  );
}

export default ConsumerDashboard;
