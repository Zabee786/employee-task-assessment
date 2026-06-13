import { render, screen } from '@testing-library/react';
import AdminDashboard from './AdminDashboard.jsx';
import { renderWithProviders } from '../test/testUtils.jsx';

describe('AdminDashboard', () => {
  it('renders dashboard links', () => {
    renderWithProviders(<AdminDashboard />, { user: { role: 'ADMIN', name: 'Admin' } });

    expect(screen.getByText('Admin Dashboard')).toBeInTheDocument();
    expect(screen.getByRole('link', { name: /Employees/i })).toBeInTheDocument();
    expect(screen.getByRole('link', { name: /Tasks/i })).toBeInTheDocument();
  });
});
