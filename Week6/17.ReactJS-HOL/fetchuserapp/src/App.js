import React, { useEffect, useState } from 'react';
import './App.css';

export default function App() {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  useEffect(() => {
    setLoading(true);
    fetch('https://api.randomuser.me/')
      .then((r) => r.json())
      .then((data) => {
        setUser(data.results[0]);
        setLoading(false);
      })
      .catch((e) => {
        setError('Failed to fetch');
        setLoading(false);
      });
  }, []);

  if (loading) return <div className="app">Loading...</div>;
  if (error) return <div className="app">{error}</div>;

  return (
    <div className="app">
      <h1>Fetch User App</h1>
      {user && (
        <div className="card">
          <img src={user.picture.large} alt="user" />
          <h3>{user.name.title} {user.name.first} {user.name.last}</h3>
        </div>
      )}
    </div>
  );
}
