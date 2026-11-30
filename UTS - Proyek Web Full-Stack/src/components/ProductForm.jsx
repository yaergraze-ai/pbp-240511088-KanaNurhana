import { useEffect, useState } from "react";
const defaults = { nama: "", harga: "", kategori: "umum" };
export default function ProductForm({ onSubmit, current, onCancel, disabled }) {
  const [form, setForm] = useState(defaults);
  useEffect(() => {
    setForm(
      current
        ? {
            nama: current.nama,
            harga: String(current.harga),
            kategori: current.kategori || "umum",
          }
        : defaults,
    );
  }, [current]);
  const change = (e) =>
    setForm((old) => ({ ...old, [e.target.name]: e.target.value }));
  function submit(e) {
    e.preventDefault();
    const nama = form.nama.trim(),
      harga = Number(form.harga);
    if (!nama || form.harga === "" || !Number.isFinite(harga) || harga < 0)
      return;
    onSubmit({ nama, harga, kategori: form.kategori });
  }
  return (
    <form className="item-form" onSubmit={submit}>
      <label htmlFor="nama">Nama barang</label>
      <input
        id="nama"
        name="nama"
        value={form.nama}
        onChange={change}
        placeholder="Contoh: Laptop Lenovo"
        minLength="1"
        maxLength="100"
        required
      />
      <label htmlFor="harga">Harga (Rp)</label>
      <input
        id="harga"
        name="harga"
        value={form.harga}
        onChange={change}
        type="number"
        min="0"
        step="1"
        placeholder="150000"
        required
      />
      <label htmlFor="kategori">Kategori</label>
      <select
        id="kategori"
        name="kategori"
        value={form.kategori}
        onChange={change}
      >
        {["umum", "elektronik", "buku", "alat tulis", "lainnya"].map((k) => (
          <option value={k} key={k}>
            {k}
          </option>
        ))}
      </select>
      <div className="form-actions">
        <button className="primary" type="submit" disabled={disabled}>
          {disabled
            ? "Menyimpan..."
            : current
              ? "Simpan perubahan"
              : "+ Tambah barang"}
        </button>
        {current && (
          <button className="outline" type="button" onClick={onCancel}>
            Batal
          </button>
        )}
      </div>
    </form>
  );
}
