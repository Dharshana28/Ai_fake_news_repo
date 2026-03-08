export async function analyzeNews(text, sourceUrl = "") {
  const response = await fetch("/api/analyze", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      text: text,
      source_url: sourceUrl,
    }),
  });

  if (!response.ok) {
    throw new Error("Failed to analyze news");
  }

  return await response.json();
}