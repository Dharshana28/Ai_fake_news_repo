export default function RiskMeter({ value }) {

  let color = "green";
  if (value > 70) color = "red";
  else if (value > 40) color = "orange";

  return (
    <div style={{ marginTop: "20px" }}>
      <h3>Fake Risk Index</h3>
      <div className="progress-bar">
        <div
          className="progress-fill"
          style={{
            width: `${value}%`,
            backgroundColor: color
          }}
        ></div>
      </div>
      <p>{value.toFixed(2)} / 100</p>
    </div>
  );
}