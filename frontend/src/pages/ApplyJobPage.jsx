import { useState } from 'react'
import { useParams } from 'react-router-dom'
import axiosClient from '../api/axiosClient'

export default function ApplyJobPage() {
  const { id } = useParams()
  const [message, setMessage] = useState('')
  const [resumeFile, setResumeFile] = useState(null)

  const apply = async () => {
    setMessage('')
    try {
      if (resumeFile) {
        const formData = new FormData()
        formData.append('file', resumeFile)
        await axiosClient.post('/resumes/upload', formData)
      }
      await axiosClient.post('/applications', { jobId: Number(id) })
      setMessage('Applied successfully. Recruiter has been notified via email.')
    } catch (err) {
      setMessage(err?.response?.data?.message || 'Failed to apply')
    }
  }

  return (
    <div className="card max-w-xl">
      <h1 className="mb-3 text-2xl font-bold">Apply for Job #{id}</h1>
      <p className="mb-2 text-sm text-slate-600">Optional: Upload resume before applying</p>
      <input type="file" className="input" onChange={(e) => setResumeFile(e.target.files?.[0] || null)} />
      <button className="btn-primary mt-3" onClick={apply}>Submit Application</button>
      {message && <p className="mt-3">{message}</p>}
    </div>
  )
}
