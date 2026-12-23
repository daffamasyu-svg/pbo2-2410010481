package id.ac.uniska.pbo2.siperpus.dao;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
public interface PeminjamanDao { Peminjaman tambah(Peminjaman peminjaman); Peminjaman cariId(int id); void ubah(Peminjaman peminjaman); int jumlahAktif(int anggotaId); }
