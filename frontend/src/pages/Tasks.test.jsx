import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import Tasks from './Tasks.jsx';
import { renderWithProviders } from '../test/testUtils.jsx';
import api from '../api/client';

vi.mock('../api/client', () => ({
  default: { get: vi.fn(), delete: vi.fn() },
}));

describe('Tasks', () => {
  it('renders tasks with edit link', async () => {
    api.get.mockResolvedValue({
      data: [{
        id: 7,
        title: 'Sprint Task',
        description: 'Do work',
        status: 'TODO',
        priority: 'HIGH',
        dueDate: '2026-06-20',
        assignedUserName: 'Employee 1',
      }],
    });
    renderWithProviders(<Tasks />, { user: { role: 'ADMIN', name: 'Admin' } });

    expect(await screen.findByText('Sprint Task')).toBeInTheDocument();
    expect(screen.getByRole('link', { name: 'Edit' })).toHaveAttribute('href', '/admin/tasks/7/edit');
  });

  it('shows error when load fails', async () => {
    api.get.mockRejectedValue(new Error('fail'));
    renderWithProviders(<Tasks />, { user: { role: 'ADMIN', name: 'Admin' } });

    expect(await screen.findByText('Could not load tasks')).toBeInTheDocument();
  });

  it('deletes task', async () => {
    api.get.mockResolvedValue({
      data: [{ id: 8, title: 'Remove me', description: '', status: 'TODO', priority: 'LOW', assignedUserName: 'Emp' }],
    });
    api.delete.mockResolvedValue({});
    vi.spyOn(window, 'confirm').mockReturnValue(true);
    const user = userEvent.setup();

    renderWithProviders(<Tasks />, { user: { role: 'ADMIN', name: 'Admin' } });
    await screen.findByText('Remove me');
    await user.click(screen.getByRole('button', { name: 'Delete' }));

    await waitFor(() => expect(api.delete).toHaveBeenCalledWith('/tasks/8'));
  });
});
