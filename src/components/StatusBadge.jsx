export default function StatusBadge({ status }) {

  if (!status) return null; // prevent crash

  const isReal = status.includes("REAL");

  return (
    <div
      style={{
        padding: "8px 14px",
        borderRadius: "8px",
        display: "inline-block",
        fontWeight: "600",
        background: isReal ? "#16a34a" : "#dc2626",
        color: "white"
      }}
    >
      {status}
    </div>
  );
}