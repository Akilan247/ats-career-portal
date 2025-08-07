import React, { useState } from 'react'
import { registerUser } from '../services/api'
import { useNavigate } from 'react-router-dom'

export default function Register() {
  const nav = useNavigate()
  const [form, setForm] = useState({ userName: '', email: '', password: '' })
  const [msg, setMsg] = useState(null)
  const [err, setErr] = useState(null)

  async function onSubmit(e) {
    e.preventDefault()
    setMsg(null); setErr(null)
    try {
      const res = await registerUser({ ...form, role: 'USER' })
      setMsg(typeof res === 'string' ? res : 'Registered successfully')
      setTimeout(() => nav('/login'), 600)
    } catch (e) {
      setErr(e.message)
    }
  }

  return (
    <div className="grid cols-2">
      <div className="card">
        <h2>Register</h2>
        {msg && <div className="alert ok">{msg}</div>}
        {err && <div className="alert err">{err}</div>}
        <form className="stack" onSubmit={onSubmit}>
          <label className="label">Username</label>
          <input className="input" value={form.userName}
            onChange={e => setForm({ ...form, userName: e.target.value })} required />
          <label className="label">Email</label>
          <input type="email" className="input" value={form.email}
            onChange={e => setForm({ ...form, email: e.target.value })} required />
          <label className="label">Password</label>
          <input type="password" className="input" value={form.password}
            onChange={e => setForm({ ...form, password: e.target.value })} required />
          <button className="btn">Register</button>
        </form>
      </div>
      {/* <div className="card">
        <h3>Tips</h3>
        <ul>
          <li>After registration, log in to complete your profile.</li>
        </ul>
      </div> */}
    </div>
  )
}