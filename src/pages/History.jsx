
import { useEffect, useState } from "react";

export default function History() {

  const [history, setHistory] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetch("/api/history")
      .then((res) => {
        if (!res.ok) {
          throw new Error("Failed to fetch history");
        }
        return res.json();
      })
      .then((data) => {
        setHistory(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error("History fetch error:", err);
        setError("Unable to load history.");
        setLoading(false);
      });
  }, []);

  if (loading) return <p>Loading history...</p>;
  if (error) return <p>{error}</p>;

  return (
    <div className="history-container">

      <h1>Analysis History</h1>

      {history.length === 0 ? (
        <div className="empty-history">
          No analysis records found.
        </div>
      ) : (

        <div className="table-wrapper">

          <table className="history-table">

            <thead>
              <tr>
                <th>Status</th>
                <th>Risk Index</th>
                <th>Confidence</th>
                <th>Date</th>
              </tr>
            </thead>

            <tbody>
              {history.map((item, index) => (

                <tr key={index}>

                  <td>
                    <span
                      className={
                        item.status === "FAKE"
                          ? "status-badge fake"
                          : "status-badge real"
                      }
                    >
                      {item.status}
                    </span>
                  </td>

                  <td>
                    {item.riskIndex ? item.riskIndex.toFixed(2) : "N/A"}
                  </td>

                  <td>
                    {item.confidence ? item.confidence.toFixed(2) : "N/A"}
                  </td>

                  <td>
                    {item.createdAt
                      ? new Date(item.createdAt).toLocaleString()
                      : "-"}
                  </td>

                </tr>

              ))}
            </tbody>

          </table>

        </div>
      )}

    </div>
  );
}