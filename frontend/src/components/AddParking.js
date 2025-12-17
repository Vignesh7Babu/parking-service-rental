import React, { useState } from "react";

function AddParking() {
  const [areaName, setAreaName] = useState("");
  const [availableFrom, setAvailableFrom] = useState("");
  const [availableTo, setAvailableTo] = useState("");
  const [pricePerHour, setPricePerHour] = useState("");
  const [pincode, setPincode] = useState("");

  const handleSubmit = async () => {
    const token = localStorage.getItem("token");

    if (!token) {
      alert("Not authorized");
      return;
    }

    const response = await fetch("http://localhost:8080/api/parking/add", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: "Bearer " + token,
      },
      body: JSON.stringify({
        areaName,
        availableFrom,
        availableTo,
        pricePerHour,
        pincode,
      })
    });

    if (!response.ok) {
      alert("Failed to add parking space");
      return;
    }

    alert("Parking space added successfully");
  };

  return (
    <div>
      <h2>Add Parking Space (Host)</h2>

      <input placeholder="Area Name"
        value={areaName}
        onChange={(e) => setAreaName(e.target.value)}
      /><br /><br />

      <input type="time"
        value={availableFrom}
        onChange={(e) => setAvailableFrom(e.target.value)}
      /><br /><br />

      <input type="time"
        value={availableTo}
        onChange={(e) => setAvailableTo(e.target.value)}
      /><br /><br />

      <input placeholder="Price Per Hour"
        value={pricePerHour}
        onChange={(e) => setPricePerHour(e.target.value)}
      /><br /><br />

      <input placeholder="Pincode"
        value={pincode}
        onChange={(e) => setPincode(e.target.value)}
      /><br /><br />

      <button onClick={handleSubmit}>Add Parking</button>
    </div>
  );
}

export default AddParking;
