import { useEffect, useState } from 'react'
import axiosClient from '../api/axiosClient'

export default function AdminPanelPage() {
  const [users, setUsers] = useState([])

  const loadUsers = async () => {
    const { data } = await axiosClient.get('/admin/users')
    setUsers(data)
  }

  useEffect(() => {
    loadUsers()
  }, [])

  const deleteUser = async (id) => {
    await axiosClient.delete(`/admin/users/${id}`)
    loadUsers()
  }

  return (
    <div className="card">
      <h1 className="mb-4 text-2xl font-bold">Admin Panel</h1>
      <table className="w-full border-collapse">
        <thead>
          <tr className="text-left">
            <th className="border p-2">Name</th>
            <th className="border p-2">Email</th>
            <th className="border p-2">Role</th>
            <th className="border p-2">Action</th>
          </tr>
        </thead>
        <tbody>
          {users.map((u) => (
            <tr key={u.id}>
              <td className="border p-2">{u.name}</td>
              <td className="border p-2">{u.email}</td>
              <td className="border p-2">{u.role}</td>
              <td className="border p-2">
                <button className="btn bg-red-100 text-red-700" onClick={() => deleteUser(u.id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
