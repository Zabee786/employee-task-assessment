import { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import api from '../api/client';

export default function TaskForm() {
  const { id } = useParams();
  const isEdit = Boolean(id);
  const nav = useNavigate();
  const [employees, setEmployees] = useState([]);
  const [form, setForm] = useState({ title: '', description: '', status: 'TODO', priority: 'MEDIUM', dueDate: '', assignedUserId: '' });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(isEdit);
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    (async () => {
      try {
        const { data } = await api.get('/employees/only');
        setEmployees(data);
        if (isEdit) {
          const taskRes = await api.get(`/tasks/${id}`);
          const task = taskRes.data;
          setForm({
            title: task.title,
            description: task.description || '',
            status: task.status,
            priority: task.priority,
            dueDate: task.dueDate || '',
            assignedUserId: String(task.assignedUserId),
          });
        }
      } catch {
        setError(isEdit ? 'Could not load task' : 'Could not load employees');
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
      const payload = { ...form, assignedUserId: Number(form.assignedUserId) };
      if (isEdit) await api.put(`/tasks/${id}`, payload);
      else await api.post('/tasks', payload);
      nav('/admin/tasks');
    } catch (err) {
      setError(err.response?.data?.message || `Failed to ${isEdit ? 'update' : 'create'} task`);
    } finally {
      setSaving(false);
    }
  }

  if (loading) return <div className="loader">Loading...</div>;

  return (
    <>
      <header>
        <h1>{isEdit ? 'Edit Task' : 'Create Task'}</h1>
        <p>{isEdit ? 'Update task details and assignment.' : 'Assign work to an employee.'}</p>
      </header>
      <form className="form-card" onSubmit={submit}>
        <label htmlFor="task-title">Title</label>
        <input id="task-title" name="title" value={form.title} onChange={change} required />
        <label htmlFor="task-description">Description</label>
        <textarea id="task-description" name="description" value={form.description} onChange={change} />
        <label htmlFor="task-status">Status</label>
        <select id="task-status" name="status" value={form.status} onChange={change}>
          <option>TODO</option>
          <option>IN_PROGRESS</option>
          <option>DONE</option>
        </select>
        <label htmlFor="task-priority">Priority</label>
        <select id="task-priority" name="priority" value={form.priority} onChange={change}>
          <option>LOW</option>
          <option>MEDIUM</option>
          <option>HIGH</option>
        </select>
        <label htmlFor="task-due-date">Due Date</label>
        <input id="task-due-date" type="date" name="dueDate" value={form.dueDate} onChange={change} />
        <label htmlFor="task-assignee">Assign Employee</label>
        <select id="task-assignee" name="assignedUserId" value={form.assignedUserId} onChange={change} required>
          <option value="">Select employee</option>
          {employees.map((e) => (
            <option value={e.id} key={e.id}>{e.name} - {e.email}</option>
          ))}
        </select>
        {error && <div className="alert">{error}</div>}
        <button className="primary" disabled={saving}>
          {saving ? 'Saving...' : isEdit ? 'Update Task' : 'Save Task'}
        </button>
      </form>
    </>
  );
}
