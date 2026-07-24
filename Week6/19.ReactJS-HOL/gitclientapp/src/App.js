import React, { useEffect, useState } from 'react';
import GitClient from './GitClient';
import './App.css';

const gitClient = new GitClient();

export default function App() {
  const [repos, setRepos] = useState([]);
  const [error, setError] = useState(null);

  useEffect(() => {
    gitClient.getRepositories('octocat')
      .then(setRepos)
      .catch(() => setError('Unable to fetch repositories'));
  }, []);

  return (
    <div className="app">
      <h1>Git Client App</h1>
      {error && <p className="error">{error}</p>}
      <ul>
        {repos.map((repo, index) => (
          <li key={index}>{repo}</li>
        ))}
      </ul>
    </div>
  );
}
