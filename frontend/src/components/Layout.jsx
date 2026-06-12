import { Link, Outlet, useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';
import { LayoutDashboard, ListTodo, Users, LogOut } from 'lucide-react';
export default function Layout(){
 const { user, logout } = useAuth(); const loc = useLocation();
 const nav = user?.role === 'ADMIN' ? [ ['/admin','Dashboard',LayoutDashboard], ['/admin/employees','Employees',Users], ['/admin/tasks','Tasks',ListTodo] ] : [ ['/my-tasks','My Tasks',ListTodo] ];
 return <div className="app-shell"><aside><div className="brand">ET<span>Manager</span></div><div className="user-card"><b>{user?.name}</b><small>{user?.role}</small></div><nav>{nav.map(([to,label,Icon]) => <Link key={to} className={loc.pathname===to?'active':''} to={to}><Icon size={18}/>{label}</Link>)}</nav><button className="logout" onClick={logout}><LogOut size={18}/> Logout</button></aside><main><Outlet/></main></div>
}
