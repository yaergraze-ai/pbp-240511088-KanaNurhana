const BASE = (import.meta.env.VITE_API_URL || "http://localhost:3000").replace(
  /\/$/,
  "",
);
async function call(path, options = {}) {
  let response;
  try {
    response = await fetch(`${BASE}${path}`, {
      ...options,
      headers: { "Content-Type": "application/json", ...options.headers },
    });
  } catch {
    throw new Error(
      "Server API tidak terhubung. Jalankan LKP 4B dan cek VITE_API_URL.",
    );
  }
  const payload = await response.json().catch(() => ({}));
  if (!response.ok) throw new Error(payload.pesan || `HTTP ${response.status}`);
  return payload;
}
export const api = {
  all: () => call("/api/items"),
  create: (data) =>
    call("/api/items", { method: "POST", body: JSON.stringify(data) }),
  update: (id, data) =>
    call(`/api/items/${id}`, { method: "PUT", body: JSON.stringify(data) }),
  remove: (id) => call(`/api/items/${id}`, { method: "DELETE" }),
};
