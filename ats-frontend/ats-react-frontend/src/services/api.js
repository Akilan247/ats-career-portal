const TOKEN_KEY = 'ats_jwt';

export function getToken() {
  return localStorage.getItem(TOKEN_KEY);
}
export function setToken(token) {
  localStorage.setItem(TOKEN_KEY, token);
}
export function clearToken() {
  localStorage.removeItem(TOKEN_KEY);
}

export function parseJwt(token) {
  try {
    const base64Url = token.split('.')[1];
    if (!base64Url) return null;
    const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');
    const json = decodeURIComponent(
      atob(base64)
        .split('')
        .map(c => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2))
        .join('')
    );
    return JSON.parse(json);
  } catch {
    return null;
  }
}

async function api(path, { method = 'GET', body, headers = {} } = {}) {
  const token = getToken();
  const h = { 'Content-Type': 'application/json', ...headers };
  if (token) h['Authorization'] = `Bearer ${token}`;

  const res = await fetch(path, {
    method,
    headers: h,
    body: body ? JSON.stringify(body) : undefined,
  });

  const ct = res.headers.get('content-type') || '';
  let payload;
  try {
    payload = ct.includes('application/json') ? await res.json() : await res.text();
  } catch (e) {
    // Fallback if parsing fails
    payload = `Failed to parse response: ${e.message}`;
  }

  if (!res.ok) {
    // Try to expose sensible message
    const msg =
      typeof payload === 'string'
        ? payload
        : payload?.message || `HTTP ${res.status} ${res.statusText}`;
    throw new Error(msg);
  }
  return payload;
}

export async function registerUser({ userName, email, password, role }) {
  return api('/api/users/register', {
    method: 'POST',
    body: { userName, email, password, role },
  });
}

export async function login({ username, password }) {
  const res = await api('/api/auth/login', {
    method: 'POST',
    body: { username, password },
  });
  const token = res.jwt || res.token || res.accessToken;
  if (!token) throw new Error('Token not found in response');
  setToken(token);
  return token;
}

export const JobsApi = {
  all: () => api('/api/jobs/all'),
  one: id => api(`/api/jobs/${id}`),
  create: job => api('/api/jobs/create', { method: 'POST', body: job }),
  delete: id => api(`/api/jobs/delete/${id}`, { method: 'DELETE' }),
};

export const ApplicantApi = {
  me: () => api('/api/applicants/me'),
  update: payload => api('/api/applicants/update', { method: 'POST', body: payload }),
};

export const AppsApi = {
  mine: () => api('/api/applications/my-applications'),
  apply: jobId => api('/api/applications/apply', { method: 'POST', body: { jobId } }),
};

