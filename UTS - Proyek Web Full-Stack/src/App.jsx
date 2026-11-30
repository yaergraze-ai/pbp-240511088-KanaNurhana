import { useCallback, useEffect, useState } from "react";
import { api } from "./api.js";
import ProductForm from "./components/ProductForm.jsx";
import ProductList from "./components/ProductList.jsx";
import Summary from "./components/Summary.jsx";
import "./style.css";
export default function App() {
  const [items, setItems] = useState([]),
    [loading, setLoading] = useState(true),
    [saving, setSaving] = useState(false),
    [message, setMessage] = useState(null),
    [editing, setEditing] = useState(null),
    [search, setSearch] = useState("");
  const reload = useCallback(async () => {
    setLoading(true);
    try {
      const r = await api.all();
      setItems(r.data || []);
      setMessage(null);
    } catch (e) {
      setMessage({ type: "error", text: e.message });
    } finally {
      setLoading(false);
    }
  }, []);
  useEffect(() => {
    reload();
  }, [reload]);
  async function save(item) {
    setSaving(true);
    try {
      if (editing) {
        await api.update(editing._id, item);
      } else {
        await api.create(item);
      }
      setEditing(null);
      setMessage({
        type: "success",
        text: editing ? "Barang diperbarui." : "Barang berhasil ditambahkan.",
      });
      await reload();
      setMessage({
        type: "success",
        text: editing ? "Barang diperbarui." : "Barang berhasil ditambahkan.",
      });
    } catch (e) {
      setMessage({ type: "error", text: e.message });
    } finally {
      setSaving(false);
    }
  }
  async function remove(id) {
    if (!confirm("Yakin ingin menghapus item ini?")) return;
    try {
      await api.remove(id);
      await reload();
      setMessage({ type: "success", text: "Barang berhasil dihapus." });
      if (editing?._id === id) setEditing(null);
    } catch (e) {
      setMessage({ type: "error", text: e.message });
    }
  }
  const filtered = items.filter((i) =>
    `${i.nama} ${i.kategori}`.toLowerCase().includes(search.toLowerCase()),
  );
  return (
    <div className="app">
      <aside className="sidebar">
        <div className="brand">
          <span className="brandmark">KN</span>
          <span>
            Inventaris
            <br />
            <small>Campus Workspace</small>
          </span>
        </div>
        <nav>
          <a className="active" href="#dashboard">
            ◈ &nbsp; Dashboard
          </a>
          <a href="#inventory">▤ &nbsp; Inventaris</a>
          <a href="#about">◎ &nbsp; Tentang proyek</a>
        </nav>
        <div className="profile">
          <span className="avatar">KN</span>
          <span>
            <strong>Kana Nurhana</strong>
            <small>240511088 · TI24D</small>
          </span>
        </div>
      </aside>
      <main className="content" id="dashboard">
        <header className="heading">
          <div>
            <p className="eyebrow">UTS / PEMROGRAMAN BERBASIS PLATFORM</p>
            <h1>
              Manajemen inventaris<span>.</span>
            </h1>
            <p>Kelola barang dengan API Express dan penyimpanan MongoDB.</p>
          </div>
          <button
            className="refresh"
            type="button"
            onClick={reload}
            disabled={loading}
          >
            ↻ Segarkan data
          </button>
        </header>
        <Summary items={items} />
        {message && (
          <div role="status" className={`alert ${message.type}`}>
            {message.text}
            <button
              aria-label="Tutup pesan"
              onClick={() => setMessage(null)}
              type="button"
            >
              ×
            </button>
          </div>
        )}
        <div className="workspace">
          <section className="section-form">
            <div className="section-head">
              <span>01 / FORMULIR BARANG</span>
              <h2>{editing ? "Edit inventaris" : "Tambah inventaris"}</h2>
              <p>Lengkapi informasi barang di bawah ini.</p>
            </div>
            <ProductForm
              onSubmit={save}
              disabled={saving}
              current={editing}
              onCancel={() => setEditing(null)}
            />
          </section>
          <section className="section-list" id="inventory">
            <div className="section-head">
              <span>02 / DATA BARANG</span>
              <h2>Daftar inventaris</h2>
              <p>Daftar terhubung langsung ke REST API.</p>
            </div>
            <label className="sr-only" htmlFor="pencarian">
              Cari barang
            </label>
            <input
              className="search"
              id="pencarian"
              value={search}
              onChange={(e) => setSearch(e.target.value)}
              placeholder="Cari nama atau kategori..."
            />
            <ProductList
              items={filtered}
              loading={loading}
              onEdit={setEditing}
              onDelete={remove}
            />
          </section>
        </div>
        <footer id="about">
          UTS · React + Express + MongoDB · Kana Nurhana · 2026
        </footer>
      </main>
    </div>
  );
}
