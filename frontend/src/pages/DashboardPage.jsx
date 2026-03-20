import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import axiosClient from '../api/axiosClient'
import { useAuth } from '../context/AuthContext'

export default function DashboardPage() {
  const { user } = useAuth()
  const [applications, setApplications] = useState([])

  useEffect(() => {
    if (user?.role === 'CANDIDATE') {
      axiosClient.get('/applications/candidate').then(({ data }) => setApplications(data))
    }
  }, [user])

  if (!user) return null

  if (user.role === 'CANDIDATE') {
    return (
      <div>
        <h1 className="mb-4 text-2xl font-bold">Candidate Dashboard</h1>
        <Link className="btn-primary mb-4 inline-block" to="/jobs">Browse Jobs</Link>
        <div className="card">
          <h2 className="mb-3 text-lg font-semibold">My Applications</h2>
          <ul className="space-y-2">
            {applications.map((a) => (
              <li key={a.id} className="rounded border p-2">
                {a.jobTitle} - <span className="font-semibold">{a.status}</span>
              </li>
            ))}
          </ul>
        </div>
      </div>
    )
  }

  if (user.role === 'RECRUITER') {
    return (
      <div className="card">
        <h1 className="text-2xl font-bold">Recruiter Dashboard</h1>
        <p className="mt-2">Manage your jobs and candidate applications.</p>
        <Link className="btn-primary mt-3 inline-block" to="/recruiter">Go to recruiter panel</Link>
      </div>
    )
  }

  return (
    <div className="card">
      <h1 className="text-2xl font-bold">Admin Dashboard</h1>
      <Link className="btn-primary mt-3 inline-block" to="/admin">Open admin panel</Link>
    </div>
  )
}
