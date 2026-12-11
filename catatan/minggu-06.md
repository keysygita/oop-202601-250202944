# Catatan Minggu-06: UML dan SOLID

## Yang saya kerjakan
Pada minggu ke-6, saya mengerjakan dokumentasi UML pada sistem Aset-Pinjam. Saya membuat Class Diagram untuk menggambarkan struktur class, atribut, method, serta hubungan antarclass yang terdapat dalam program. Saya juga membuat Sequence Diagram untuk menggambarkan proses pengajan peminjaman dengan dua kondisi, yaitu pengajuan berhasil dan pengajuan mengalami bentrok jadwal. Selain itu, saya membuat dokumentasi penerapan prinsip SOLID pada program.

## Keputusan desain
Saya menggunakan inheritance pada kelas Aset, Laptop, Ruang dan AlatLab. Sequence Diagram menggunakan fragmen `alt` untuk menggambarkan pengajuan berhasil dan bentrok. Prinsip SOLID yang saya pilih adalah SRP untuk memisahkan tanggung jawab kelas dan OCP agar jenis aset baru dapat ditambahkan melalui kelas turunan.

## Kendala
Kendala yang saya alami yaitu menentukan hubungan antarclass pada Class Diagram dan memahami alur pengajuan peminjaman pada Sequence Diagram.

## Penggunaan AI
- **Alat yang dipakai:** ChatGPT
- **Bagian yang dibantu AI:** Memahami hubungan antarclass, menentukan alur proses peminjaman, dan menyusun penjelasan prinsip SRP dan OCP.
- **Prompt utama:** Bagaimana cara membuat dokumentasi UML dan menjelaskan penerapan prinsip SOLID pada sistem Aset-Pinjam agar sesuai dengan struktur kode program yang sudah dibuat?
- **Yang saya ubah atau tolak dari saran AI, dan alasannya:** Saya menyesuaikan diagram dan penjelasan SOLID dengan kode program yang sudah dibuat agar tidak berbeda dengan implementasi sistem.
- **Satu hal yang saya pahami lebih baik sekarang:** Saya memahami cara menggambarkan struktur program menggunakan UML dan menerapkan prinsip SOLID dalam pemrograman.
