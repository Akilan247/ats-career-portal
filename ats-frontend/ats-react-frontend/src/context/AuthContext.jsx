import React, { createContext, useContext, useEffect, useMemo, useState } from 'react';
import { getToken, setToken, clearToken, parseJwt, login as apiLogin } from '../services/api';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [token, setTok] = useState(() => getToken());
  const [user, setUser] = useState(null);

  useEffect(() => {
    if (token) {
      const p = parseJwt(token);
      setUser({ username: p?.sub || '', role: p?.role || null });
      setToken(token); // keep localStorage in sync if token came from elsewhere
    } else {
      setUser(null);
      clearToken();
    }
  }, [token]);

  const getAuthHeader = () => {
    return token ? { Authorization: `Bearer ${token}` } : {};
  };

  const value = useMemo(() => ({
    token,
    user,
    role: user?.role || null,
    async login(creds) {
      const t = await apiLogin(creds);
      setTok(t);
    },
    logout() {
      clearToken();
      setTok(null);
    },
    getAuthHeader, // << expose it here
  }), [token, user]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be used within AuthProvider');
  return ctx;
}
