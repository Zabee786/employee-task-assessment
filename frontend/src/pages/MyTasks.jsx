import { useEffect, useState } from 'react';
import api from '../api/client';
import EmptyState from '../components/EmptyState.jsx';

export default function MyTasks() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  async function load() {
    try {
      setLoading(true);
      const { data } = await api.get('/tasks/my-tasks');
      setItems(data);
    } catch {
      setError('Could not load tasks');
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { load(); }, []);

  async function update(id, status) {
    try {
      await api.put(`/tasks/${id}/status`, { status });
      load();
    } catch {
      setError('Could not update task status');
    }
  }

  return (
    <>
      <header>
        <h1>My Tasks</h1>
        <p>View assigned tasks and update your own task status.</p>
      </header>
      {error && <div className="alert">{error}</div>}
      {loading ? <div className="loader">Loading...</div> : items.length === 0 ? (
        <EmptyState title="No assigned tasks" message="You do not have tasks yet." />
      ) : (
        <div className="grid-list">
          {items.map((t) => (
            <article className="task" key={t.id}>
              <h3>{t.title}</h3>
              <p>{t.description}</p>
              <div className="chips">
                <span>{t.priority}</span>
                <span>Due {t.dueDate || 'N/A'}</span>
              </div>
              <select value={t.status} onChange={(e) => update(t.id, e.target.value)}>
                <option>TODO</option>
                <option>IN_PROGRESS</option>
                <option>DONE</option>
              </select>
            </article>
          ))}
        </div>
      )}
    </>
  );
}
