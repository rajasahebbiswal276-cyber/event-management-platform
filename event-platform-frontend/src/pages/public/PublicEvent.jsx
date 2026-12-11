
import { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import {
  CalendarDays,
  MapPin,
  Ticket,
  CheckCircle2
} from "lucide-react";

import api from "../../services/api.js";
import Loading from "../../components/Loading.jsx";
import {
  errorMessage,
  formatDate
} from "../../utils/helpers.js";

export default function PublicEvent() {
  const { slug } = useParams();

  const [event, setEvent] = useState(null);
  const [page, setPage] = useState(null);
  const [categories, setCategories] = useState([]);
  const [fields, setFields] = useState([]);

  const [form, setForm] = useState({
    participantName: "",
    participantEmail: "",
    participantPhone: "",
    ticketCategoryId: "",
    customFields: []
  });

  const [busy, setBusy] = useState(true);
  const [sending, setSending] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState(null);

  useEffect(() => {
    let active = true;

    const loadEvent = async () => {
      try {
        const { data } = await api.get(`/public/events/${slug}`);

        if (!active) return;

        setEvent(data);

        const [lp, tc, ff] = await Promise.allSettled([
          api.get(`/public/events/${slug}/landing-page`),
          api.get(`/events/${data.id}/ticket-categories`),
          api.get(`/public/events/${data.id}/registration-form`)
        ]);

        if (!active) return;

        if (lp.status === "fulfilled") {
          setPage(lp.value.data);
        }

        if (tc.status === "fulfilled") {
          setCategories(tc.value.data || []);
        }

        if (ff.status === "fulfilled") {
          setFields(ff.value.data || []);
        }
      } catch (e) {
        if (active) {
          setError(
            errorMessage(
              e,
              "This event could not be found or is not published."
            )
          );
        }
      } finally {
        if (active) {
          setBusy(false);
        }
      }
    };

    loadEvent();

    return () => {
      active = false;
    };
  }, [slug]);

  // Get the current value of a custom field.
  const getCustomValue = (fieldId) => {
    const field = form.customFields.find(
      item => item.formFieldId === fieldId
    );

    return field?.fieldValue ?? "";
  };

  // Update a custom field answer.
  const setCustom = (fieldId, value) => {
    setForm(old => {
      const existing = old.customFields.filter(
        item => item.formFieldId !== fieldId
      );

      return {
        ...old,
        customFields: [
          ...existing,
          {
            formFieldId: fieldId,
            fieldValue: value
          }
        ]
      };
    });
  };

  // Submit registration.
  const submit = async (e) => {
    e.preventDefault();
    setError("");

    if (!form.ticketCategoryId) {
      setError("Please select a ticket category.");
      return;
    }

    // Validate required fields only.
    for (const field of fields) {
      const value = getCustomValue(field.id);

      if (field.required && !String(value).trim()) {
        setError(`${field.label} is required.`);
        return;
      }
    }

    setSending(true);

    try {
      // Include required fields.
      // Include optional fields only when they have a value.
      const customFields = fields
        .filter(field => {
          const value = getCustomValue(field.id);

          return (
            field.required ||
            String(value).trim() !== ""
          );
        })
        .map(field => ({
          formFieldId: field.id,
          fieldValue: getCustomValue(field.id).trim()
        }));

      const payload = {
        participantName: form.participantName.trim(),
        participantEmail: form.participantEmail.trim(),
        participantPhone: form.participantPhone.trim(),
        ticketCategoryId: Number(form.ticketCategoryId),
        customFields
      };

      const { data } = await api.post(
        `/public/events/${event.id}/registrations`,
        payload
      );

      setSuccess(data);

    } catch (e) {
      setError(
        errorMessage(
          e,
          "Registration failed. Please try again."
        )
      );
    } finally {
      setSending(false);
    }
  };

  if (busy) {
    return <Loading label="Loading event page..." />;
  }

  if (error && !event) {
    return (
      <div className="public-error">
        <h1>Event unavailable</h1>
        <p>{error}</p>
        <Link to="/login">Organization sign in</Link>
      </div>
    );
  }

  if (!event) {
    return null;
  }

  const heroTitle = page?.heroTitle || event.title;

  return (
    <div
      className="public-page"
      style={{
        "--public-primary": page?.primaryColor || "#2563EB",
        "--public-bg": page?.backgroundColor || "#fff",
        fontFamily: page?.fontFamily || "Inter, sans-serif"
      }}
    >
      <header className="public-nav">
        <div className="brand">
          <span className="brand-mark">E</span>
          <span>EventFlow</span>
        </div>

        <a
          href="#register"
          className="button button-primary button-small"
        >
          Register now
        </a>
      </header>

      <section
        className="public-hero"
        style={
          page?.bannerImageUrl
            ? {
                backgroundImage:
                  `linear-gradient(90deg,rgba(10,15,30,.82),rgba(10,15,30,.35)),url(${page.bannerImageUrl})`
              }
            : {}
        }
      >
        <div className="public-hero-inner">
          <span className="eyebrow">YOU’RE INVITED</span>

          <h1>{heroTitle}</h1>

          <h2>
            {page?.heroSubtitle ||
              "An experience worth being part of."}
          </h2>

          <p>
            {page?.heroDescription || event.description}
          </p>

          <div className="public-event-facts">
            <span>
              <CalendarDays size={17} />
              {formatDate(event.startDateTime)}
            </span>

            <span>
              <MapPin size={17} />
              {event.venue || "Venue to be announced"}
            </span>
          </div>

          <a href="#register" className="button button-primary">
            Reserve your place
          </a>
        </div>
      </section>

      <main className="public-content">
        <div className="public-main-column">
          {(page?.sections || [])
            .filter(section => section.enabled)
            .sort(
              (a, b) => a.displayOrder - b.displayOrder
            )
            .map(section => (
              <section
                className="public-section"
                key={section.id}
              >
                <span className="eyebrow">
                  {section.sectionType}
                </span>

                <h2>{section.sectionTitle}</h2>

                {section.imageUrl && (
                  <img
                    className="section-image"
                    src={section.imageUrl}
                    alt=""
                  />
                )}

                <p>{section.content}</p>
              </section>
            ))}
        </div>

        <aside className="public-register" id="register">
          {success ? (
            <div className="success-card">
              <CheckCircle2 size={40} />

              <h2>You're registered!</h2>

              <p>Your registration has been received.</p>

              <div className="registration-code">
                {success.registrationCode}
              </div>

              <small>
                Save this registration code for your records.
              </small>
            </div>
          ) : (
            <form
              className="panel form-stack"
              onSubmit={submit}
            >
              <span className="eyebrow">SAVE YOUR SEAT</span>

              <h2>Register for this event</h2>

              <p className="muted">
                Complete the details below to reserve your place.
              </p>

              <label>
                Full name

                <input
                  type="text"
                  value={form.participantName}
                  onChange={e =>
                    setForm(old => ({
                      ...old,
                      participantName: e.target.value
                    }))
                  }
                  required
                  maxLength="150"
                />
              </label>

              <label>
                Email address

                <input
                  type="email"
                  value={form.participantEmail}
                  onChange={e =>
                    setForm(old => ({
                      ...old,
                      participantEmail: e.target.value
                    }))
                  }
                  required
                />
              </label>

              <label>
                Phone number

                <input
                  type="tel"
                  value={form.participantPhone}
                  onChange={e =>
                    setForm(old => ({
                      ...old,
                      participantPhone: e.target.value
                    }))
                  }
                  pattern="[0-9]{10,15}"
                  placeholder="10–15 digits"
                />
              </label>

              <label>
                Ticket category

                <select
                  value={form.ticketCategoryId}
                  onChange={e =>
                    setForm(old => ({
                      ...old,
                      ticketCategoryId: e.target.value
                    }))
                  }
                  required
                >
                  <option value="">Choose a ticket</option>

                  {categories.map(category => (
                    <option
                      key={category.id}
                      value={category.id}
                      disabled={category.remainingQuantity <= 0}
                    >
                      {category.name} — {category.remainingQuantity} left
                    </option>
                  ))}
                </select>
              </label>

              {fields.map(field => (
                <label key={field.id}>
                  {field.label}
                  {field.required ? " *" : " (Optional)"}

                  {["DROPDOWN", "RADIO"].includes(field.fieldType) ? (
                    <select
                      value={getCustomValue(field.id)}
                      required={field.required}
                      onChange={e =>
                        setCustom(field.id, e.target.value)
                      }
                    >
                      <option value="">Choose...</option>

                      {(field.options || []).map(option => (
                        <option key={option} value={option}>
                          {option}
                        </option>
                      ))}
                    </select>
                  ) : field.fieldType === "LONG_TEXT" ? (
                    <textarea
                      value={getCustomValue(field.id)}
                      required={field.required}
                      placeholder={
                        field.placeholder || "Enter additional information (optional)"
                      }
                      onChange={e =>
                        setCustom(field.id, e.target.value)
                      }
                    />
                  ) : field.fieldType === "CHECKBOX" ? (
                    <div className="option-stack">
                      {(field.options || []).map(option => {
                        const selected = getCustomValue(field.id)
                          .split(",")
                          .filter(Boolean);

                        return (
                          <label
                            className="checkbox-label"
                            key={option}
                          >
                            <input
                              type="checkbox"
                              checked={selected.includes(option)}
                              onChange={e => {
                                const updated = e.target.checked
                                  ? [...selected, option]
                                  : selected.filter(
                                      value => value !== option
                                    );

                                setCustom(
                                  field.id,
                                  updated.join(",")
                                );
                              }}
                            />

                            {option}
                          </label>
                        );
                      })}
                    </div>
                  ) : (
                    <input
                      type={
                        field.fieldType === "EMAIL"
                          ? "email"
                          : field.fieldType === "PHONE"
                          ? "tel"
                          : field.fieldType === "NUMBER"
                          ? "number"
                          : field.fieldType === "DATE"
                          ? "date"
                          : "text"
                      }
                      value={getCustomValue(field.id)}
                      required={field.required}
                      placeholder={field.placeholder}
                      onChange={e =>
                        setCustom(field.id, e.target.value)
                      }
                    />
                  )}
                </label>
              ))}

              {error && (
                <div className="alert alert-error">
                  {error}
                </div>
              )}

              <button
                type="submit"
                className="button button-primary button-wide"
                disabled={sending || categories.length === 0}
              >
                {sending ? (
                  "Submitting..."
                ) : (
                  <>
                    <Ticket size={17} />
                    Complete registration
                  </>
                )}
              </button>

              <small className="form-note">
                By registering, you agree to receive event-related
                communication.
              </small>
            </form>
          )}
        </aside>
      </main>

      <footer className="public-footer">
        Powered by EventFlow · Event registration made simple
      </footer>
    </div>
  );
}
