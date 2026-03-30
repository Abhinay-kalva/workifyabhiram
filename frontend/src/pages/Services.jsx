import React from 'react';
import { Link } from 'react-router-dom';
import { Wrench, Zap, Scissors, Droplets, PaintRoller, Sparkles, ChevronRight, ShieldAlert } from 'lucide-react';
import './Services.css';

const Services = () => {
  const categories = [
    { id: 1, name: 'Plumbing', desc: 'Expert pipe repairs, leak fixing, and installations.', icon: <Droplets size={32} />, isEmergency: true },
    { id: 2, name: 'Electrical', desc: 'Wiring, appliance repairs, and safe electrical fixes.', icon: <Zap size={32} />, isEmergency: true },
    { id: 3, name: 'Home Cleaning', desc: 'Deep cleaning, sofas, bathrooms, and full house sweeping.', icon: <Sparkles size={32} />, isEmergency: false },
    { id: 4, name: 'Appliance Repair', desc: 'AC, Refrigerator, and Washing machine experts.', icon: <Wrench size={32} />, isEmergency: false },
    { id: 5, name: 'Salon at Home', desc: 'Premium haircuts, spa, and makeup at your doorstep.', icon: <Scissors size={32} />, isEmergency: false },
    { id: 6, name: 'Painting', desc: 'Professional interior and exterior wall painting.', icon: <PaintRoller size={32} />, isEmergency: false },
  ];

  return (
    <div className="services-container">
      <div className="services-header">
        <h1 className="services-title">Explore Our Services</h1>
        <p className="services-subtitle">
          Whatever your home needs, we've got a verified professional ready to help. From emergency repairs to relaxing salon treatments.
        </p>
      </div>

      <div className="services-grid">
        {categories.map((cat) => (
          <Link to={`/services/${cat.name.toLowerCase()}`} key={cat.id} className="service-card glass">
            {cat.isEmergency && (
              <div className="service-emergency-badge">
                <ShieldAlert size={14} /> 24/7
              </div>
            )}
            <div className="service-icon-wrapper">
              {cat.icon}
            </div>
            <h3>{cat.name}</h3>
            <p>{cat.desc}</p>
            <div className="service-action">
              View options <ChevronRight size={18} />
            </div>
          </Link>
        ))}
      </div>
    </div>
  );
};

export default Services;
