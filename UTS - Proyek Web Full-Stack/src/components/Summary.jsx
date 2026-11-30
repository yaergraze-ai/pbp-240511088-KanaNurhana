export default function Summary({ items }) {
  const total = items.reduce((s, i) => s + Number(i.harga || 0), 0);
  const kategori = new Set(items.map((i) => i.kategori || "umum")).size;
  return (
    <section className="summary" aria-label="Ringkasan">
      <article>
        <span>Total inventaris</span>
        <strong>{items.length}</strong>
        <small>Jumlah barang</small>
      </article>
      <article>
        <span>Kategori aktif</span>
        <strong>{kategori}</strong>
        <small>Jenis barang</small>
      </article>
      <article>
        <span>Nilai inventaris</span>
        <strong className="value">Rp {total.toLocaleString("id-ID")}</strong>
        <small>Akumulasi harga</small>
      </article>
    </section>
  );
}
