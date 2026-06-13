import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import { MemoryRouter, Route, Routes } from 'react-router-dom';
import EmployeeForm from './EmployeeForm.jsx';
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
          <Route path="/admin/employees/new" element={<EmployeeForm />} />
          <Route path="/admin/employees/:id/edit" element={<EmployeeForm />} />
        </Routes>
      </AuthProvider>
    </MemoryRouter>
  );
}

describe('EmployeeForm', () => {
  it('creates employee', async () => {
    api.post.mockResolvedValue({ data: { id: 3 } });
    const user = userEvent.setup();
    renderForm('/admin/employees/new');

    await user.type(screen.getByLabelText('Name'), 'New Emp');
    await user.type(screen.getByLabelText('Email'), 'new@test.com');
    await user.type(screen.getByLabelText('Password'), 'Secret@123');
    await user.selectOptions(screen.getByLabelText('Role'), 'EMPLOYEE');
    await user.click(screen.getByRole('button', { name: 'Save Employee' }));

    await waitFor(() => expect(api.post).toHaveBeenCalled());
    expect(navigate).toHaveBeenCalledWith('/admin/employees');
  });

  it('loads and updates employee', async () => {
    api.get.mockResolvedValue({
      data: { id: 4, name: 'Existing', email: 'existing@test.com', role: 'EMPLOYEE' },
    });
    api.put.mockResolvedValue({ data: { id: 4 } });
    const user = userEvent.setup();
    renderForm('/admin/employees/4/edit');

    expect(await screen.findByDisplayValue('Existing')).toBeInTheDocument();
    await user.clear(screen.getByLabelText('Name'));
    await user.type(screen.getByLabelText('Name'), 'Updated');
    await user.click(screen.getByRole('button', { name: 'Update Employee' }));

    await waitFor(() => expect(api.put).toHaveBeenCalledWith('/employees/4', expect.objectContaining({ name: 'Updated' })));
  });
});
