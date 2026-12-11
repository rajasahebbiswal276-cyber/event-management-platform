import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { CalendarDays, LockKeyhole, Mail } from "lucide-react";
import api from "../../services/api.js";
import { useAuth } from "../../context/AuthContext.jsx";
import { errorMessage } from "../../utils/helpers.js";

export default function Login() {
  const navigate = useNavigate();
  const { login } = useAuth();
  const [form, setForm] = useState({ email: "", password: "" });
  const [error, setError] = useState("");
  const [busy, setBusy] = useState(false);

  const submit = async (e) => {
    e.preventDefault();
    setError("");
    setBusy(true);
    try {
      const { data } = await api.post("/auth/login", form);
      login(data);
      navigate("/dashboard");
    } catch (err) {
      setError(errorMessage(err, "Login failed. Check your email and password."));
    } finally {
      setBusy(false);
    }
  };

  return <AuthScreen>
    <div className="auth-heading"><div className="auth-icon"><CalendarDays /></div><span className="eyebrow">WELCOME BACK</span><h1>Sign in to EventFlow</h1><p>Manage your events and registrations in one place.</p></div>
    <form className="form-stack" onSubmit={submit}>
      <label>Email address<div className="input-icon"><Mail size={17}/><input type="email" value={form.email} onChange={e => setForm({...form,email:e.target.value})} placeholder="you@organization.com" required /></div></label>
      <label>Password<div className="input-icon"><LockKeyhole size={17}/><input type="password" value={form.password} onChange={e => setForm({...form,password:e.target.value})} placeholder="Enter your password" required /></div></label>
      {error && <div className="alert alert-error">{error}</div>}
      <button className="button button-primary button-wide" disabled={busy}>{busy ? "Signing in..." : "Sign in"}</button>
    </form>
    <p className="auth-switch">New to EventFlow? <Link to="/register">Create an organization account</Link></p>
  </AuthScreen>;
}

function AuthScreen({ children }) {
  return <div className="auth-page"><div className="auth-art"><div className="auth-art-content"><div className="brand brand-light"><span className="brand-mark">E</span><span>EventFlow</span></div><div className="art-copy"><span className="eyebrow">YOUR EVENTS, IN SYNC</span><h2>Bring people together. Make every event count.</h2><p>One workspace to publish events, manage registrations and create memorable experiences.</p></div><div className="art-footer">Plan · Publish · Connect</div></div></div><div className="auth-panel"><div className="auth-card">{children}</div></div></div>;
}
export { AuthScreen };
