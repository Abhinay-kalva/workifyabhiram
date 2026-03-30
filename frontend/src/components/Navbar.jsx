import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { Menu, X, Anchor } from 'lucide-react';
import './Navbar.css';

const Navbar = () => {
  const [scrolled, setScrolled] = useState(false);
  const [mobileMenuOpen, setMobileMenuOpen] = useState(false);

  useEffect(() => {
    const handleScroll = () => {
      setScrolled(window.scrollY > 20);
    };
    window.addEventListener('scroll', handleScroll);
    return () => window.removeEventListener('scroll', handleScroll);
  }, []);

  return (
    <nav className={`navbar ${scrolled ? 'scrolled' : ''}`}>
      <div className="nav-container">
        
        <div className="nav-logo">
          <div className="logo-icon">
            <Anchor />
          </div>
          <Link to="/" className="logo-text">
            Urbancraft.
          </Link>
        </div>
        
        <div className="nav-links">
          <div className="nav-links-inner glass">
            <Link to="/services" className="nav-link">Services</Link>
            <Link to="/professionals" className="nav-link">Become a Pro</Link>
            <Link to="/about" className="nav-link">About Us</Link>
          </div>
        </div>

        <div className="nav-actions">
          <Link to="/login" className="btn-login">Login</Link>
          <Link to="/signup" className="btn-signup">Sign Up</Link>
        </div>

        <div className="mobile-menu-btn">
          <button onClick={() => setMobileMenuOpen(!mobileMenuOpen)}>
            {mobileMenuOpen ? <X size={24} /> : <Menu size={24} />}
          </button>
        </div>
      </div>
      
      {/* Mobile Menu Dropdown */}
      {mobileMenuOpen && (
        <div className="mobile-dropdown">
           <Link to="/services" className="nav-link">Services</Link>
           <Link to="/professionals" className="nav-link">Become a Pro</Link>
           <Link to="/login" className="nav-link">Login</Link>
        </div>
      )}
    </nav>
  );
};

export default Navbar;
