import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import api from '../api/client';
import EmptyState from '../components/EmptyState.jsx';

export default function Tasks() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  async function load() {
    try {
      setLoading(true);
      const { data } = await api.get('/tasks');
      setItems(data);
    } catch {
      setError('Could not load tasks');
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { load(); }, []);

  async function del(id) {
    if (!confirm('Delete task?')) return;
    try {
      await api.delete(`/tasks/${id}`);
      load();
    } catch {
      setError('Could not delete task');
    }
  }

  return (
    <>
      <header className="page-head">
        <div>
          <h1>Task Management</h1>
          <p>All tasks with status, priority, due date and assigned employee.</p>
        </div>
        <Link className="primary" to="/admin/tasks/new">Create Task</Link>
      </header>
      {error && <div className="alert">{error}</div>}
      {loading ? <div className="loader">Loading...</div> : items.length === 0 ? <EmptyState /> : (
        <div className="grid-list">
          {items.map((t) => (
            <article className="task" key={t.id}>
              <div>
                <h3>{t.title}</h3>
                <p>{t.description}</p>
              </div>
              <div className="chips">
                <span>{t.status}</span>
                <span>{t.priority}</span>
              </div>
              <small>Due: {t.dueDate || 'N/A'} · Assigned: {t.assignedUserName}</small>
              <div className="actions">
                <Link className="secondary" to={`/admin/tasks/${t.id}/edit`}>Edit</Link>
                <button className="danger" onClick={() => del(t.id)}>Delete</button>
              </div>
            </article>
          ))}
        </div>
      )}
    </>
  );
}
