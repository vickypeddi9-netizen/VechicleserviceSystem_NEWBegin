import { useEffect, useState } from "react";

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
        <a className="brand" href="/" aria-label="Vehicle Registration home">
          <span className="brand-mark" aria-hidden="true">VR</span>
          <span>Vehicle<span className="brand-light">Registration</span></span>
        </a>
        <span className="environment">APPLICATION PORTAL</span>
      </header>

      <section className="welcome">
        <p className="eyebrow">VEHICLE SERVICES</p>
        <h1>Registration, made simple.</h1>
        <p className="intro">
          Your starting point for managing vehicle registrations and services.
        </p>
      </section>

      <section className="content" aria-label="Application overview">
        <article className="card">
          <div className="card-icon" aria-hidden="true">01</div>
          <div>
            <h2>Get started</h2>
            <p>Your vehicle registration services will be available here.</p>
          </div>
          <span className="arrow" aria-hidden="true">→</span>
        </article>

        <aside className="status-card">
          <span className={`status-dot ${apiStatus === "UP" ? "online" : ""}`} />
          <div>
            <p className="status-label">BACKEND STATUS</p>
            <p className="status-value">{apiStatus}</p>
          </div>
        </aside>
      </section>

      <footer>Vehicle Registration System</footer>
    </main>
  );
}
