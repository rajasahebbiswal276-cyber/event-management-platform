export default function StatusBadge({ value }) {
  const status = String(value || "unknown").toLowerCase();
  return <span className={`status status-${status}`}>{value || "Unknown"}</span>;
}
