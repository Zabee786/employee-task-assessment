import { render, screen } from '@testing-library/react';
import { MemoryRouter, Route, Routes } from 'react-router-dom';
import Layout from './Layout.jsx';
import { AuthProvider } from '../context/AuthContext.jsx';

function renderLayout(user) {
  if (user) localStorage.setItem('user', JSON.stringify(user));
  return render(
    <MemoryRouter initialEntries={['/admin']}>
      <AuthProvider>
        <Routes>
          <Route element={<Layout />}>
            <Route path="/admin" element={<div>Dashboard Content</div>} />
            <Route path="/my-tasks" element={<div>My Tasks Content</div>} />
          </Route>
        </Routes>
      </AuthProvider>
    </MemoryRouter>
  );
}

describe('Layout', () => {
  it('shows admin navigation', () => {
    renderLayout({ role: 'ADMIN', name: 'Admin User' });
    expect(screen.getByText('Dashboard Content')).toBeInTheDocument();
    expect(screen.getByText('Employees')).toBeInTheDocument();
    expect(screen.getByText('Tasks')).toBeInTheDocument();
    expect(screen.getByText('Admin User')).toBeInTheDocument();
  });

  it('shows employee navigation', () => {
    renderLayout({ role: 'EMPLOYEE', name: 'Employee User' });
    expect(screen.getByText('My Tasks')).toBeInTheDocument();
    expect(screen.queryByText('Employees')).not.toBeInTheDocument();
  });
});
