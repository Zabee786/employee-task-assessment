import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import MyTasks from './MyTasks.jsx';
import { renderWithProviders } from '../test/testUtils.jsx';
import api from '../api/client';

vi.mock('../api/client', () => ({
  default: { get: vi.fn(), put: vi.fn() },
}));

describe('MyTasks', () => {
  it('renders assigned tasks and updates status', async () => {
    api.get.mockResolvedValue({
      data: [{ id: 3, title: 'My Task', description: 'Details', status: 'TODO', priority: 'HIGH', dueDate: '2026-06-12' }],
    });
    api.put.mockResolvedValue({ data: { id: 3, status: 'IN_PROGRESS' } });
    const user = userEvent.setup();

    renderWithProviders(<MyTasks />, { user: { role: 'EMPLOYEE', name: 'Employee' } });
    expect(await screen.findByText('My Task')).toBeInTheDocument();

    await user.selectOptions(screen.getByRole('combobox'), 'IN_PROGRESS');
    await waitFor(() => expect(api.put).toHaveBeenCalledWith('/tasks/3/status', { status: 'IN_PROGRESS' }));
  });

  it('shows empty state', async () => {
    api.get.mockResolvedValue({ data: [] });
    renderWithProviders(<MyTasks />, { user: { role: 'EMPLOYEE', name: 'Employee' } });

    expect(await screen.findByText('No assigned tasks')).toBeInTheDocument();
  });

  it('shows error when load fails', async () => {
    api.get.mockRejectedValue(new Error('fail'));
    renderWithProviders(<MyTasks />, { user: { role: 'EMPLOYEE', name: 'Employee' } });

    expect(await screen.findByText('Could not load tasks')).toBeInTheDocument();
  });
});
