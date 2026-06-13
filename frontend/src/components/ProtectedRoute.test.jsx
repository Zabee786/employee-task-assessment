import { render, screen } from '@testing-library/react';
import { MemoryRouter, Route, Routes } from 'react-router-dom';
import ProtectedRoute from './ProtectedRoute.jsx';
import { AuthProvider } from '../context/AuthContext.jsx';

function renderRoute(user, roles) {
  if (user) localStorage.setItem('user', JSON.stringify(user));
  return render(
    <MemoryRouter initialEntries={['/protected']}>
      <AuthProvider>
        <Routes>
          <Route path="/login" element={<div>Login Page</div>} />
          <Route path="/unauthorized" element={<div>Unauthorized Page</div>} />
          <Route path="/protected" element={<ProtectedRoute roles={roles}><div>Protected Content</div></ProtectedRoute>} />
        </Routes>
      </AuthProvider>
    </MemoryRouter>
  );
}

describe('ProtectedRoute', () => {
  it('redirects unauthenticated users to login', () => {
    renderRoute(null, ['ADMIN']);
    expect(screen.getByText('Login Page')).toBeInTheDocument();
  });

  it('redirects unauthorized roles', () => {
    renderRoute({ role: 'EMPLOYEE', name: 'Emp' }, ['ADMIN']);
    expect(screen.getByText('Unauthorized Page')).toBeInTheDocument();
  });

  it('renders children for allowed role', () => {
    renderRoute({ role: 'ADMIN', name: 'Admin' }, ['ADMIN']);
    expect(screen.getByText('Protected Content')).toBeInTheDocument();
  });
});
