# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

---

## A-01: Batas Waktu Bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok jika waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya.
- Alasan: Kedua peminjaman tidak memiliki waktu yang tumpang tindih sehingga aset dapat digunakan secara bergantian.
- Dampak ke kode: Mengatur aturan bentrok waktu pada metode `bentrok()` di kelas `JadwalPeminjaman`. 
- Tes yang membuktikan: `selesaiSamaDenganMulai()` pada `BatasBentrokTest.java`.

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.
