const money = (n) =>
  new Intl.NumberFormat("id-ID", {
    style: "currency",
    currency: "IDR",
    maximumFractionDigits: 0,
  }).format(n);
export default function ProductList({ items, loading, onEdit, onDelete }) {
  if (loading) return <p className="message">Memuat barang dari backend...</p>;
  if (!items.length)
    return (
      <p className="message">
        Tidak ada barang yang cocok. Tambahkan barang melalui formulir.
      </p>
    );
  return (
    <div className="table-wrap">
      <table>
        <thead>
          <tr>
            <th>BARANG</th>
            <th>KATEGORI</th>
            <th>HARGA</th>
            <th>AKSI</th>
          </tr>
        </thead>
        <tbody>
          {items.map((i) => (
            <tr key={i._id}>
              <td>
                <b>{i.nama}</b>
                <small>#{i._id.slice(-6)}</small>
              </td>
              <td>
                <span className="category">{i.kategori || "umum"}</span>
              </td>
              <td>{money(i.harga)}</td>
              <td>
                <div className="actions">
                  <button
                    className="edit"
                    type="button"
                    onClick={() => onEdit(i)}
                  >
                    Edit
                  </button>
                  <button
                    className="delete"
                    type="button"
                    onClick={() => onDelete(i._id)}
                  >
                    Hapus
                  </button>
                </div>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
