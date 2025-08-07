import React, { useState } from 'react'
import { useAuth } from '../context/AuthContext'
import { useNavigate } from 'react-router-dom'

export default function Login() {
  const { login } = useAuth()
  const nav = useNavigate()
  const [form, setForm] = useState({ username: '', password: '' })
  const [err, setErr] = useState(null)

  async function onSubmit(e) {
    e.preventDefault()
    setErr(null)
    try {
      await login(form)
      nav('/')
    } catch (e) {
      setErr(e.message)
    }
  }

  return (
    <div className="grid cols-2">
      <div className="card">
        <h2>Login</h2>
        {err && <div className="alert err">{err}</div>}
        <form className="stack" onSubmit={onSubmit}>
          <label className="label">Username</label>
          <input className="input" value={form.username}
            onChange={e => setForm({ ...form, username: e.target.value })} required />
          <label className="label">Password</label>
          <input type="password" className="input" value={form.password}
            onChange={e => setForm({ ...form, password: e.target.value })} required />
          <button className="btn">Login</button>
        </form>
      </div>
      {/* <div className="card">
        <h3>Note</h3>
        <p>Ensure your backend `/api/auth/login` returns a JSON with a field named <code>jwt</code>, <code>token</code>, or <code>accessToken</code>.</p>
      </div> */}
    </div>
  )
}