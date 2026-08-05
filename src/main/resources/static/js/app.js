// ---------- Shared helpers ----------
const API_BASE = "/api";

async function apiPost(path, body) {
  const res = await fetch(API_BASE + path, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    credentials: "include",
    body: JSON.stringify(body),
  });
  const data = await res.json();
  return { ok: res.ok, data };
}

async function apiGet(path) {
  const res = await fetch(API_BASE + path, { credentials: "include" });
  const data = await res.json();
  return { ok: res.ok, data };
}

async function apiDelete(path) {
  const res = await fetch(API_BASE + path, { method: "DELETE", credentials: "include" });
  const data = await res.json();
  return { ok: res.ok, data };
}

function showAlert(el, message, type) {
  el.textContent = message;
  el.className = "alert alert-" + type;
  el.style.display = "block";
}

async function requireAuth() {
  const { ok, data } = await apiGet("/auth/session");
  if (!ok) {
    window.location.href = "login.html";
    return null;
  }
  return data.data;
}

async function logout() {
  await apiPost("/auth/logout", {});
  window.location.href = "login.html";
}
