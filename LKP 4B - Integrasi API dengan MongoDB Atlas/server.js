require("dotenv").config();

const express = require("express");
const mongoose = require("mongoose");
const cors = require("cors");
const itemsRouter = require("./routes/items");

const app = express();
const PORT = Number(process.env.PORT) || 3000;

const origins = (process.env.CORS_ORIGINS || "http://localhost:5173,http://127.0.0.1:5173").split(",").map(origin => origin.trim());
app.use(cors({ origin: origins }));
app.use(express.json({ limit: "32kb" }));
app.get("/health", (req, res) => {
  const connected = mongoose.connection.readyState === 1;
  res.status(connected ? 200 : 503).json({ sukses: connected });
});
app.use("/api/items", itemsRouter);

if (!process.env.MONGODB_URI) {
  console.error("MONGODB_URI belum diatur dalam file .env");
  process.exit(1);
}

mongoose.connect(process.env.MONGODB_URI, { serverSelectionTimeoutMS: 10000 })
  .then(() => {
    console.log("MongoDB terhubung");
    app.listen(PORT, () => console.log(`Server berjalan di http://localhost:${PORT}`));
  })
  .catch((error) => {
    const jenis = error.code === 18 || error.code === 8000 ? "autentikasi" : error.name;
    console.error("Gagal terhubung ke MongoDB:", jenis);
    process.exit(1);
  });
