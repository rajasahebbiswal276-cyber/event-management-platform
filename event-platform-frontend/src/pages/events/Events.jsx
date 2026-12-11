import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { Plus, Search, CalendarDays, MapPin, ArrowUpRight } from "lucide-react";
import api from "../../services/api.js";
import Loading from "../../components/Loading.jsx";
import EmptyState from "../../components/EmptyState.jsx";
import StatusBadge from "../../components/StatusBadge.jsx";
import { errorMessage, formatDate } from "../../utils/helpers.js";

export default function Events() {
  const [events,setEvents]=useState([]);
  const [busy,setBusy]=useState(true);
  const [error,setError]=useState("");
  const [query,setQuery]=useState("");
  const load=async()=>{try{const {data}=await api.get("/events");setEvents(Array.isArray(data)?data:data.content||[]);}catch(e){setError(errorMessage(e));}finally{setBusy(false);}};
  useEffect(()=>{load();},[]);
  const filtered=events.filter(e=>`${e.title} ${e.venue} ${e.status}`.toLowerCase().includes(query.toLowerCase()));
  const updateStatus=async(event,status)=>{try{await api.patch(`/events/${event.id}/status`,{status});await load();}catch(e){setError(errorMessage(e));}};
  const remove=async(event)=>{if(!window.confirm(`Delete "${event.title}"?`))return;try{await api.delete(`/events/${event.id}`);await load();}catch(e){setError(errorMessage(e));}};
  if(busy)return <Loading label="Loading events..."/>;
  return <div className="page">
    <div className="page-header"><div><span className="eyebrow">YOUR WORKSPACE</span><h1>Events</h1><p>Create, publish and manage all your events.</p></div><Link className="button button-primary" to="/events/new"><Plus size={17}/> Create event</Link></div>
    {error&&<div className="alert alert-error">{error}</div>}
    <div className="toolbar"><div className="search-box"><Search size={17}/><input value={query} onChange={e=>setQuery(e.target.value)} placeholder="Search events..."/></div><span className="result-count">{filtered.length} events</span></div>
    {filtered.length===0?<EmptyState title={query?"No matching events":"No events created"} description="Create your first event to get started."/>:
    <div className="event-card-grid">{filtered.map(event=><article className="event-card" key={event.id}>
      <div className="event-card-cover"><CalendarDays size={25}/><StatusBadge value={event.status}/></div>
      <div className="event-card-body"><div className="event-title-line"><h3>{event.title}</h3><Link to={`/events/${event.id}`} className="icon-button" aria-label="Open event"><ArrowUpRight size={17}/></Link></div><p className="event-meta"><MapPin size={14}/>{event.venue || "Venue to be announced"}</p><p className="event-meta"><CalendarDays size={14}/>{formatDate(event.startDateTime)}</p>
      <div className="card-actions"><Link className="button button-secondary button-small" to={`/events/${event.id}`}>Manage</Link>
        {event.status==="PUBLISHED"?<button className="button button-ghost button-small" onClick={()=>updateStatus(event,"UNPUBLISHED")}>Unpublish</button>:<button className="button button-ghost button-small" onClick={()=>updateStatus(event,"PUBLISHED")}>Publish</button>}
        <button className="button button-danger-ghost button-small" onClick={()=>remove(event)}>Delete</button>
      </div></div>
    </article>)}</div>}
  </div>;
}
