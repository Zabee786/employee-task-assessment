import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { MemoryRouter } from 'react-router-dom';
import Login from './Login.jsx';
import { AuthProvider } from '../context/AuthContext.jsx';
import api from '../api/client';

const navigate = vi.fn();

vi.mock('../api/client', () => ({
  default: { post: vi.fn() },
}));

vi.mock('react-router-dom', async () => {
  const actual = await vi.importActual('react-router-dom');
  return { ...actual, useNavigate: () => navigate };
});

function renderLogin() {
  return render(
    <MemoryRouter>
      <AuthProvider>
        <Login />
      </AuthProvider>
    </MemoryRouter>
  );
}

describe('Login', () => {
  it('submits credentials and redirects admin', async () => {
    api.post.mockResolvedValue({
      data: { token: 'jwt', role: 'ADMIN', username: 'admin@examgmailple.com', userId: 1, name: 'Admin' },
    });
    const user = userEvent.setup();
    const { container } = renderLogin();

    const inputs = container.querySelectorAll('input[type="email"], input[type="password"]');
    await user.type(inputs[0], 'admin@example.com');
    await user.type(inputs[1], 'password');
    await user.click(screen.getByRole('button', { name: 'Login' }));

    await waitFor(() => expect(navigate).toHaveBeenCalledWith('/admin'));
  });

  it('shows error on failed login', async () => {
    api.post.mockRejectedValue({ response: { data: { message: 'Invalid credentials' } } });
    const user = userEvent.setup();
    const { container } = renderLogin();

    const inputs = container.querySelectorAll('input[type="email"], input[type="password"]');
    await user.type(inputs[0], 'someone@example.com');
    await user.type(inputs[1], 'badpassword');
    await user.click(screen.getByRole('button', { name: 'Login' }));

    expect(await screen.findByText('Invalid credentials')).toBeInTheDocument();
  });
});
