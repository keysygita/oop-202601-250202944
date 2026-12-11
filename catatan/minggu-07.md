# Catatan Minggu-07: Koleksi

## Yang saya kerjakan
Saya mengerjakan fitur pengelolaan jadwal peminjaman pada kelas `JadwalPeminjaman`. Saya membuat fitur untuk mengecek bentrok jadwal, mengurutkan peminjaman berdasarkan waktu mulai, mengelompokkan peminjaman aset, dan menghapus data peminjaman.

## Keputusan desain
Saya memutuskan bahwa peminjaman yang selesai tepat saat peminjaman berikutnya dimulai tidak dianggap bentrok. Alasannya kedua peminjaman tidak memiliki waktu bersamaan. Keputusan ini di catat pada A-01 di `docs/asumsi.md`.

## Kendala
Saya sempat kesulitan memahami cara mengelompokkan data peminjaman berdasarkan kode aset menggunakan `Map` dan `List`, memperbaiki kode, serta menjalankan tes ulang menggunakan perintah `bash scripts/uji.sh`.

## Penggunaan AI
- **Alat yang dipakai:** ChatGPT
- **Bagian yang dibantu AI:** Pembuatan dan perbaikan metode `bentrok()`, `semuaUrutMulai()`, `perAset()`, dan `hapus()` pada kelas `JadwalPeminjaman`.
- **Prompt utama:** Bagaimana cara membuat metode untuk mengecek bentrok jadwal, mengurutkan data peminjaman berdasarkan waktu mulai, mengelompokkan peminjaman berdasarkan kode aset, dan menghapus data peminjaman berdasarkan ID pada kelas `JadwalPeminjaman` menggunakan Java?
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menyesuaikan kode dengan struktur kelas dan aturan pada proyek agar sesuai dengan kebutuhan tugas.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya memahami cara menggunakan `Map` dan `List` untuk mengelompokkan serta mengelola data peminjaman berdasarkan kode aset di Java.
