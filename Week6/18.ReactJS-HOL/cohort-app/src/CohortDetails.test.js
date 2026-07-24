import React from 'react';
import { render, screen } from '@testing-library/react';
import CohortDetails from './CohortDetails';
import { CohortData } from './Cohort';

describe('Cohort Details Component', () => {
  test('renders without crashing', () => {
    render(<CohortDetails cohort={CohortData[0]} />);
  });

  test('displays the cohort code', () => {
    render(<CohortDetails cohort={CohortData[0]} />);
    expect(screen.getByText(/COH001/i)).toBeInTheDocument();
  });

  test('matches snapshot', () => {
    const { asFragment } = render(<CohortDetails cohort={CohortData[0]} />);
    expect(asFragment()).toMatchSnapshot();
  });
});
