import React, { useEffect, useState } from 'react'
import { ApplicantApi } from '../services/api'

export default function Profile() {
  const [form, setForm] = useState({
    fullName: '', phone: '', educationLevel: '', experience: '',
    skills: '', currentLocation: '', preferredJobType: '', dateOfBirth: '', profileSummary: ''
  })
  const [msg, setMsg] = useState(null)
  const [err, setErr] = useState(null)

  useEffect(() => {
    (async () => {
      try {
        const p = await ApplicantApi.me()
        setForm({
          fullName: p.fullName || '',
          phone: p.phone || '',
          educationLevel: p.educationLevel || '',
          experience: p.experience || '',
          skills: p.skills || '',
          currentLocation: p.currentLocation || '',
          preferredJobType: p.preferredJobType || '',
          dateOfBirth: p.dateOfBirth || '',
          profileSummary: p.profileSummary || ''
        })
      } catch {console.log()}
    })()
  }, [])

  async function save(e) {
    e.preventDefault()
    setErr(null); setMsg(null)
    try {
      await ApplicantApi.update(form)
      setMsg('Profile saved.')
    } catch (e) {
      setErr(e.message)
    }
  }

  return (
    <div className="card">
      <h2>My Profile</h2>
      {msg && <div className="alert ok">{msg}</div>}
      {err && <div className="alert err">{err}</div>}
      <form className="grid cols-2" onSubmit={save}>
        <div className="stack">
          <label className="label">Full Name</label>
          <input className="input" value={form.fullName} onChange={e => setForm({...form, fullName: e.target.value})} />
        </div>
        <div className="stack">
          <label className="label">Phone</label>
          <input className="input" value={form.phone} onChange={e => setForm({...form, phone: e.target.value})} />
        </div>
        <div className="stack">
          <label className="label">Education Level</label>
          <input className="input" value={form.educationLevel} onChange={e => setForm({...form, educationLevel: e.target.value})} />
        </div>
        <div className="stack">
          <label className="label">Experience</label>
          <input className="input" value={form.experience} onChange={e => setForm({...form, experience: e.target.value})} />
        </div>
        <div className="stack">
          <label className="label">Skills</label>
          <input className="input" value={form.skills} onChange={e => setForm({...form, skills: e.target.value})} />
        </div>
        <div className="stack">
          <label className="label">Current Location</label>
          <input className="input" value={form.currentLocation} onChange={e => setForm({...form, currentLocation: e.target.value})} />
        </div>
        <div className="stack">
          <label className="label">Preferred Job Type</label>
          <input className="input" value={form.preferredJobType} onChange={e => setForm({...form, preferredJobType: e.target.value})} />
        </div>
        <div className="stack">
          <label className="label">Date of Birth</label>
          <input type="date" className="input" value={form.dateOfBirth || ''} onChange={e => setForm({...form, dateOfBirth: e.target.value})} />
        </div>
        <div className="stack" style={{gridColumn:'1 / -1'}}>
          <label className="label">Profile Summary</label>
          <textarea rows="4" className="input" value={form.profileSummary} onChange={e => setForm({...form, profileSummary: e.target.value})}></textarea>
        </div>
        <div style={{gridColumn:'1/-1'}}><button className="btn">Save</button></div>
      </form>
    </div>
  )
}                                                                                                                                                                                                                                                                                                                                               