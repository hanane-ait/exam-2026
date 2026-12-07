// Toutes les requetes passent par l'API Gateway
const BASE = import.meta.env.VITE_API_URL || "http://localhost:8080";

async function request(path, options = {}) {
  const res = await fetch(`${BASE}${path}`, {
    headers: { "Content-Type": "application/json" },
    ...options,
  });

  let data = null;
  const text = await res.text();
  if (text) {
    try {
      data = JSON.parse(text);
    } catch {
      data = text;
    }
  }

  if (!res.ok) {
    const message =
      (data && (data.error || data.message)) ||
      (typeof data === "string" && data) ||
      `Erreur ${res.status}`;
    throw new Error(message);
  }
  return data;
}

export const beneficiariesApi = {
  list: () => request("/api/beneficiaries"),
  create: (body) =>
    request("/api/beneficiaries", { method: "POST", body: JSON.stringify(body) }),
};

export const transfersApi = {
  list: () => request("/api/transfers"),
  create: (body) =>
    request("/api/transfers", { method: "POST", body: JSON.stringify(body) }),
  updateStatus: (id, newStatus) =>
    request(`/api/transfers/${id}/status`, {
      method: "PUT",
      body: JSON.stringify({ newStatus }),
    }),
};

export const chatApi = {
  send: (message, conversationId) =>
    request("/api/chat", {
      method: "POST",
      body: JSON.stringify({ message, conversationId }),
    }),
};
