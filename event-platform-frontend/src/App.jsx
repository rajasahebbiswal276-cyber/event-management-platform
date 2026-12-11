import { Routes, Route, Navigate } from "react-router-dom";
import ProtectedRoute from "./components/ProtectedRoute.jsx";
import AppLayout from "./layouts/AppLayout.jsx";
import Login from "./pages/auth/Login.jsx";
import Register from "./pages/auth/Register.jsx";
import Dashboard from "./pages/dashboard/Dashboard.jsx";
import Events from "./pages/events/Events.jsx";
import EventForm from "./pages/events/EventForm.jsx";
import EventDetail from "./pages/events/EventDetail.jsx";
import Participants from "./pages/participants/Participants.jsx";
import PublicEvent from "./pages/public/PublicEvent.jsx";

export default function App() {
  return <Routes>
    <Route path="/" element={<Navigate to="/dashboard" replace />} />
    <Route path="/login" element={<Login />} />
    <Route path="/register" element={<Register />} />
    <Route path="/public/events/:slug" element={<PublicEvent />} />
    <Route element={<ProtectedRoute />}>
      <Route element={<AppLayout />}>
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/events" element={<Events />} />
        <Route path="/events/new" element={<EventForm />} />
        <Route path="/events/:eventId" element={<EventDetail />} />
        <Route path="/events/:eventId/edit" element={<EventForm />} />
        <Route path="/participants" element={<Participants />} />
      </Route>
    </Route>
    <Route path="*" element={<div className="not-found"><h1>404</h1><p>Page not found.</p><a href="/dashboard">Back to workspace</a></div>} />
  </Routes>;
}
