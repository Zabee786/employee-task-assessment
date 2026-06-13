import { renderHook, act } from '@testing-library/react';
import { AuthProvider, useAuth } from './AuthContext.jsx';
import api from '../api/client';

vi.mock('../api/client', () => ({
  default: { post: vi.fn() },
}));

describe('AuthContext', () => {
  it('login stores user and token', async () => {
    api.post.mockResolvedValue({
      data: { token: 'jwt', role: 'ADMIN', username: 'admin@gmail.com', userId: 1, name: 'Admin' },
    });

    const { result } = renderHook(() => useAuth(), { wrapper: AuthProvider });

    await act(async () => {
      await result.current.login('admin@gmail.com', 'Admin@123');
    });

    expect(result.current.user.role).toBe('ADMIN');
    expect(localStorage.getItem('token')).toBe('jwt');
  });

  it('logout clears session', () => {
    localStorage.setItem('token', 'jwt');
    localStorage.setItem('user', JSON.stringify({ role: 'ADMIN' }));
    delete window.location;
    window.location = { href: '' };

    const { result } = renderHook(() => useAuth(), { wrapper: AuthProvider });

    act(() => result.current.logout());

    expect(localStorage.getItem('token')).toBeNull();
    expect(result.current.user).toBeNull();
  });
});
