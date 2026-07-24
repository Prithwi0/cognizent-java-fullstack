import { useState } from 'react';
import './App.css';

function GuestPage({ onLogin }) {
  return (
    <div className="card guest-card">
      <h2>Welcome Guest</h2>
      <p>Book your flight tickets by signing in to view your booking options.</p>
      <div className="flight-list">
        <h3>Available Flights</h3>
        <ul>
          <li>Delhi to Mumbai - 08:30 AM</li>
          <li>Bangalore to Hyderabad - 11:15 AM</li>
          <li>Chennai to Kolkata - 05:40 PM</li>
        </ul>
      </div>
      <button className="button" onClick={onLogin}>
        Login to Book
      </button>
    </div>
  );
}

function UserPage({ onLogout }) {
  return (
    <div className="card user-card">
      <h2>Welcome Back</h2>
      <p>Your booking dashboard is ready.</p>
      <div className="booking-summary">
        <h3>Booking Summary</h3>
        <p>Route: Delhi to Mumbai</p>
        <p>Seat: Economy</p>
        <p>Status: Confirmed</p>
      </div>
      <button className="button secondary" onClick={onLogout}>
        Logout
      </button>
    </div>
  );
}

function App() {
  const [isLoggedIn, setIsLoggedIn] = useState(false);

  let pageContent;

  if (isLoggedIn) {
    pageContent = <UserPage onLogout={() => setIsLoggedIn(false)} />;
  } else {
    pageContent = <GuestPage onLogin={() => setIsLoggedIn(true)} />;
  }

  return (
    <div className="app">
      <h1>Ticket Booking App</h1>
      <p className="subtitle">Conditional rendering with React state</p>
      {pageContent}
    </div>
  );
}

export default App;
