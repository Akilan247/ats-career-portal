import React, { useEffect, useState, useCallback } from 'react';
import { JobsApi } from '../services/api';
import { Link } from 'react-router-dom';

export default function Jobs() {
  const [list, setList] = useState([]);
  const [q, setQ] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [deletingIds, setDeletingIds] = useState(new Set());

  const fetchJobs = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const data = await JobsApi.all();
      setList(Array.isArray(data) ? data : []);
    } catch (e) {
      setError(e.message || 'Failed to load jobs.');
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    fetchJobs();
  }, [fetchJobs]);

  const filtered = list.filter(j => {
    if (!q) return true;
    const title = j.title || '';
    const desc = j.description || '';
    return (title + ' ' + desc).toLowerCase().includes(q.toLowerCase());
  });

  async function deleteJob(id) {
    if (!window.confirm('Are you sure you want to delete this job?')) return;
    setDeletingIds(prev => new Set(prev).add(id));
    try {
      await JobsApi.delete(id);
      setList(prev => prev.filter(job => job.id !== id));
    } catch (e) {
      console.error('Failed to delete job:', e.message);
      alert('Could not delete job: ' + (e.message || 'Unknown error'));
    } finally {
      setDeletingIds(prev => {
        const copy = new Set(prev);
        copy.delete(id);
        return copy;
      });
    }
  }

  return (
    <div className="stack">
      <div className="card">
        <input
          className="input"
          placeholder="Search jobs..."
          value={q}
          onChange={e => setQ(e.target.value)}
          aria-label="Search jobs"
        />
      </div>

      {loading && <div className="card">Loading jobs...</div>}
      {error && <div className="card" style={{ color: 'red' }}>Error: {error}</div>}

      <div className="grid cols-2">
        {!loading && filtered.map(j => (
          <div className="card" key={j.id}>
            <div
              className="row"
              style={{ justifyContent: 'space-between', alignItems: 'center' }}
            >
              <div style={{ flex: 1, minWidth: 0 }}>
                <h3 style={{ margin: '6px 0' }}>Job Title: {j.title}</h3>
                <div className="badge">Company: {j.companyName}</div>
                <div className="badge">Location: {j.location}</div>
                <div className="badge">Job Type: {j.type}</div>
              </div>
              <div style={{ display: 'flex', gap: 8, alignItems: 'center' }}>
                <Link className="btn small" to={`/jobs/${j.id}`}>
                  View
                </Link>
                <button
                  className="btn small secondary"
                  onClick={() => deleteJob(j.id)}
                  disabled={deletingIds.has(j.id)}
                  aria-label={`Delete job ${j.title}`}
                >
                  {deletingIds.has(j.id) ? 'Deleting...' : 'Delete'}
                </button>
                <Link
                  className="btn small"
                  to={`/admin/applications/${j.id}/${encodeURIComponent(j.title)}`}
                >
                  View Applications
                </Link>

              </div>
            </div>
          </div>
        ))}
        {!loading && filtered.length === 0 && (
          <div className="card">No jobs found.</div>
        )}
      </div>
    </div>
  );
}
