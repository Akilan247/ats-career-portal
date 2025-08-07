import React, { useEffect, useState } from 'react'
import { JobsApi } from '../services/api'
import { data, Link } from 'react-router-dom'

export default function Jobs() {
  const [list, setList] = useState([])
  const [q, setQ] = useState('')

  useEffect(() => {
    (async () => {
      try {
        const data = await JobsApi.all()
        setList(data)
      } catch {console.log()};
    })()
  }, [])


  const filtered = list.filter(j => {
    if (!q) return true
    const s = (j.title + ' ' + j.description).toLowerCase()
    return s.includes(q.toLowerCase())
  })

  console.log(filtered);
  return (
    <div className="stack">
      <div className="card">
        <input className="input" placeholder="Search jobs..." value={q} onChange={e => setQ(e.target.value)} />
      </div>

      <div className="grid cols-2">
        {filtered.map(j => (
          <div className="card" key={j.id}>
            <div className="row" style={{justifyContent:'space-between', alignItems:'center'}}>
              <div>
                <h3 style={{margin:'6px 0'}}>Job Title : {j.title}</h3>
                <div className="badge">Company : {j.companyName}</div>
                <div className="badge">Location : {j.location}</div>
                <div className="badge">Job Type : {j.type}</div>
              </div>
              <Link className="btn small" to={`/jobs/${j.id}`}>View</Link>
            </div>
          </div>
        ))}
        {filtered.length === 0 && <div className="card">No jobs found.</div>}
      </div>
    </div>
  )
}