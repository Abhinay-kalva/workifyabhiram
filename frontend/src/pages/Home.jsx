import React from 'react';
import { ShieldAlert, Zap, Search, ChevronRight, CheckCircle2 } from 'lucide-react';
import './Home.css';

const Home = () => {
  return (
    <div className="home-container">
      <div className="hero-grid">
        
        {/* Left Content */}
        <div className="hero-content">
          <div className="trust-badge glass">
            <CheckCircle2 className="trust-icon" />
            <span>Trusted by over 5 million homes</span>
          </div>
          
          <h1 className="hero-title">
            Expert Home Services, <br/>
            <span className="text-gradient">
              When You Need Them.
            </span>
          </h1>
          
          <p className="hero-subtitle">
            From deep cleaning to sudden plumbing disasters, our verified professionals are just a tap away. Experience premium service at your doorstep.
          </p>
          
          {/* Emergency Button Hero section */}
          <div className="emergency-btn-card">
            
            <div className="emergency-icon-wrapper">
                 <div className="emergency-ping"></div>
                 <ShieldAlert className="emergency-icon" />
            </div>
            
            <div className="emergency-info">
              <h3>Emergency Need?</h3>
              <p>Instant dispatch. Arrives in <span>30 mins</span>.</p>
            </div>
            
            <button className="emergency-arrow">
              <ChevronRight size={24} />
            </button>
          </div>
          
          {/* Search Bar */}
          <div className="search-bar glass">
            <Search className="search-icon" />
            <input 
              type="text" 
              placeholder="Search for 'AC Repair' or 'Cleaning'" 
              className="search-input"
            />
            <button className="search-btn">
              Search
            </button>
          </div>
        </div>
        
        {/* Right Image/Graphic Area */}
        <div className="hero-image-area">
           <div className="hero-image-bg"></div>
           <div className="hero-image-wrapper glass">
              <img src="/hero_image.png" alt="Home Service Professionals" className="hero-img" />
           </div>
           
           {/* Floating Badge */}
           <div className="rating-badge glass">
             <div className="rating-icon">
               ⭐
             </div>
             <div className="rating-text">
               <p>4.9/5</p>
               <p>Average Rating</p>
             </div>
           </div>
        </div>
        
      </div>
    </div>
  );
};

export default Home;
