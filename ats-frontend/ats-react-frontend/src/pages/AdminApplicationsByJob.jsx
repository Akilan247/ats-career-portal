import React, { useEffect, useState, useCallback } from 'react';
import { useParams, useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

const formatDate = (isoStr) => {
  if (!isoStr) return '-';
  const d = new Date(isoStr.includes('T') ? isoStr : isoStr + 'T00:00:00');
  return d.toLocaleDateString(undefined, { year: 'numeric', month: 'short', day: 'numeric' });
};

const AdminApplicationsByJob = () => {
  const { jobId, title } = useParams();
  const decodedTitle = title ? decodeURIComponent(title) : '';
  const { logout, getAuthHeader, role } = useAuth();
  const [applications, setApplications] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const nav = useNavigate();

  const fetchApplications = useCallback(async () => {
    if (!jobId) return;
    setLoading(true);
    setError(null);
    try {
      const authHeader = typeof getAuthHeader === 'function' ? getAuthHeader() : {};
      if (!authHeader.Authorization) {
        setError('Not authenticated. Please login again.');
        return;
      }

      const resp = await fetch(`/api/applications/by-job/${jobId}`, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
          ...authHeader,
        },
      });

      if (resp.status === 401) {
        setError('Session expired. Redirecting to login...');
        setTimeout(() => {
          logout();
          nav('/login');
        }, 800);
        return;
      }

      if (resp.status === 403) {
        setError('You do not have permission to view these applications.');
        return;
      }

      if (!resp.ok) {
        const txt = await resp.text();
        throw new Error(`Server error: ${resp.status} ${txt}`);
      }

      const data = await resp.json();
      setApplications(Array.isArray(data) ? data : []);
    } catch (e) {
      setError(e.message || 'Failed to fetch applications.');
    } finally {
      setLoading(false);
    }
  }, [jobId, getAuthHeader, logout, nav]);

  useEffect(() => {
    fetchApplications();
  }, [fetchApplications]);

  if (role !== 'ROLE_ADMIN') {
    return (
      <div className="admin-apps container mx-auto py-6">
        <div className="mb-4">
          <h2 className="text-2xl font-semibold">Unauthorized</h2>
          <p className="text-red-600">You do not have access to view this page.</p>
          <Link to="/" className="btn small">
            Back to Home
          </Link>
        </div>
      </div>
    );
  }

  return (
    <div className="admin-apps container mx-auto py-6">
      <div className="flex justify-between items-start mb-4 flex-wrap gap-2">
        <div>
          <h2 className="text-2xl font-semibold">
            Applications for{' '}
            {decodedTitle ? (
              <span className="capitalize">{decodedTitle}</span>
            ) : (
              <>Job ID: {jobId}</>
            )}
          </h2>
          <p className="text-sm text-gray-600">
            {decodedTitle
              ? `Showing all applicants who applied to "${decodedTitle}".`
              : `Showing all applicants who applied to job ${jobId}.`}
          </p>
        </div>
        <div className="flex gap-2">
          <Link to="/admin" className="btn small">
            Back to Admin
          </Link>
          <button
            onClick={fetchApplications}
            className="btn refresh"
            type="button"
            aria-label="Refresh applications"
          >
            Refresh
          </button>
        </div>
      </div>

      {loading && (
        <div className="card mb-4" aria-busy="true">
          Loading applications...
        </div>
      )}

      {error && (
        <div className="card mb-4">
          <div className="flex items-center gap-2">
            <div className="text-red-600 flex-1">Error: {error}</div>
            <button
              onClick={fetchApplications}
              className="btn small"
              aria-label="Retry fetching applications"
              type="button"
            >
              Retry
            </button>
          </div>
        </div>
      )}

      {!loading && !error && (
        <div className="overflow-x-auto">
          <table
            className="w-full border-collapse shadow-sm"
            aria-label={`Applications for job ${jobId}`}
          >
            <thead>
              <tr className="bg-gray-100 text-left">
                <th className="px-4 py-2 border">Application ID</th>
                <th className="px-4 py-2 border">Job Title</th>
                <th className="px-4 py-2 border">Status</th>
                <th className="px-4 py-2 border">Applied Date</th>
              </tr>
            </thead>
            <tbody>
              {applications.length === 0 && (
                <tr>
                  <td colSpan={4} className="px-4 py-6 text-center text-gray-500">
                    No applications found for this job.
                  </td>
                </tr>
              )}
              {applications.map((app) => (
                <tr key={app.id} className="hover:bg-gray-50">
                  <td className="px-4 py-3 border"><Link>{app.id}</Link></td>
                  <td className="px-4 py-3 border">{app.jobTitle}</td>
                  <td className="px-4 py-3 border">
                    <span
                      className={`inline-block px-2 py-1 rounded text-xs font-medium ${
                        app.status?.toLowerCase() === 'submitted'
                          ? 'bg-green-100 text-green-800'
                          : app.status?.toLowerCase() === 'rejected'
                          ? 'bg-red-100 text-red-800'
                          : 'bg-yellow-100 text-yellow-800'
                      }`}
                    >
                      {app.status}
                    </span>
                  </td>
                  <td className="px-4 py-3 border">{formatDate(app.appliedDate)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default AdminApplicationsByJob;
