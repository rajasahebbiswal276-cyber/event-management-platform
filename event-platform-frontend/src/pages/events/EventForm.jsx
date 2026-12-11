import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import api from "../../services/api.js";
import { errorMessage, toLocalDateTimeInput } from "../../utils/helpers.js";

const initial={title:"",description:"",venue:"",startDateTime:"",endDateTime:"",coverImageUrl:""};

export default function EventForm(){
  const {eventId}=useParams();const edit=Boolean(eventId);const navigate=useNavigate();
  const [form,setForm]=useState(initial);const [busy,setBusy]=useState(false);const [error,setError]=useState("");
  useEffect(()=>{if(edit){api.get(`/events/${eventId}`).then(({data})=>setForm({...data,startDateTime:toLocalDateTimeInput(data.startDateTime),endDateTime:toLocalDateTimeInput(data.endDateTime)})).catch(e=>setError(errorMessage(e)));}},[eventId,edit]);
  const update=e=>setForm({...form,[e.target.name]:e.target.value});
  const submit=async e=>{e.preventDefault();setBusy(true);setError("");try{const payload={...form,startDateTime:form.startDateTime,endDateTime:form.endDateTime};const {data}=edit?await api.put(`/events/${eventId}`,payload):await api.post("/events",payload);navigate(`/events/${data.id}`);}catch(e){setError(errorMessage(e));}finally{setBusy(false);}};
  return <div className="page narrow-page"><div className="page-header"><div><span className="eyebrow">EVENT DETAILS</span><h1>{edit?"Edit event":"Create an event"}</h1><p>Set the essential information attendees need.</p></div><Link className="button button-secondary" to="/events">Cancel</Link></div>
    <form className="panel form-stack" onSubmit={submit}>
      <label>Event title<input name="title" value={form.title||""} onChange={update} required maxLength="200" placeholder="e.g. Product & Technology Summit"/></label>
      <label>Description<textarea name="description" value={form.description||""} onChange={update} rows="5" placeholder="Describe what attendees can expect."/></label>
      <label>Venue<input name="venue" value={form.venue||""} onChange={update} placeholder="Venue or online location"/></label>
      <div className="form-grid-two"><label>Start date and time<input type="datetime-local" name="startDateTime" value={form.startDateTime||""} onChange={update} required/></label><label>End date and time<input type="datetime-local" name="endDateTime" value={form.endDateTime||""} onChange={update} required/></label></div>
      <label>Cover image URL<input type="url" name="coverImageUrl" value={form.coverImageUrl||""} onChange={update} placeholder="https://example.com/event-banner.jpg"/></label>
      {error&&<div className="alert alert-error">{error}</div>}
      <div className="form-footer"><button className="button button-primary" disabled={busy}>{busy?"Saving...":edit?"Save changes":"Create event"}</button></div>
    </form>
  </div>;
}
