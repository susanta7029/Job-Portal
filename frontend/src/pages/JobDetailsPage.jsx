import { useEffect, useState } from 'react'
import { Link, useParams } from 'react-router-dom'
import axiosClient from '../api/axiosClient'
import { useAuth } from '../context/AuthContext'

export default function JobDetailsPage() {
  const { id } = useParams()
  const [job, setJob] = useState(null)
  const { user } = useAuth()

  useEffect(() => {
    axiosClient.get(`/jobs/${id}`).then(({ data }) => setJob(data))
  }, [id])

  if (!job) return <p>Loading...</p>

  return (
    <div className="card">
      <h1 className="text-2xl font-bold">{job.title}</h1>
      <p className="mt-2 text-slate-500">{job.location} • ₹{job.salary}</p>
      <p className="mt-4 whitespace-pre-wrap">{job.description}</p>
      {user?.role === 'CANDIDATE' && (
        <Link to={`/jobs/${job.id}/apply`} className="btn-primary mt-4 inline-block">Apply now</Link>
      )}
    </div>
  )
}
