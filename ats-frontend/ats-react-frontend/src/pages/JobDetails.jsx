import React, { useEffect, useState } from 'react'
import { useParams } from 'react-router-dom'
import { AppsApi, JobsApi } from '../services/api'

export default function JobDetails() {
  const { id } = useParams()
  const [job, setJob] = useState(null)
  const [msg, setMsg] = useState(null)
  const [err, setErr] = useState(null)

  useEffect(() => {
    (async () => {
      try {
        const data = await JobsApi.one(id)
        setJob(data)
      } catch (e) {
        setErr(e.message)
      }
    })()
  }, [id])

  async function apply() {
    setMsg(null); setErr(null)
    try {
      await AppsApi.apply(job.id)
      setMsg('Applied successfully!')
    } catch (e) {
      setErr(e.message)
    }
  }

  if (!job) return <div className="card">Loading...</div>
  console.log(job);

  return (
    <div className="stack">
      {msg && <div className="alert ok">{msg}</div>}
      {err && <div className="alert err">{err}</div>}
      <div className="card">
        <h2>{job.title}</h2>
        <div className="row">
          <span className="badge">Company Name : {job.companyName}</span>
          <span className="badge">Location : {job.location}</span>
          <span className="badge">Job Type : {job.type}</span>
          <span className="badge">Experience : {job.experienceLevel ? job.experienceLevel : "Not mentioned"}</span>
          <span className="badge">Posted date : {job.postedDate}</span>
          <span className="badge">Package : {job.salaryRange ? job.salaryRange : "Not disclosed"}</span>
        </div>
        <hr />
        <h5 >Description:</h5>
        <pre style={{ whiteSpace: 'pre-wrap', fontFamily: 'inherit', color: '#8193acff' }}>{job.description}</pre>
        <hr />
        <h5 >Responsibilities:</h5>
        <pre style={{ whiteSpace: 'pre-wrap', fontFamily: 'inherit',color: '#8193acff'  }}>
          <ul>
            {job.responsibilities .split(',').map((item, index) => (
              <li key={index}>{item.trim()}</li>
            ))}
          </ul>
        </pre>
        <hr />
        <h5>Qualifications:</h5>
        <pre style={{ whiteSpace: 'pre-wrap', fontFamily: 'inherit',color: '#8193acff'  }}>
          <ul>
            {job.qualifications.split(',').map((item, index) => (
              <li key={index}>{item.trim()}</li>
            ))}
          </ul>
        </pre>
        <hr />
        <button className="btn" onClick={apply}>Apply</button>
      </div>
    </div>
  )
}