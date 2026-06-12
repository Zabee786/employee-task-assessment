import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import api from '../api/client';
import EmptyState from '../components/EmptyState.jsx';

export default function Employees() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  async function load() {
    try {
      setLoading(true);
      const { data } = await api.get('/employees');
      setItems(data);
    } catch {
      setError('Could not load employees');
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { load(); }, []);

  async function del(id) {
    if (!confirm('Delete this employee?')) return;
    try {
      await api.delete(`/employees/${id}`);
      load();
    } catch {
      setError('Could not delete employee');
    }
  }

  return (
    <>
      <header className="page-head">
        <div>
          <h1>Employees</h1>
          <p>All system users and employee accounts.</p>
        </div>
        <Link className="primary" to="/admin/employees/new">Create Employee</Link>
      </header>
      {error && <div className="alert">{error}</div>}
      {loading ? <div className="loader">Loading...</div> : items.length === 0 ? <EmptyState /> : (
        <div className="table-card">
          <table>
            <thead>
              <tr><th>Name</th><th>Email</th><th>Role</th><th>Actions</th></tr>
            </thead>
            <tbody>
              {items.map((x) => (
                <tr key={x.id}>
                  <td>{x.name}</td>
                  <td>{x.email}</td>
                  <td><span className="badge">{x.role}</span></td>
                  <td className="actions">
                    <Link className="secondary" to={`/admin/employees/${x.id}/edit`}>Edit</Link>
                    <button className="danger" onClick={() => del(x.id)}>Delete</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </>
  );
}
