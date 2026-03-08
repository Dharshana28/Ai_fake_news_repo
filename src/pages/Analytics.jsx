import { useEffect, useState } from "react";
import { PieChart, Pie, Cell, Tooltip, Legend, ResponsiveContainer } from "recharts";
import MetricCard from "../components/MetricCard";

export default function Analytics() {

  const [data, setData] = useState(null);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetch("/api/analytics")
      .then(res => res.json())
      .then(setData)
      .catch(err => {
        console.error("Analytics fetch error:", err);
        setError("Failed to load analytics");
      });
  }, []);

  if (error) return <p>{error}</p>;
  if (!data) return <p>Loading analytics...</p>;

  const chartData = [
    { name: "Fake", value: data.fakeCount },
    { name: "Real", value: data.realCount }
  ];

  return (
    <div>

      <h1 style={{ marginBottom: "30px" }}>Platform Analytics</h1>

      {/* Metric Cards */}
      <div
        style={{
          display: "flex",
          gap: "20px",
          flexWrap: "wrap",
          marginBottom: "40px"
        }}
      >
        <MetricCard
          title="Total Analyses"
          value={data.total}
          color="#38bdf8"
        />

        <MetricCard
          title="Fake News"
          value={data.fakeCount}
          color="#ef4444"
        />

        <MetricCard
          title="Real News"
          value={data.realCount}
          color="#22c55e"
        />

        <MetricCard
          title="Avg Confidence"
          value={data.averageConfidence ? data.averageConfidence.toFixed(2) : "0"}
          color="#facc15"
        />
      </div>

      {/* Chart */}
      <div>
        <h2 style={{ marginBottom: "20px" }}>Fake vs Real Distribution</h2>

        <div style={{ width: "100%", height: 300 }}>
          <ResponsiveContainer>
            <PieChart>
              <Pie
                data={chartData}
                dataKey="value"
                outerRadius={100}
                label
              >
                <Cell fill="#ef4444" />
                <Cell fill="#22c55e" />
              </Pie>

              <Tooltip />
              <Legend />
            </PieChart>
          </ResponsiveContainer>
        </div>

      </div>

    </div>
  );
}