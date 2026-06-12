import { Link } from 'react-router-dom';
export default function Unauthorized(){return <div className="center"><h1>Unauthorized</h1><p>You do not have permission to access this page.</p><Link className="primary" to="/login">Go to Login</Link></div>}
