import { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import api from '../api/client';

export default function EmployeeForm() {
  const { id } = useParams();
  const isEdit = Boolean(id);
  const nav = useNavigate();
  const [form, setForm] = useState({ name: '', email: '', password: '', role: 'EMPLOYEE' });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(isEdit);
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    if (!isEdit) return;
    (async () => {
      try {
        const { data } = await api.get(`/employees/${id}`);
        setForm({ name: data.name, email: data.email, password: '', role: data.role });
      } catch {
        setError('Could not load employee');
      } finally {
        setLoading(false);
      }
    })();
  }, [id, isEdit]);

  const change = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  async function submit(e) {
    e.preventDefault();
    setSaving(true);
    setError('');
    try {
      const payload = { name: form.name, email: form.email, role: form.role };
      if (!isEdit || form.password) payload.password = form.password;
      if (isEdit) await api.put(`/employees/${id}`, payload);
      else await api.post('/employees', payload);
      nav('/admin/employees');
    } catch (err) {
      setError(err.response?.data?.message || `Failed to ${isEdit ? 'update' : 'create'} employee`);
    } finally {
      setSaving(false);
    }
  }

  if (loading) return <div className="loader">Loading...</div>;

  return (
    <>
      <header>
        <h1>{isEdit ? 'Edit Employee' : 'Create Employee'}</h1>
        <p>{isEdit ? 'Update employee account details.' : 'Add a new employee login account.'}</p>
      </header>
      <form className="form-card" onSubmit={submit}>
        <label htmlFor="employee-name">Name</label>
        <input id="employee-name" name="name" value={form.name} onChange={change} required />
        <label htmlFor="employee-email">Email</label>
        <input id="employee-email" name="email" type="email" value={form.email} onChange={change} required />
        <label htmlFor="employee-password">Password</label>
        <input
          id="employee-password"
          name="password"
          value={form.password}
          onChange={change}
          minLength="6"
          required={!isEdit}
          placeholder={isEdit ? 'Leave blank to keep current password' : ''}
        />
        <label htmlFor="employee-role">Role</label>
        <select id="employee-role" name="role" value={form.role} onChange={change}>
          <option>EMPLOYEE</option>
          <option>ADMIN</option>
        </select>
        {error && <div className="alert">{error}</div>}
        <button className="primary" disabled={saving}>
          {saving ? 'Saving...' : isEdit ? 'Update Employee' : 'Save Employee'}
        </button>
      </form>
    </>
  );
}
