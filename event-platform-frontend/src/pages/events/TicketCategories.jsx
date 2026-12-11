import { useEffect, useState } from "react";
import { Plus, Trash2 } from "lucide-react";
import api from "../../services/api.js";
import EmptyState from "../../components/EmptyState.jsx";
import { errorMessage, formatDate } from "../../utils/helpers.js";

const blank={name:"",description:"",totalQuantity:100,registrationStartDate:"",registrationEndDate:""};
export default function TicketCategories({eventId}){
  const [items,setItems]=useState([]);const [form,setForm]=useState(blank);const [show,setShow]=useState(false);const [error,setError]=useState("");const [busy,setBusy]=useState(false);
  const load=()=>api.get(`/events/${eventId}/ticket-categories`).then(({data})=>setItems(data||[])).catch(e=>setError(errorMessage(e)));
  useEffect(()=>{load();},[eventId]);
  const submit=async e=>{e.preventDefault();setBusy(true);setError("");try{await api.post(`/events/${eventId}/ticket-categories`,{...form,totalQuantity:Number(form.totalQuantity)});setForm(blank);setShow(false);await load();}catch(e){setError(errorMessage(e));}finally{setBusy(false);}};
  const remove=async id=>{if(!window.confirm("Delete this ticket category?"))return;try{await api.delete(`/events/${eventId}/ticket-categories/${id}`);load();}catch(e){setError(errorMessage(e));}};
  return <div className="subpage"><div className="section-heading"><div><h2>Ticket categories</h2><p>Define free ticket types and available capacity.</p></div><button className="button button-primary" onClick={()=>setShow(!show)}><Plus size={16}/> Add category</button></div>
    {error&&<div className="alert alert-error">{error}</div>}
    {show&&<form className="panel form-stack compact-form" onSubmit={submit}><label>Category name<input value={form.name} onChange={e=>setForm({...form,name:e.target.value})} required placeholder="General Admission"/></label><label>Description<input value={form.description} onChange={e=>setForm({...form,description:e.target.value})} placeholder="Optional details"/></label><label>Total quantity<input type="number" min="1" value={form.totalQuantity} onChange={e=>setForm({...form,totalQuantity:e.target.value})} required/></label><div className="form-grid-two"><label>Registration opens<input type="datetime-local" value={form.registrationStartDate} onChange={e=>setForm({...form,registrationStartDate:e.target.value})} required/></label><label>Registration closes<input type="datetime-local" value={form.registrationEndDate} onChange={e=>setForm({...form,registrationEndDate:e.target.value})} required/></label></div><div className="form-footer"><button className="button button-primary" disabled={busy}>{busy?"Saving...":"Save category"}</button><button type="button" className="button button-secondary" onClick={()=>setShow(false)}>Cancel</button></div></form>}
    {items.length===0?<EmptyState title="No ticket categories" description="Add a category so attendees can choose a ticket."/>:<div className="table-wrap"><table><thead><tr><th>Category</th><th>Capacity</th><th>Registered</th><th>Remaining</th><th>Registration window</th><th></th></tr></thead><tbody>{items.map(t=><tr key={t.id}><td><strong>{t.name}</strong><small className="table-sub">{t.description}</small></td><td>{t.totalQuantity}</td><td>{t.registeredCount}</td><td><strong>{t.remainingQuantity}</strong></td><td>{formatDate(t.registrationStartDate)}<small className="table-sub">to {formatDate(t.registrationEndDate)}</small></td><td><button className="icon-button danger" onClick={()=>remove(t.id)} aria-label="Delete category"><Trash2 size={16}/></button></td></tr>)}</tbody></table></div>}
  </div>;
}
