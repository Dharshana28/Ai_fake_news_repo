import { useState } from "react";

export default function Compare() {

  const [textA, setTextA] = useState("");
  const [textB, setTextB] = useState("");
  const [result, setResult] = useState(null);

  const handleCompare = async () => {

    const response = await fetch("/api/compare", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ textA, textB })
    });

    const data = await response.json();
    setResult(data);
  };

  return (
    <div className="compare-container">
      <h2>Compare Two News Articles</h2>

      <div className="input-section">
        <textarea
          placeholder="News A..."
          value={textA}
          onChange={(e) => setTextA(e.target.value)}
        />

        <textarea
          placeholder="News B..."
          value={textB}
          onChange={(e) => setTextB(e.target.value)}
        />
      </div>

      <button onClick={handleCompare}>Compare</button>

      {result && (
        <div className="results-section">
          <div className="card">
            <h3>News A</h3>
            <p>Status: {result.newsA.status}</p>
            <p>Risk Index: {result.newsA.risk_index.toFixed(2)}</p>
          </div>

          <div className="card">
            <h3>News B</h3>
            <p>Status: {result.newsB.status}</p>
            <p>Risk Index: {result.newsB.risk_index.toFixed(2)}</p>
          </div>

          <div className="difference">
            Risk Difference: {result.riskDifference.toFixed(2)}
          </div>

          {result.riskDifference > 20 && (
  <p style={{ color: "#ef4444", fontWeight: "bold", marginTop: "10px" }}>
    Significant Risk Difference Detected
  </p>
)}
        </div>
      )}
    </div>
  );
}