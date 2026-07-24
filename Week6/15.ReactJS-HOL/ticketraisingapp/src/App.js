import React, { useState } from 'react';
import './App.css';

export default function App() {
  const [name, setName] = useState('');
  const [complaint, setComplaint] = useState('');

  const handleSubmit = (e) => {
    e.preventDefault();
    if (!name || !complaint) {
      alert('Please provide name and complaint details.');
      return;
    }
    const ref = `REF-${Date.now().toString().slice(-6)}`;
    alert(`Complaint submitted. Reference: ${ref}`);
    setName('');
    setComplaint('');
  };

  return (
    <div className="app">
      <h1>Ticket Raising App</h1>
      <form className="form" onSubmit={handleSubmit}>
        <label>Employee Name</label>
        <input value={name} onChange={(e) => setName(e.target.value)} />

        <label>Complaint Details</label>
        <textarea value={complaint} onChange={(e) => setComplaint(e.target.value)} />

        <button type="submit">Submit</button>
      </form>
    </div>
  );
}
