import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Building2 } from "lucide-react";
import api from "../../services/api.js";
import { errorMessage } from "../../utils/helpers.js";
import { AuthScreen } from "./Login.jsx";

export default function Register() {
  const navigate = useNavigate();
  const [form, setForm] = useState({ organizationName:"", email:"", phone:"", password:"", logoUrl:"", description:"" });
  const [error, setError] = useState("");
  const [busy, setBusy] = useState(false);

  const update = (e) => setForm({ ...form, [e.target.name]: e.target.value });
  const submit = async (e) => {
    e.preventDefault();
    setError("");
    setBusy(true);
    try {
      await api.post("/auth/register", form);
      navigate("/login", { state: { message: "Organization created. Please sign in." } });
    } catch (err) {
      setError(errorMessage(err, "Registration failed."));
    } finally {
      setBusy(false);
    }
  };

  return <AuthScreen>
    <div className="auth-heading"><div className="auth-icon"><Building2 /></div><span className="eyebrow">GET STARTED</span><h1>Create your workspace</h1><p>Register your organization to start managing events.</p></div>
    <form className="form-stack" onSubmit={submit}>
      <label>Organization name<input name="organizationName" value={form.organizationName} onChange={update} placeholder="Your organization" maxLength="150" required /></label>
      <div className="form-grid-two">
        <label>Email address<input type="email" name="email" value={form.email} onChange={update} placeholder="name@company.com" required /></label>
        <label>Phone number<input type="tel" name="phone" value={form.phone} onChange={update} placeholder="9876543210" required /></label>
      </div>
      <label>Password<input type="password" name="password" value={form.password} onChange={update} minLength="8" placeholder="At least 8 characters" required /></label>
      <label>Logo URL <span className="optional">(optional)</span><input type="url" name="logoUrl" value={form.logoUrl} onChange={update} placeholder="https://..." /></label>
      <label>Description <span className="optional">(optional)</span><textarea name="description" value={form.description} onChange={update} rows="2" placeholder="Tell attendees about your organization" /></label>
      {error && <div className="alert alert-error">{error}</div>}
      <button className="button button-primary button-wide" disabled={busy}>{busy ? "Creating account..." : "Create organization"}</button>
    </form>
    <p className="auth-switch">Already registered? <Link to="/login">Sign in</Link></p>
  </AuthScreen>;
}
