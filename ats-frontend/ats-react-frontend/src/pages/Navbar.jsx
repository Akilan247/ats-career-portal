import React, { useState, useRef, useEffect } from 'react';
import { Link, useNavigate } from 'react-router-dom';

function useOutsideClick(ref, handler) {
  useEffect(() => {
    const listener = (e) => {
      if (!ref.current || ref.current.contains(e.target)) return;
      handler();
    };
    document.addEventListener('mousedown', listener);
    return () => document.removeEventListener('mousedown', listener);
  }, [ref, handler]);
}

const Dropdown = ({ label, children, align = 'left' }) => {
  const [open, setOpen] = useState(false);
  const ref = useRef(null);
  useOutsideClick(ref, () => setOpen(false));

  return (
    <div className="relative" ref={ref}>
      <button
        onClick={() => setOpen(o => !o)}
        className="btn small flex items-center gap-1"
        aria-expanded={open}
        aria-haspopup="menu"
        type="button"
      >
        {label}
        <svg className="w-4 h-4 inline-block" fill="none" stroke="currentColor" strokeWidth="2" viewBox="0 0 24 24" aria-hidden="true">
          <path strokeLinecap="round" strokeLinejoin="round" d="M19 9l-7 7-7-7" />
        </svg>
      </button>
      {open && (
        <div
          role="menu"
          className={`absolute mt-2 w-48 bg-white text-gray-900 border rounded shadow-lg z-20 ${
            align === 'right' ? 'right-0' : 'left-0'
          }`}
        >
          <div className="flex flex-col py-1 text-sm">{children}</div>
        </div>
      )}
    </div>
  );
};

const Navbar = ({ user, role, logout }) => {
  const nav = useNavigate();

  return (
    <nav className="nav flex justify-between items-center px-4 py-2 bg-gradient-to-r from-slate-800 to-slate-900 text-white">
      <div className="brand text-xl font-semibold">
        <Link to="/">ATS</Link>
      </div>
      <div className="actions flex items-center gap-4">
        <Link to="/" className="hover:underline">
          Jobs
        </Link>

        {role === 'ROLE_USER' && user && (
          <Dropdown label="My Account">
            <Link to="/profile" className="px-3 py-2 hover:bg-gray-100" role="menuitem">
              Profile
            </Link>
            <Link to="/applications" className="px-3 py-2 hover:bg-gray-100" role="menuitem">
              My Applications
            </Link>
            <button
              onClick={() => {
                logout();
                nav('/');
              }}
              className="text-left px-3 py-2 hover:bg-gray-100"
              role="menuitem"
              type="button"
            >
              Logout
            </button>
          </Dropdown>
        )}

        {role === 'ROLE_ADMIN' && user && (
          <Dropdown label="Admin">
            <Link to="/admin" className="px-3 py-2 hover:bg-gray-100" role="menuitem">
              Create Job
            </Link>
            <Link to="/delete" className="px-3 py-2 hover:bg-gray-100" role="menuitem">
              Delete Job
            </Link>
            <Link to="/manage-users" className="px-3 py-2 hover:bg-gray-100" role="menuitem">
              Manage Users
            </Link>
    
            <button
              onClick={() => {
                logout();
                nav('/');
              }}
              className="text-left px-3 py-2 hover:bg-gray-100"
              role="menuitem"
              type="button"
            >
              Logout
            </button>
          </Dropdown>
        )}

        {!user && (
          <>
            <Link className="btn small secondary" to="/register">
              Register
            </Link>
            <Link className="btn small" to="/login">
              Login
            </Link>
          </>
        )}

        {user && (role !== 'ROLE_USER' && role !== 'ROLE_ADMIN') && (
          <>
            <span className="badge bg-gray-700 px-2 py-1 rounded">{user.username}</span>
            <button
              className="btn small secondary"
              style={{color: 'white'}}
              onClick={() => {
                logout();
                nav('/');
              }}
              type="button"
            >
              Logout
            </button>
          </>
        )}

        {user && (role === 'ROLE_USER' || role === 'ROLE_ADMIN') && (
          <span className="badge bg-indigo-600 px-2 py-1 rounded">{user.username}</span>
        )}
      </div>
    </nav>
  );
};

export default Navbar;
