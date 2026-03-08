export default function MetricCard({ title, value, color }) {
  return (
    <div
      className="metric-card"
      style={{ borderLeft: `5px solid ${color}` }}
    >
      <h3>{title}</h3>
      <p>{value}</p>
    </div>
  );
}