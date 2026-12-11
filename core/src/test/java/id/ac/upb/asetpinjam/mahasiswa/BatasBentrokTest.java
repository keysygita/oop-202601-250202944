package id.ac.upb.asetpinjam.mahasiswa;

import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Ruang;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulai() {
        Ruang ruang = new Ruang("R-01", "Ruang Kelas", 30);

        Peminjam peminjam = new Peminjam("P-01", "Anggia");

        Peminjaman pertama = new Peminjaman(
                "PM-01",
                peminjam,
                ruang,
                LocalDateTime.of(2026, 12, 11, 9, 0),
                LocalDateTime.of(2026, 12, 11, 11, 0)
        );

        Peminjaman kedua = new Peminjaman(
                "PM-02",
                peminjam,
                ruang,
                LocalDateTime.of(2026, 12, 11, 11, 0),
                LocalDateTime.of(2026, 12, 11, 13, 0)
        );

        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(pertama);

        assertFalse(jadwal.bentrok(kedua));
    }
}
