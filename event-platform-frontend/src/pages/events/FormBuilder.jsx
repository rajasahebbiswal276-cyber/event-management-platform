import { useEffect, useState } from "react";
import { Plus, Trash2, GripVertical } from "lucide-react";
import api from "../../services/api.js";
import EmptyState from "../../components/EmptyState.jsx";
import { errorMessage } from "../../utils/helpers.js";

const types=["SHORT_TEXT","LONG_TEXT","EMAIL","PHONE","NUMBER","DROPDOWN","RADIO","CHECKBOX","DATE"];
const blank={label:"",fieldKey:"",fieldType:"SHORT_TEXT",required:false,options:"",placeholder:"",displayOrder:0,validationRegex:""};
export default function FormBuilder({eventId}){
 const [fields,setFields]=useState([]);const [form,setForm]=useState(blank);const [show,setShow]=useState(false);const [error,setError]=useState("");const [busy,setBusy]=useState(false);
 const load=()=>api.get(`/events/${eventId}/registration-form/fields`).then(({data})=>setFields(data||[])).catch(e=>setError(errorMessage(e)));
 useEffect(()=>{load();},[eventId]);
 const submit=async e=>{e.preventDefault();setBusy(true);setError("");try{const payload={...form,options:["DROPDOWN","RADIO","CHECKBOX"].includes(form.fieldType)?form.options.split("\n").map(x=>x.trim()).filter(Boolean):[],displayOrder:Number(form.displayOrder)};await api.post(`/events/${eventId}/registration-form/fields`,payload);setForm(blank);setShow(false);load();}catch(e){setError(errorMessage(e));}finally{setBusy(false);}};
 const remove=async id=>{if(!window.confirm("Delete this form field? Fields with submitted answers may not be deletable."))return;try{await api.delete(`/events/${eventId}/registration-form/fields/${id}`);load();}catch(e){setError(errorMessage(e));}};
 return <div className="subpage"><div className="section-heading"><div><h2>Registration form builder</h2><p>Add custom questions for attendees.</p></div><button className="button button-primary" onClick={()=>setShow(!show)}><Plus size={16}/> Add field</button></div>
 {error&&<div className="alert alert-error">{error}</div>}
 {show&&<form className="panel form-stack compact-form" onSubmit={submit}><label>Question label<input value={form.label} onChange={e=>setForm({...form,label:e.target.value})} required placeholder="What is your role?"/></label><div className="form-grid-two"><label>Field key<input value={form.fieldKey} onChange={e=>setForm({...form,fieldKey:e.target.value})} required pattern="[a-z][a-z0-9_]*" placeholder="attendee_role"/></label><label>Field type<select value={form.fieldType} onChange={e=>setForm({...form,fieldType:e.target.value})}>{types.map(t=><option key={t}>{t}</option>)}</select></label></div>
 {["DROPDOWN","RADIO","CHECKBOX"].includes(form.fieldType)&&<label>Options <span className="optional">(one per line)</span><textarea rows="3" value={form.options} onChange={e=>setForm({...form,options:e.target.value})} placeholder={"Option one\nOption two"}/></label>}
 <label>Placeholder<input value={form.placeholder} onChange={e=>setForm({...form,placeholder:e.target.value})}/></label><div className="form-grid-two"><label>Display order<input type="number" value={form.displayOrder} onChange={e=>setForm({...form,displayOrder:e.target.value})}/></label><label>Validation regex <span className="optional">(optional)</span><input value={form.validationRegex} onChange={e=>setForm({...form,validationRegex:e.target.value})}/></label></div><label className="checkbox-label"><input type="checkbox" checked={form.required} onChange={e=>setForm({...form,required:e.target.checked})}/> Required field</label><div className="form-footer"><button className="button button-primary" disabled={busy}>{busy?"Saving...":"Add field"}</button><button type="button" className="button button-secondary" onClick={()=>setShow(false)}>Cancel</button></div></form>}
 {fields.length===0?<EmptyState title="Your form is empty" description="Add fields to collect attendee information."/>:<div className="field-list">{fields.map(f=><div className="field-row" key={f.id}><GripVertical size={17} className="muted"/><div className="row-main"><strong>{f.label}</strong><small>{f.fieldKey} · {f.fieldType} · {f.required?"Required":"Optional"}</small>{f.options?.length>0&&<small>Options: {f.options.join(", ")}</small>}</div><button className="icon-button danger" onClick={()=>remove(f.id)}><Trash2 size={16}/></button></div>)}</div>}
 </div>;
}
