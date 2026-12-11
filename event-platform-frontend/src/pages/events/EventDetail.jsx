import { useEffect, useState } from "react";
import { Link, useParams } from "react-router-dom";
import { ArrowLeft, ExternalLink, Settings2, Ticket, ClipboardList, Users, ChartNoAxesCombined, Globe } from "lucide-react";
import api from "../../services/api.js";
import Loading from "../../components/Loading.jsx";
import StatusBadge from "../../components/StatusBadge.jsx";
import { errorMessage, formatDate } from "../../utils/helpers.js";
import TicketCategories from "./TicketCategories.jsx";
import FormBuilder from "./FormBuilder.jsx";
import LandingPageEditor from "./LandingPageEditor.jsx";
import EventStatistics from "./EventStatistics.jsx";

export default function EventDetail(){
  const {eventId}=useParams();const [event,setEvent]=useState(null);const [tab,setTab]=useState("overview");const [error,setError]=useState("");const [busy,setBusy]=useState(true);
  const load=()=>api.get(`/events/${eventId}`).then(({data})=>setEvent(data)).catch(e=>setError(errorMessage(e))).finally(()=>setBusy(false));
  useEffect(()=>{load();},[eventId]);
  if(busy)return <Loading label="Loading event..."/>;if(error)return <div className="alert alert-error">{error}</div>;if(!event)return null;
  const tabs=[["overview","Overview",Settings2],["tickets","Ticket categories",Ticket],["form","Registration form",ClipboardList],["landing","Landing page",Globe],["stats","Statistics",ChartNoAxesCombined]];
  return <div className="page">
    <Link to="/events" className="back-link"><ArrowLeft size={16}/> All events</Link>
    <div className="page-header"><div><span className="eyebrow">EVENT WORKSPACE</span><h1>{event.title}</h1><p>{event.venue} · {formatDate(event.startDateTime)}</p></div><div className="header-actions"><StatusBadge value={event.status}/><Link className="button button-secondary" to={`/events/${event.id}/edit`}>Edit details</Link></div></div>
    <div className="tab-bar">{tabs.map(([key,label,Icon])=><button key={key} className={tab===key?"tab active":"tab"} onClick={()=>setTab(key)}><Icon size={16}/>{label}</button>)}</div>
    {tab==="overview"&&<div className="detail-grid"><section className="panel"><h2>Event information</h2><p className="detail-description">{event.description||"No description added."}</p><div className="detail-facts"><div><small>Start</small><strong>{formatDate(event.startDateTime)}</strong></div><div><small>End</small><strong>{formatDate(event.endDateTime)}</strong></div><div><small>Venue</small><strong>{event.venue||"Not set"}</strong></div><div><small>Public URL slug</small><strong>{event.slug}</strong></div></div></section><section className="panel"><h2>Quick links</h2><div className="quick-links"><button onClick={()=>setTab("tickets")}><Ticket/> Manage ticket categories</button><button onClick={()=>setTab("form")}><ClipboardList/> Build registration form</button><button onClick={()=>setTab("landing")}><Globe/> Edit landing page</button><Link to="/participants"><Users/> View participants</Link><button onClick={()=>window.open(`/public/events/${event.slug}`,"_blank")}><ExternalLink/> Open public page</button></div></section></div>}
    {tab==="tickets"&&<TicketCategories eventId={eventId}/>}
    {tab==="form"&&<FormBuilder eventId={eventId}/>}
    {tab==="landing"&&<LandingPageEditor eventId={eventId}/>}
    {tab==="stats"&&<EventStatistics eventId={eventId}/>}
  </div>;
}
