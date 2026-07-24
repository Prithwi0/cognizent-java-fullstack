import React from 'react';

export default function CohortDetails({ cohort }) {
  return (
    <div>
      <h3>{cohort.code}</h3>
      <p>{cohort.name}</p>
      <p>{cohort.status}</p>
    </div>
  );
}
