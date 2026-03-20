import { useEffect, useState } from 'react'
import axiosClient from '../api/axiosClient'

const emptyJob = { title: '', description: '', location: '', salary: '' }

export default function RecruiterDashboardPage() {
  const [jobForm, setJobForm] = useState(emptyJob)
  const [jobs, setJobs] = useState([])
  const [applications, setApplications] = useState([])
  const [message, setMessage] = useState('')

  const load = async () => {
    const [jobsRes, appsRes] = await Promise.all([
      axiosClient.get('/jobs/recruiter/my-jobs'),
      axiosClient.get('/applications/recruiter')
    ])
    setJobs(jobsRes.data.content)
    setApplications(appsRes.data)
  }

  useEffect(() => {
    load()
  }, [])

  const postJob = async (e) => {
    e.preventDefault()
    await axiosClient.post('/jobs', { ...jobForm, salary: Number(jobForm.salary) })
    setJobForm(emptyJob)
    setMessage('Job posted')
    load()
  }

  const updateStatus = async (id, status) => {
    await axiosClient.patch(`/applications/${id}/status`, { status })
    load()
  }

  return (
    <div className="space-y-4">
      <div className="card">
        <h1 className="mb-3 text-2xl font-bold">Recruiter Panel</h1>
        {message && <p className="mb-2 text-green-700">{message}</p>}
        <form onSubmit={postJob} className="grid gap-2 md:grid-cols-2">
          <input className="input" placeholder="Title" value={jobForm.title} onChange={(e) => setJobForm({ ...jobForm, title: e.target.value })} />
          <input className="input" placeholder="Location" value={jobForm.location} onChange={(e) => setJobForm({ ...jobForm, location: e.target.value })} />
          <input className="input md:col-span-2" placeholder="Description" value={jobForm.description} onChange={(e) => setJobForm({ ...jobForm, description: e.target.value })} />
          <input className="input" type="number" placeholder="Salary" value={jobForm.salary} onChange={(e) => setJobForm({ ...jobForm, salary: e.target.value })} />
          <button className="btn-primary">Post Job</button>
        </form>
      </div>

      <div className="card">
        <h2 className="mb-2 text-xl font-semibold">My Jobs</h2>
        <ul className="space-y-2">
          {jobs.map((j) => <li key={j.id} className="rounded border p-2">{j.title} - {j.location}</li>)}
        </ul>
      </div>

      <div className="card">
        <h2 className="mb-2 text-xl font-semibold">Applications</h2>
        <ul className="space-y-2">
          {applications.map((a) => (
            <li key={a.id} className="rounded border p-2">
              {a.userName} applied for {a.jobTitle} - <b>{a.status}</b>
              <div className="mt-2 flex gap-2">
                {['REVIEWING', 'SHORTLISTED', 'REJECTED', 'HIRED'].map((s) => (
                  <button key={s} className="btn bg-slate-200" onClick={() => updateStatus(a.id, s)}>{s}</button>
                ))}
              </div>
            </li>
          ))}
        </ul>
      </div>
    </div>
  )
}
