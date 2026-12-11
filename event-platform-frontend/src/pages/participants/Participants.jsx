
import { useEffect, useState } from "react";
import { Download, Search, XCircle } from "lucide-react";
import api from "../../services/api.js";
import Loading from "../../components/Loading.jsx";
import EmptyState from "../../components/EmptyState.jsx";
import StatusBadge from "../../components/StatusBadge.jsx";
import { errorMessage, formatDate } from "../../utils/helpers.js";

export default function Participants() {
  const [events, setEvents] = useState([]);
  const [eventId, setEventId] = useState("");
  const [participants, setParticipants] = useState([]);
  const [search, setSearch] = useState("");
  const [status, setStatus] = useState("");
  const [category, setCategory] = useState("");
  const [categories, setCategories] = useState([]);
  const [busy, setBusy] = useState(true);
  const [error, setError] = useState("");
  const [cancelling, setCancelling] = useState("");

  useEffect(() => {
    api.get("/events")
      .then(({ data }) => {
        const list = Array.isArray(data) ? data : data.content || [];
        setEvents(list);
        if (list.length) setEventId(String(list[0].id));
      })
      .catch(e => setError(errorMessage(e)))
      .finally(() => setBusy(false));
  }, []);

  useEffect(() => {
    if (!eventId) return;

    api.get(`/events/${eventId}/ticket-categories`)
      .then(({ data }) => setCategories(data || []))
      .catch(() => setCategories([]));
  }, [eventId]);

  const load = async () => {
    if (!eventId) return;

    setBusy(true);
    setError("");

    try {
      const params = {};

      if (search.trim()) params.search = search.trim();
      if (status) params.status = status;
      if (category) params.ticketCategoryId = category;

      const { data } = await api.get(
        `/events/${eventId}/participants`,
        { params }
      );

      setParticipants(
        data?.participants || data?.content || data || []
      );
    } catch (e) {
      setError(errorMessage(e));
    } finally {
      setBusy(false);
    }
  };

  useEffect(() => {
    if (eventId) load();
  }, [eventId, status, category]);

  const cancelRegistration = async (participant) => {
    const confirmed = window.confirm(
      `Are you sure you want to cancel registration for ${participant.participantName}?`
    );

    if (!confirmed) return;

    setCancelling(participant.registrationCode);
    setError("");

    try {
      await api.patch(
        `/registrations/${participant.registrationCode}/cancel`
      );

      alert("Registration cancelled successfully.");

      await load();
    } catch (e) {
      setError(errorMessage(e));
    } finally {
      setCancelling("");
    }
  };

  const exportCsv = async () => {
    try {
      const params = {};

      if (search.trim()) params.search = search.trim();
      if (status) params.status = status;
      if (category) params.ticketCategoryId = category;

      const { data } = await api.get(
        `/events/${eventId}/participants/export`,
        { params, responseType: "blob" }
      );

      const url = URL.createObjectURL(
        new Blob([data], { type: "text/csv;charset=utf-8" })
      );

      const a = document.createElement("a");
      a.href = url;
      a.download = `event-${eventId}-participants.csv`;
      a.click();

      URL.revokeObjectURL(url);
    } catch (e) {
      setError(errorMessage(e));
    }
  };

  if (busy && !events.length) return <Loading />;

  return (
    <div className="page">
      <div className="page-header">
        <div>
          <span className="eyebrow">ATTENDEE MANAGEMENT</span>
          <h1>Participants</h1>
          <p>Search, filter, cancel and export event registrations.</p>
        </div>

        <button
          className="button button-secondary"
          onClick={exportCsv}
          disabled={!eventId}
        >
          <Download size={17} />
          Export CSV
        </button>
      </div>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="panel filters">
        <label>
          Event
          <select
            value={eventId}
            onChange={e => setEventId(e.target.value)}
          >
            <option value="">Choose event</option>
            {events.map(e => (
              <option key={e.id} value={e.id}>
                {e.title}
              </option>
            ))}
          </select>
        </label>

        <label>
          Status
          <select
            value={status}
            onChange={e => setStatus(e.target.value)}
          >
            <option value="">All statuses</option>
            <option value="CONFIRMED">CONFIRMED</option>
            <option value="CANCELLED">CANCELLED</option>
          </select>
        </label>

        <label>
          Ticket category
          <select
            value={category}
            onChange={e => setCategory(e.target.value)}
          >
            <option value="">All categories</option>
            {categories.map(c => (
              <option key={c.id} value={c.id}>
                {c.name}
              </option>
            ))}
          </select>
        </label>

        <label className="filter-search">
          Search
          <input
            value={search}
            onChange={e => setSearch(e.target.value)}
            onKeyDown={e => e.key === "Enter" && load()}
            placeholder="Name or email"
          />
        </label>

        <button
          className="button button-primary filter-button"
          onClick={load}
        >
          <Search size={16} />
          Apply
        </button>
      </div>

      {busy ? (
        <Loading label="Loading participants..." />
      ) : participants.length === 0 ? (
        <EmptyState
          title="No participants found"
          description="Try changing your filters or wait for registrations."
        />
      ) : (
        <div className="panel table-panel">
          <div className="table-wrap">
            <table>
              <thead>
                <tr>
                  <th>Participant</th>
                  <th>Registration code</th>
                  <th>Ticket category</th>
                  <th>Registered</th>
                  <th>Status</th>
                  <th>Action</th>
                </tr>
              </thead>

              <tbody>
                {participants.map((p, i) => (
                  <tr key={p.id || p.registrationCode || i}>
                    <td>
                      <strong>{p.participantName}</strong>
                      <small className="table-sub">
                        {p.participantEmail}
                      </small>
                    </td>

                    <td>{p.registrationCode}</td>

                    <td>
                      {p.ticketCategoryName ||
                        p.ticketCategory?.name ||
                        "—"}
                    </td>

                    <td>{formatDate(p.registeredAt)}</td>

                    <td>
                      <StatusBadge value={p.status} />
                    </td>

                    <td>
                      {p.status === "CONFIRMED" ? (
                        <button
                          className="button button-secondary"
                          onClick={() => cancelRegistration(p)}
                          disabled={
                            cancelling === p.registrationCode
                          }
                        >
                          <XCircle size={16} />
                          {cancelling === p.registrationCode
                            ? "Cancelling..."
                            : "Cancel"}
                        </button>
                      ) : (
                        <span>—</span>
                      )}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}
    </div>
  );
}
