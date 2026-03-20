import { Link } from 'react-router-dom'

export default function JobCard({ job }) {
  return (
    <div className="card">
      <h3 className="text-lg font-semibold">{job.title}</h3>
      <p className="mt-1 text-sm text-slate-500">{job.location} • ₹{job.salary}</p>
      <p className="mt-2 line-clamp-3 text-sm">{job.description}</p>
      <Link className="mt-3 inline-block text-blue-600" to={`/jobs/${job.id}`}>
        View details
      </Link>
    </div>
  )
}
