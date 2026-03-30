import React from 'react';
import { Link } from 'react-router-dom';
import './Auth.css';

const Signup = () => {
    return (
        <div className="auth-container">
           <div className="auth-card">
              <div className="auth-header">
                  <h2>Create Account</h2>
                  <p>Join over 5 million homes experiencing premium service.</p>
              </div>
              <form className="auth-form" onSubmit={(e) => e.preventDefault()}>
                  <div className="form-group">
                      <label>Full Name</label>
                      <input type="text" className="form-control" placeholder="John Doe" required />
                  </div>
                  <div className="form-group">
                      <label>Email Address</label>
                      <input type="email" className="form-control" placeholder="you@example.com" required />
                  </div>
                  <div className="form-group">
                      <label>Password</label>
                      <input type="password" className="form-control" placeholder="Create a strong password" required />
                  </div>
                  <button type="submit" className="btn-primary">Create Account</button>
              </form>
              <div className="auth-footer">
                  Already have an account? <Link to="/login">Log in</Link>
              </div>
           </div>
        </div>
    )
}

export default Signup;
