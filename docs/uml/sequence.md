
# Sequence Diagram Pengajuan Peminjaman

Diagram ini menggambarkan proses pengajuan peminjaman aset. JadwalPeminjaman memeriksa bentrok jadwal sebelum data disimpan melalui PeminjamanRepository.

```mermaid
sequenceDiagram
    actor P as Peminjam
    participant J as JadwalPeminjaman
    participant R as PeminjamanRepository

    P->>J: ajukan(peminjaman)
    J->>J: bentrok(peminjaman)

    alt Jadwal tidak bentrok
        J->>R: simpan(peminjaman)
        R->>R: data.add(peminjaman)
        R-->>J: penyimpanan berhasil
        J-->>P: pengajuan berhasil
    else Jadwal bentrok
        J-->>P: PeminjamanBentrokException
    end
```
