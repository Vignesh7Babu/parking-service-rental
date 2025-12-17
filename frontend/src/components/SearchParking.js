import React, { useState } from "react";

function SearchParking() {
  const [pincode, setPincode] = useState("");
  const [results, setResults] = useState([]);

  const searchParking = async () => {
    try {
      const token = localStorage.getItem("token");

      const response = await fetch(
        `http://localhost:8080/api/parking/search?pincode=${pincode}`,
        {
          method: "GET",
          headers: {
            "Authorization": `Bearer ${token}`,
          }
        }
      );

      if (!response.ok) {
        const text = await response.text();
        console.error("Backend error:", text);
        alert("Search failed or unauthorized");
        return;
      }

      const data = await response.json(); // SAFE NOW
      console.log("FULL API RESPONSE", data);

    } catch (err) {
      console.error("Fetch error:", err);
      alert("Something broke in frontend");
    }
  };
  return (
    <div>
      <h2>Search Parking (Consumer)</h2>

      <input
        placeholder="Enter Pincode"
        value={pincode}
        onChange={(e) => setPincode(e.target.value)}
      />
      <button onClick={searchParking}>Search</button>

      <hr />

      {results.length === 0 && <p>No parking spaces found</p>}

      {results.map((p) => (
        <div key={p.id} style={{ border: "1px solid gray", margin: "10px", padding: "10px" }}>
          <p><b>Area:</b> {p.areaName}</p>
          <p><b>Available:</b> {p.availableFrom} - {p.availableTo}</p>
          <p><b>Price/hr:</b> ₹{p.pricePerHour}</p>
          <p><b>Pincode:</b> {p.pincode}</p>
        </div>
      ))}
    </div>
  );
}

export default SearchParking;