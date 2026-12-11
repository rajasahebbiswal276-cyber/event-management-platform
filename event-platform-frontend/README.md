# EventFlow — Event Management & Registration Frontend

React + Vite frontend for the Event Management & Registration Platform assignment.

## Included screens and features

- Organization registration and login with JWT persistence
- Protected organization workspace and responsive navigation
- Dashboard connected to `GET /api/dashboard`
- Event listing, search, create, edit, publish/unpublish, delete
- Event detail workspace
- Ticket category management (free tickets, capacity and registration windows)
- Dynamic registration form builder
- Landing page design editor and section management
- Event statistics
- Participant search/filter and CSV export
- Public event page, ticket selection and attendee registration
- Loading, empty, error and success states
- Responsive layouts for desktop, tablet and mobile

## Requirements

- Node.js 20 or later (Node 22 LTS recommended)
- npm
- Running Spring Boot backend on `http://localhost:8080`
- Backend CORS allows `http://localhost:5173` if using a direct API URL. This project uses the Vite `/api` proxy by default.

## Run locally

1. Extract the ZIP.
2. Open a terminal in the extracted `event-platform-frontend` folder.
3. Install packages:

   ```bash
   npm install
   ```

4. Start the backend in STS on port 8080.
5. Start the frontend:

   ```bash
   npm run dev
   ```

6. Open `http://localhost:5173`.

The Vite proxy forwards `/api/*` requests to `http://localhost:8080`, so browser requests are same-origin and normally avoid development CORS preflight issues.

## Build for production

```bash
npm run build
npm run preview
```

The production output is generated in `dist/`. Configure your production web server to serve the SPA fallback (`index.html`) and set `VITE_API_BASE_URL` to your deployed backend API base, for example `https://api.example.com/api`.

## Backend API contract used

The frontend expects the following backend routes (matching the project API discussed during implementation):

| Feature | Method | Endpoint |
|---|---|---|
| Register organization | POST | `/api/auth/register` |
| Login | POST | `/api/auth/login` |
| Dashboard | GET | `/api/dashboard` |
| List events | GET | `/api/events` |
| Create event | POST | `/api/events` |
| Get event | GET | `/api/events/{eventId}` |
| Update event | PUT | `/api/events/{eventId}` |
| Delete event | DELETE | `/api/events/{eventId}` |
| Publish/unpublish | PATCH | `/api/events/{eventId}/status` |
| Ticket categories | GET/POST | `/api/events/{eventId}/ticket-categories` |
| Ticket category update/delete | PUT/DELETE | `/api/events/{eventId}/ticket-categories/{ticketCategoryId}` |
| Form fields | GET/POST | `/api/events/{eventId}/registration-form/fields` |
| Form field update/delete | PUT/DELETE | `/api/events/{eventId}/registration-form/fields/{fieldId}` |
| Landing page | GET/PUT | `/api/events/{eventId}/landing-page` |
| Landing page sections | POST | `/api/events/{eventId}/landing-page/sections` |
| Landing page section update/delete | PUT/DELETE | `/api/events/{eventId}/landing-page/sections/{sectionId}` |
| Statistics | GET | `/api/events/{eventId}/statistics` |
| Participants | GET | `/api/events/{eventId}/participants` |
| Export participants | GET | `/api/events/{eventId}/participants/export` |
| Public event | GET | `/api/public/events/{slug}` |
| Public landing page | GET | `/api/public/events/{slug}/landing-page` |
| Public registration form | GET | `/api/public/events/{eventId}/registration-form` |
| Public registration | POST | `/api/public/events/{eventId}/registrations` |

## Important backend notes

- The ticket category backend currently supports free ticket categories; this UI does not collect ticket prices.
- Public event registration requires a published event and an active ticket registration window.
- Public registration-form field endpoint is assumed to return the event's public form field array.
- The public landing page endpoint is called by slug. If your backend currently exposes it by another route, update the URL in `src/pages/public/PublicEvent.jsx`.
- The participant search endpoint is expected to accept query parameters `search`, `status`, and `ticketCategoryId`. The API response can be a list or an object containing `participants`/`content`.
- The app's default API base is `/api`, proxied by Vite to the local backend. If you prefer direct requests, set `VITE_API_BASE_URL=http://localhost:8080/api` and retain the matching CORS configuration in Spring Security.

## Folder structure

```text
src/
  components/
  context/
  layouts/
  pages/
    auth/
    dashboard/
    events/
    participants/
    public/
  services/
  utils/
  App.jsx
  main.jsx
  styles.css
```

## Notes

This is a complete frontend project scaffold wired to the backend endpoints above. Since the backend is a separate application, test each workflow against your running backend and adjust any endpoint/DTO differences if your local backend implementation has changed.
