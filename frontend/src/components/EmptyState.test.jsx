import { render, screen } from '@testing-library/react';
import EmptyState from './EmptyState.jsx';

describe('EmptyState', () => {
  it('renders default title and message', () => {
    render(<EmptyState />);
    expect(screen.getByText('No data')).toBeInTheDocument();
    expect(screen.getByText('Nothing to display.')).toBeInTheDocument();
  });

  it('renders custom title and message', () => {
    render(<EmptyState title="No tasks" message="Try again later." />);
    expect(screen.getByText('No tasks')).toBeInTheDocument();
    expect(screen.getByText('Try again later.')).toBeInTheDocument();
  });
});
