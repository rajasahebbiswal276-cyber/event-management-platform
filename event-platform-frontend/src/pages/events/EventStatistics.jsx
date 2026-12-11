import { useEffect, useState } from "react";
import { ChartNoAxesCombined, Users, Ticket, Percent } from "lucide-react";
import api from "../../services/api.js";
import Loading from "../../components/Loading.jsx";
import { errorMessage } from "../../utils/helpers.js";

export default function EventStatistics({eventId}){
 const [data,setData]=useState(null);const [busy,setBusy]=useState(true);const [error,setError]=useState("");
 useEffect(()=>{api.get(`/events/${eventId}/statistics`).then(({data})=>setData(data)).catch(e=>setError(errorMessage(e))).finally(()=>setBusy(false));},[eventId]);
 if(busy)return <Loading/>;if(error)return <div className="alert alert-error">{error}</div>;if(!data)return null;
 const metrics=[["Registrations",data.totalRegistrations,Users],["Confirmed",data.confirmedRegistrations,ChartNoAxesCombined],["Seats remaining",data.remainingSeats,Ticket],["Registration rate",`${Number(data.registrationPercentage||0).toFixed(1)}%`,Percent]];
 return <div className="subpage"><div className="section-heading"><div><h2>Event statistics</h2><p>Registration and capacity overview.</p></div></div><div className="metric-grid">{metrics.map(([label,value,Icon])=><div className="metric-card" key={label}><div className="metric-icon blue"><Icon size={20}/></div><span>{label}</span><strong>{value??0}</strong></div>)}</div><div className="panel"><h3>Ticket category performance</h3><div className="table-wrap"><table><thead><tr><th>Category</th><th>Capacity</th><th>Registered</th><th>Remaining</th><th>Registration rate</th></tr></thead><tbody>{(data.ticketCategories||[]).map(t=><tr key={t.ticketCategoryId}><td>{t.ticketCategoryName}</td><td>{t.totalQuantity}</td><td>{t.registeredCount}</td><td>{t.remainingQuantity}</td><td>{Number(t.registrationPercentage||0).toFixed(1)}%</td></tr>)}</tbody></table></div></div></div>;
}
