import React, { useState } from 'react'
import { JobsApi } from '../services/api'
import { useAuth } from '../context/AuthContext'

export default function Admin() {
  const { role } = useAuth()
  const [form, setForm] = useState({ title:'', description:'', location:'', type:'', companyName:'', experienceLevel:'', salary:'Not Disclosed', Responsibilities:'', Qualifications:'' })
  const [msg, setMsg] = useState(null)
  const [err, setErr] = useState(null)

  if (role !== 'ROLE_ADMIN') {
    return <div className="card">You must be an admin to view this page.</div>
  }

  async function submit(e) {
    e.preventDefault()
    setMsg(null); setErr(null)
    try {
      await JobsApi.create(form)
      setMsg('Job created.')
      setForm({ title:'', description:'', location:'', type:'', companyName:'',Experience:'', salaryRange:'Not Disclosed', responsibilities:'', qualifications:'' })
    } catch (e) {
      setErr(e.message)
    }
  }

  return (
    <div className="card">
      <h2>Admin – Create Job</h2>
      {msg && <div className="alert ok">{msg}</div>}
      {err && <div className="alert err">{err}</div>}
      <form className="stack" onSubmit={submit}>
        <div className="grid cols-2">
          <div className="stack">
            <label className="label">Title</label>
            <input className="input" value={form.title} onChange={e => setForm({ ...form, title: e.target.value })} required />
          </div>
          <div className="stack">
            <label className="label">Company</label>
            <input className="input" value={form.companyName} onChange={e => setForm({ ...form, companyName: e.target.value })} required />
          </div>
          <div className="stack">
            <label className="label">Location</label>
            <input className="input" value={form.location} onChange={e => setForm({ ...form, location: e.target.value })} required />
          </div>
          <div className="stack">
            <label className="label">Type</label>
            <input className="input" value={form.type} onChange={e => setForm({ ...form, type: e.target.value })} placeholder="Full-Time / Internship / Contract" required />
          </div>
          <div className="stack">
            <label className="label">Experience</label>
            <input className="input" value={form.experienceLevel} onChange={e => setForm({ ...form, experienceLevel: e.target.value })} required />
          </div>
          <div className="stack">
            <label className="label">Package</label>
            <input className="input" value={form.salaryRange} onChange={e => setForm({ ...form, salaryRange: e.target.value })} required />
          </div>
        </div>
        <div className="stack">
          <label className="label">Description</label>
          <textarea rows="6" className="input" value={form.description} onChange={e => setForm({ ...form, description: e.target.value })} required></textarea>
        </div>
        <div className="stack">
          <label className="label">Responsibilities</label>
          <textarea rows="6" className="input" value={form.responsibilities} onChange={e => setForm({ ...form, responsibilities: e.target.value })} required></textarea>
        </div>
        <div className="stack">
          <label className="label">Qualifications</label>
          <textarea rows="6" className="input" value={form.qualifications} onChange={e => setForm({ ...form, qualifications: e.target.value })} required></textarea>
        </div>
        <button className="btn">Create</button>
      </form>
    </div>
  )
}