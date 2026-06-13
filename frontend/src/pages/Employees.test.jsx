import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import Employees from './Employees.jsx';
import { renderWithProviders } from '../test/testUtils.jsx';
import api from '../api/client';

vi.mock('../api/client', () => ({
  default: { get: vi.fn(), delete: vi.fn() },
}));

describe('Employees', () => {
  it('renders employee list', async () => {
    api.get.mockResolvedValue({
      data: [{ id: 1, name: 'Alice', email: 'alice@test.com', role: 'EMPLOYEE' }],
    });
    renderWithProviders(<Employees />, { user: { role: 'ADMIN', name: 'Admin' } });

    expect(await screen.findByText('Alice')).toBeInTheDocument();
    expect(screen.getByRole('link', { name: 'Edit' })).toHaveAttribute('href', '/admin/employees/1/edit');
  });

  it('shows error when load fails', async () => {
    api.get.mockRejectedValue(new Error('fail'));
    renderWithProviders(<Employees />, { user: { role: 'ADMIN', name: 'Admin' } });

    expect(await screen.findByText('Could not load employees')).toBeInTheDocument();
  });

  it('deletes employee', async () => {
    api.get.mockResolvedValue({ data: [{ id: 2, name: 'Bob', email: 'bob@test.com', role: 'EMPLOYEE' }] });
    api.delete.mockResolvedValue({});
    vi.spyOn(window, 'confirm').mockReturnValue(true);
    const user = userEvent.setup();

    renderWithProviders(<Employees />, { user: { role: 'ADMIN', name: 'Admin' } });
    await screen.findByText('Bob');
    await user.click(screen.getByRole('button', { name: 'Delete' }));

    await waitFor(() => expect(api.delete).toHaveBeenCalledWith('/employees/2'));
  });
});
