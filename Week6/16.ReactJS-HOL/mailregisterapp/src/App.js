import React, { useState } from 'react';
import './App.css';

export default function App() {
  const [form, setForm] = useState({ name: '', email: '', password: '' });
  const [errors, setErrors] = useState({});

  const validate = () => {
    const e = {};
    if (!form.name || form.name.length < 5) e.name = 'Name must be at least 5 characters.';
    if (!form.email || !form.email.includes('@') || !form.email.includes('.')) e.email = 'Enter a valid email.';
    if (!form.password || form.password.length < 8) e.password = 'Password must be at least 8 characters.';
    setErrors(e);
    return Object.keys(e).length === 0;
  };

  const handleSubmit = (ev) => {
    ev.preventDefault();
    if (validate()) {
      alert('Registration successful');
      setForm({ name: '', email: '', password: '' });
    }
  };

  return (
    <div className="app">
      <h1>Mail Register</h1>
      <form onSubmit={handleSubmit} className="form">
        <label>Name</label>
        <input value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} />
        {errors.name && <div className="error">{errors.name}</div>}

        <label>Email</label>
        <input value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
        {errors.email && <div className="error">{errors.email}</div>}

        <label>Password</label>
        <input type="password" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} />
        {errors.password && <div className="error">{errors.password}</div>}

        <button type="submit">Register</button>
      </form>
    </div>
  );
}
