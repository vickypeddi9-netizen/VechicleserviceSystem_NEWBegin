import { useEffect, useState } from "react";
import { Link, Navigate, Route, Routes } from "react-router-dom";

import {VechicleRegistration} from "./Components/VechicleRegistration.jsx";
import CustomerRegistration from "./Components/CustomerRegistration.jsx";
import Dashboard from "./Components/Dashboard.tsx";

export default function App() {
  const [apiStatus, setApiStatus] = useState("Checking...");

  useEffect(() => {
    let active = true;

    fetch("/api/health")
      .then((response) => {
        if (!response.ok) {
          throw new Error(`Backend returned ${response.status}`);
        }
        return response.json();
      })
      .then((health) => {
        if (active) setApiStatus(health.status);
      })
      .catch(() => {
        if (active) setApiStatus("Unavailable");
      });

    return () => {
      active = false;
    };
  }, []);

  return (
    <main className="page">
      <header className="topbar">
        <Link className="brand" to="/" aria-label="Vehicle Service Management System">
          <span className="brand-mark" aria-hidden="true">VR</span>

        </Link>
        <Link className="brand" to="/customerregister">Register Customer</Link>
        <Link className="brand" to="/vechicleregister">Register Vechicle</Link>
        <span className="environment">APPLICATION PORTAL</span>
      </header>

      <Routes>
        <Route
          path="/none"
          element={
            <>
              <section className="welcome">
                <p className="eyebrow">VEHICLE SERVICES</p>
                <h1>Registration, made simple.</h1>
                <p className="intro">
                  Your starting point for managing vehicle registrations and services.
                </p>
              </section>

              <section className="content" aria-label="Application overview">
                <Link className="card card-link" to="/vechicleregister">
                  <div className="card-icon" aria-hidden="true">01</div>
                  <div>
                    <h2>Get started</h2>
                    <p>Register a vehicle and manage its information.</p>
                  </div>
                  <span className="arrow" aria-hidden="true">→</span>
                </Link>
              </section>
            </>
          }
        />
        <Route
          path="/vechicleregister"
          element={
            <section className="registration-page">
              <VechicleRegistration />
            </section>
          }
        />
        <Route
            path="/customerregister"
            element={
                <CustomerRegistration />
            }
        />
        <Route path="/" element={<Dashboard />} />
        <Route path="/registerVechicle" element={<VechicleRegistration />} />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>

      <footer>Vehicle Registration System</footer>
    </main>
  );
}
