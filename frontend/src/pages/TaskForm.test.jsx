import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { MemoryRouter, Route, Routes } from 'react-router-dom';
import TaskForm from './TaskForm.jsx';
import { AuthProvider } from '../context/AuthContext.jsx';
import api from '../api/client';

const navigate = vi.fn();

vi.mock('../api/client', () => ({
  default: { get: vi.fn(), post: vi.fn(), put: vi.fn() },
}));

vi.mock('react-router-dom', async () => {
  const actual = await vi.importActual('react-router-dom');
  return { ...actual, useNavigate: () => navigate };
});

function renderForm(route) {
  return render(
    <MemoryRouter initialEntries={[route]}>
      <AuthProvider>
        <Routes>
          <Route path="/admin/tasks/new" element={<TaskForm />} />
          <Route path="/admin/tasks/:id/edit" element={<TaskForm />} />
        </Routes>
      </AuthProvider>
    </MemoryRouter>
  );
}

describe('TaskForm', () => {
  beforeEach(() => {
    api.get.mockImplementation((url) => {
      if (url === '/employees/only') {
        return Promise.resolve({ data: [{ id: 2, name: 'Employee 1', email: 'employee@example.com' }] });
      }
      if (url === '/tasks/9') {
        return Promise.resolve({
          data: {
            id: 9,
            title: 'Old Task',
            description: 'Desc',
            status: 'TODO',
            priority: 'MEDIUM',
            dueDate: '2026-06-15',
            assignedUserId: 2,
          },
        });
      }
      return Promise.reject(new Error('unknown'));
    });
  });

  it('creates task', async () => {
    api.post.mockResolvedValue({ data: { id: 10 } });
    const user = userEvent.setup();
    renderForm('/admin/tasks/new');

    await screen.findByText('Employee 1 - employee@example.com');
    await user.type(screen.getByLabelText('Title'), 'New Task');
    await user.selectOptions(screen.getByLabelText('Assign Employee'), ['2']);
    await user.click(screen.getByRole('button', { name: 'Save Task' }));

    await waitFor(() => expect(api.post).toHaveBeenCalled());
    expect(navigate).toHaveBeenCalledWith('/admin/tasks');
  });

  it('loads and updates task', async () => {
    api.put.mockResolvedValue({ data: { id: 9 } });
    const user = userEvent.setup();
    renderForm('/admin/tasks/9/edit');

    expect(await screen.findByDisplayValue('Old Task')).toBeInTheDocument();
    await user.clear(screen.getByLabelText('Title'));
    await user.type(screen.getByLabelText('Title'), 'Updated Task');
    await user.click(screen.getByRole('button', { name: 'Update Task' }));

    await waitFor(() => expect(api.put).toHaveBeenCalledWith('/tasks/9', expect.objectContaining({ title: 'Updated Task' })));
  });
});
