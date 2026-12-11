# Penerapan Prinsip SOLID

## 1. Single Responsibility Principle (SRP)

Kelas Aset bertanggung jawab menyimpan data dan informasi dasar aset. Sementara itu, kelas Peminjaman bertanggung jawab menyimpan informasi pengajuan peminjaman. Pembagian ini membuat setiap kelas memiliki tugas yang berbeda.

## 2. Open/Closed Principle (OCP)

Kelas Aset menggunakan konsep pewarisan dengan kelas Laptop, Ruang, dan AlatLab. Jenis aset baru dapat ditambahkan melalui kelas turunan tanpa harus mengubah seluruh kode pada kelas Aset.
