import { useState } from "react";
import RiskMeter from "../components/RiskMeter";
import StatusBadge from "../components/StatusBadge";

export default function Analyze() {

  const [text, setText] = useState("");
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);

  const analyze = async () => {

    if (!text.trim()) return;

    try {

      setLoading(true);
      setResult(null);

      const response = await fetch("http://127.0.0.1:8000/analyze", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({ text })
      });

      const data = await response.json();
      setResult(data);

    } catch (error) {
      console.error("Error analyzing:", error);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>

      <h1>AI News Risk Analysis</h1>

      <p style={{ color:"#94a3b8", marginBottom:"20px" }}>
        AI-powered credibility scoring engine with explainable risk analysis.
      </p>

      <textarea
        placeholder="Paste news article..."
        value={text}
        onChange={(e)=>setText(e.target.value)}
      />

      <button onClick={analyze} disabled={loading}>
        {loading ? "Analyzing..." : "Analyze"}
      </button>

      {loading && <p>Analyzing with AI...</p>}

      {result && (
        <div className="result-section">

          <StatusBadge status={result.prediction} />

          <RiskMeter value={result.confidence} />

          <p>
            <strong>Prediction:</strong> {result.prediction}
          </p>

          <p>
            <strong>Confidence:</strong> {result.confidence}%
          </p>

          {result.suspicious_words?.length > 0 && (
            <p>
              <strong>Suspicious Words:</strong>{" "}
              {result.suspicious_words.join(", ")}
            </p>
          )}

        </div>
      )}

    </div>
  );
}