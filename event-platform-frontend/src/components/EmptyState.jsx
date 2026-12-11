export default function EmptyState({ title = "Nothing here yet", description = "When data is available, it will appear here." }) {
  return <div className="empty-state"><div className="empty-icon">✦</div><h3>{title}</h3><p>{description}</p></div>;
}
