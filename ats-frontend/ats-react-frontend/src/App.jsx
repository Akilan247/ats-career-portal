import React from 'react';
import { Routes, Route, Link, useNavigate } from 'react-router-dom';
import { AuthProvider, useAuth } from './context/AuthContext.jsx';
import Register from './pages/Register.jsx';
import Login from './pages/Login.jsx';
import Jobs from './pages/Jobs.jsx';
import JobDetails from './pages/JobDetails.jsx';
import Profile from './pages/Profile.jsx';
import MyApplications from './pages/MyApplications.jsx';
import Admin from './pages/Admin.jsx';
import DeleteJob from './pages/DeleteJobs.jsx';
import Navbar from './pages/Navbar.jsx';
import AdminApplicationsByJob from './pages/AdminApplicationsByJob.jsx';

function Shell() {
  const { user, logout, role } = useAuth();
  const nav = useNavigate();

  return (
    <>
      <Navbar user={user} role={role} logout={() => { logout(); nav('/'); }} />
      <div className="container">
        <Routes>
          <Route path="/" element={<Jobs />} />
          <Route path="/jobs/:id" element={<JobDetails />} />
          <Route path="/register" element={<Register />} />
          <Route path="/login" element={<Login />} />
          <Route path="/profile" element={<Profile />} />
          <Route path="/applications" element={<MyApplications />} />
          <Route path="/admin" element={<Admin />} />
          <Route path="/delete" element={<DeleteJob />} />
          <Route path="/admin/applications/:jobId/:title" element={<AdminApplicationsByJob />} />
        </Routes>
      </div>
    </>
  );
}

export default function App() {
  return (
    <AuthProvider>
      <Shell />
    </AuthProvider>
  );
}
