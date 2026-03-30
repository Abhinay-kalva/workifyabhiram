import React from 'react';
import { Link } from 'react-router-dom';
import './Auth.css';

const Login = () => {
    return (
        <div className="auth-container">
           <div className="auth-card">
              <div className="auth-header">
                  <h2>Welcome Back</h2>
                  <p>Log in to access your bookings and premium services.</p>
              </div>
              <form className="auth-form" onSubmit={(e) => e.preventDefault()}>
                  <div className="form-group">
                      <label>Email Address</label>
                      <input type="email" className="form-control" placeholder="you@example.com" required />
                  </div>
                  <div className="form-group">
                      <label>Password</label>
                      <input type="password" className="form-control" placeholder="••••••••" required />
                  </div>
                  <button type="submit" className="btn-primary">Sign In</button>
              </form>
              <div className="auth-footer">
                  Don't have an account? <Link to="/signup">Sign up</Link>
              </div>
           </div>
        </div>
    )
}

export default Login;
