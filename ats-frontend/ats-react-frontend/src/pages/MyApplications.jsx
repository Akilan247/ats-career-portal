import React, { useEffect, useState } from 'react'
import { AppsApi } from '../services/api'

export default function MyApplications() {
  const [apps, setApps] = useState([])
  const [err, setErr] = useState(null)

  useEffect(() => {
    (async () => {
      try {
        const data = await AppsApi.mine()
        setApps(data)
      } catch (e) {
        setErr(e.message)
      }
    })()
  }, [])

  return (
    <div className="card">
      <h2>My Applications</h2>
      {err && <div className="alert err">{err}</div>}
      <div className="stack">
        {apps.map(a => (
          <div className="row" key={a.id} style={{justifyContent:'space-between', borderBottom:'1px solid #1f2937', padding:'8px 0'}}>
            <div>
              <div><strong>{a.jobTitle}</strong></div>
              <div className="badge">Applied: {a.appliedDate || '-'}</div>
            </div>
            <div><span className="badge">{a.status}</span></div>
          </div>
        ))}
        {apps.length === 0 && <div>No applications yet.</div>}
      </div>
    </div>
  )
}