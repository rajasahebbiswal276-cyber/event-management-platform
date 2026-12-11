import { NavLink, Outlet, useNavigate } from "react-router-dom";
import { CalendarDays, LayoutDashboard, LogOut, Users, Plus, Menu, X, Ticket } from "lucide-react";
import { useState } from "react";
import { useAuth } from "../context/AuthContext.jsx";

export default function AppLayout() {
  const { organization, logout } = useAuth();
  const navigate = useNavigate();
  const [open, setOpen] = useState(false);

  const signOut = () => {
    logout();
    navigate("/login");
  };

  const links = [
    { to: "/dashboard", label: "Overview", icon: LayoutDashboard },
    { to: "/events", label: "Events", icon: CalendarDays },
    { to: "/participants", label: "Participants", icon: Users }
  ];

  return (
    <div className="app-shell">
      <aside className={`sidebar ${open ? "sidebar-open" : ""}`}>
        <div className="brand"><span className="brand-mark">E</span><span>EventFlow</span></div>
        <div className="workspace-label">WORKSPACE</div>
        <nav className="side-nav">
          {links.map(({ to, label, icon: Icon }) => (
            <NavLink key={to} to={to} onClick={() => setOpen(false)} className={({ isActive }) => isActive ? "nav-link active" : "nav-link"}>
              <Icon size={18} />{label}
            </NavLink>
          ))}
        </nav>
        <div className="sidebar-bottom">
          <div className="org-mini"><div className="avatar">{(organization?.name || "O").slice(0,1).toUpperCase()}</div><div className="org-mini-text"><strong>{organization?.name || "Organization"}</strong><small>{organization?.email || ""}</small></div></div>
          <button className="nav-link logout-button" onClick={signOut}><LogOut size={18} />Sign out</button>
        </div>
      </aside>
      {open && <button className="mobile-overlay" aria-label="Close menu" onClick={() => setOpen(false)} />}
      <main className="main-area">
        <header className="topbar">
          <button className="mobile-menu icon-button" onClick={() => setOpen(!open)} aria-label="Toggle navigation">{open ? <X /> : <Menu />}</button>
          <div><span className="topbar-eyebrow">EVENT MANAGEMENT</span><strong>{organization?.name || "Organization workspace"}</strong></div>
          <button className="top-create" onClick={() => navigate("/events/new")}><Plus size={16}/> Create event</button>
        </header>
        <div className="page-content"><Outlet /></div>
      </main>
    </div>
  );
}
