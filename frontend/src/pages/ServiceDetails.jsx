import React from 'react';
import { useParams } from 'react-router-dom';
import { ShieldAlert, Clock, CheckCircle } from 'lucide-react';
import './ServiceDetails.css';

const ServiceDetails = () => {
  const { id } = useParams();
  const title = id ? id.charAt(0).toUpperCase() + id.slice(1) : 'Service';
  
  const isEmergencyEligible = ['plumbing', 'electrical'].includes(id?.toLowerCase());

  return (
    <div className="details-container">
       <div className="details-header">
          <h1>{title} Services</h1>
          <p>Book a verified {title} expert for your home.</p>
       </div>
       
       <div className="options-grid">
           {/* Standard Booking Card */}
           <div className="option-card standard-card">
              <div className="option-badge standard-badge"><Clock size={16}/> Standard</div>
              <h2>Schedule a Visit</h2>
              <p>Book our professionals at your preferred time slot.</p>
              <ul className="benefits-list">
                 <li><CheckCircle size={16}/> Flexible scheduling</li>
                 <li><CheckCircle size={16}/> Upfront transparent pricing</li>
                 <li><CheckCircle size={16}/> 30-day service guarantee</li>
              </ul>
              <div className="price-tag">from $49</div>
              <button className="btn-book">Select Time Slot</button>
           </div>
           
           {/* Emergency Booking Card */}
           {isEmergencyEligible && (
              <div className="option-card emergency-card">
                 <div className="emergency-bg-pulse"></div>
                 <div className="option-badge emergency-badge"><ShieldAlert size={16}/> Instant Dispatch</div>
                 <h2>Emergency Request</h2>
                 <p>For urgent critical issues. We bypass scheduling and ping the nearest available professional.</p>
                 <ul className="benefits-list">
                    <li><CheckCircle size={16}/> Arrives within 30 minutes</li>
                    <li><CheckCircle size={16}/> Dedicated priority support</li>
                    <li><CheckCircle size={16}/> Surge pricing applies (1.5x)</li>
                 </ul>
                 <div className="price-tag">from $75 <span className="surge-text">includes priority fee</span></div>
                 <button className="btn-emergency-book">Dispatch Now</button>
              </div>
           )}
       </div>
    </div>
  )
}

export default ServiceDetails;
