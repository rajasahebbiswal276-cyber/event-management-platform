import { useEffect, useState } from "react";
import { CalendarDays, Ticket, Users, CircleCheck, ArrowUpRight, Plus } from "lucide-react";
import { Link } from "react-router-dom";
import api from "../../services/api.js";
import Loading from "../../components/Loading.jsx";
import EmptyState from "../../components/EmptyState.jsx";
import StatusBadge from "../../components/StatusBadge.jsx";
import { errorMessage, formatDate } from "../../utils/helpers.js";

export default function Dashboard() {
  const [data, setData] = useState(null);
  const [busy, setBusy] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => { load(); }, []);
  const load = async () => {
    try {
      const response = await api.get("/dashboard");
      setData(response.data);
    } catch (err) {
      setError(errorMessage(err, "Could not load dashboard."));
    } finally { setBusy(false); }
  };

  if (busy) return <Loading label="Loading your dashboard..." />;
  if (error) return <div className="alert alert-error">{error} <button className="text-button" onClick={load}>Retry</button></div>;
  if (!data) return <EmptyState />;

  const metrics = [
    { label:"Total events", value:data.totalEvents ?? 0, icon:CalendarDays, tone:"purple" },
    { label:"Published events", value:data.publishedEvents ?? 0, icon:CircleCheck, tone:"green" },
    { label:"Draft events", value:data.draftEvents ?? 0, icon:Ticket, tone:"orange" },
    { label:"Total registrations", value:data.totalRegistrations ?? 0, icon:Users, tone:"blue" }
  ];

  return <div className="page">
    <div className="page-header"><div><span className="eyebrow">OVERVIEW</span><h1>Dashboard</h1><p>Here’s what’s happening with your events.</p></div><Link className="button button-primary" to="/events/new"><Plus size={17}/> Create event</Link></div>
    <div className="metric-grid">{metrics.map(m => <div className="metric-card" key={m.label}><div className={`metric-icon ${m.tone}`}><m.icon size={20}/></div><span>{m.label}</span><strong>{m.value}</strong></div>)}</div>
    <div className="dashboard-grid">
      <section className="panel"><div className="panel-heading"><div><h2>Upcoming events</h2><p>Your next scheduled experiences</p></div><Link to="/events" className="subtle-link">View all <ArrowUpRight size={15}/></Link></div>
        {data.upcomingEvents?.length ? <div className="event-list">{data.upcomingEvents.map(event => <Link to={`/events/${event.id}`} className="event-row" key={event.id}><div className="date-tile"><span>{event.startDateTime ? new Date(event.startDateTime).toLocaleString("en",{month:"short"}) : "—"}</span><strong>{event.startDateTime ? new Date(event.startDateTime).getDate() : "—"}</strong></div><div className="row-main"><strong>{event.title}</strong><small>{event.venue || "Venue not set"} · {formatDate(event.startDateTime)}</small></div><StatusBadge value={event.status}/></Link>)}</div> : <EmptyState title="No upcoming events" description="Create an event to start planning."/>}
      </section>
      <section className="panel"><div className="panel-heading"><div><h2>Recent registrations</h2><p>Latest attendee activity</p></div></div>
        {data.recentRegistrations?.length ? <div className="registration-list">{data.recentRegistrations.map((r,i)=><div className="registration-row" key={r.id || r.registrationCode || i}><div className="avatar avatar-soft">{(r.participantName || "A").slice(0,1).toUpperCase()}</div><div className="row-main"><strong>{r.participantName}</strong><small>{r.participantEmail}</small></div><StatusBadge value={r.status}/></div>)}</div> : <EmptyState title="No registrations yet"/>}
      </section>
    </div>
  </div>;
}
