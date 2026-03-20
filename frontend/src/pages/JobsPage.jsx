import { useEffect, useState } from 'react'
import axiosClient from '../api/axiosClient'
import JobCard from '../components/JobCard'

export default function JobsPage() {
  const [jobs, setJobs] = useState([])
  const [pageInfo, setPageInfo] = useState({ number: 0, totalPages: 1 })
  const [filters, setFilters] = useState({ keyword: '', location: '', minSalary: '', maxSalary: '' })

  const fetchJobs = async (page = 0) => {
    const params = { ...filters, page, size: 6, sortBy: 'createdAt', direction: 'desc' }
    const { data } = await axiosClient.get('/jobs', { params })
    setJobs(data.content)
    setPageInfo({ number: data.number, totalPages: data.totalPages })
  }

  useEffect(() => {
    fetchJobs(0)
  }, [])

  return (
    <div>
      <h1 className="mb-4 text-2xl font-bold">Job Listings</h1>
      <div className="card mb-4 grid gap-3 md:grid-cols-4">
        <input className="input" placeholder="Keyword" value={filters.keyword} onChange={(e) => setFilters({ ...filters, keyword: e.target.value })} />
        <input className="input" placeholder="Location" value={filters.location} onChange={(e) => setFilters({ ...filters, location: e.target.value })} />
        <input className="input" placeholder="Min salary" type="number" value={filters.minSalary} onChange={(e) => setFilters({ ...filters, minSalary: e.target.value })} />
        <input className="input" placeholder="Max salary" type="number" value={filters.maxSalary} onChange={(e) => setFilters({ ...filters, maxSalary: e.target.value })} />
        <button className="btn-primary md:col-span-4" onClick={() => fetchJobs(0)}>Search</button>
      </div>

      <div className="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
        {jobs.map((job) => <JobCard key={job.id} job={job} />)}
      </div>

      <div className="mt-4 flex gap-2">
        <button className="btn bg-slate-200" disabled={pageInfo.number === 0} onClick={() => fetchJobs(pageInfo.number - 1)}>Prev</button>
        <button className="btn bg-slate-200" disabled={pageInfo.number >= pageInfo.totalPages - 1} onClick={() => fetchJobs(pageInfo.number + 1)}>Next</button>
      </div>
    </div>
  )
}
