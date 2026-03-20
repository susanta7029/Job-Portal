import { Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function Navbar() {
  const { user, logout } = useAuth()

  return (
    <nav className="bg-white shadow">
      <div className="mx-auto flex max-w-7xl items-center justify-between px-4 py-3">
        <Link to="/" className="text-xl font-bold text-blue-700">Job Portal</Link>
        <div className="flex items-center gap-4">
          <Link to="/jobs">Jobs</Link>
          {user && <Link to="/dashboard">Dashboard</Link>}
          {user?.role === 'RECRUITER' && <Link to="/recruiter">Recruiter</Link>}
          {user?.role === 'ADMIN' && <Link to="/admin">Admin</Link>}
          {!user ? (
            <>
              <Link to="/login">Login</Link>
              <Link to="/register">Register</Link>
            </>
          ) : (
            <button onClick={logout} className="btn-primary">Logout</button>
          )}
        </div>
      </div>
    </nav>
  )
}
