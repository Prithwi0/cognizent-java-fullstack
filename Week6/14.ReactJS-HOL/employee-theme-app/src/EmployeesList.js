import React from 'react';
import EmployeeCard from './EmployeeCard';

const employees = [
  { id: 1, name: 'Arun Kumar', role: 'Developer' },
  { id: 2, name: 'Meera Sharma', role: 'Designer' },
  { id: 3, name: 'Rakesh Gupta', role: 'QA' }
];

export default function EmployeesList() {
  return (
    <div className="employees">
      {employees.map((emp) => (
        <EmployeeCard key={emp.id} employee={emp} />
      ))}
    </div>
  );
}
