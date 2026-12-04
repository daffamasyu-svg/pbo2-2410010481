package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.p11.KoneksiDatabase;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Implementasi DAO buku yang menyimpan data di MySQL melalui JDBC. */
public class BukuDaoJdbc implements BukuDao {
    @Override
    public List<Buku> semua() {
        String sql = "SELECT id, kode, judul, penulis, tahun, stok FROM buku ORDER BY kode";
        List<Buku> hasil = new ArrayList<>();
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) hasil.add(bacaBuku(rs));
            return hasil;
        } catch (SQLException e) {
            throw new AksesDataException("Gagal mengambil daftar buku.", e);
        }
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String sql = "SELECT id, kode, judul, penulis, tahun, stok FROM buku "
                + "WHERE kode LIKE ? OR judul LIKE ? OR penulis LIKE ? ORDER BY kode";
        List<Buku> hasil = new ArrayList<>();
        String pola = "%" + kataKunci + "%";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) hasil.add(bacaBuku(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new AksesDataException("Gagal mencari buku.", e);
        }
    }

    @Override
    public Buku cariId(int id) {
        String sql = "SELECT id, kode, judul, penulis, tahun, stok FROM buku WHERE id = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? bacaBuku(rs) : null;
            }
        } catch (SQLException e) {
            throw new AksesDataException("Gagal mencari buku berdasarkan ID.", e);
        }
    }

    @Override
    public Buku cariKode(String kode) {
        String sql = "SELECT id, kode, judul, penulis, tahun, stok FROM buku WHERE kode = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? bacaBuku(rs) : null;
            }
        } catch (SQLException e) {
            throw new AksesDataException("Gagal mencari buku berdasarkan kode.", e);
        }
    }

    @Override
    public Buku tambah(Buku buku) {
        String sql = "INSERT INTO buku (kode, judul, penulis, tahun, stok) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, buku);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return buku.denganId(keys.getInt(1));
                throw new SQLException("MySQL tidak mengembalikan generated key.");
            }
        } catch (SQLException e) {
            throw new AksesDataException("Gagal menambahkan buku. Periksa kemungkinan kode duplikat.", e);
        }
    }

    @Override
    public void ubah(Buku buku) {
        String sql = "UPDATE buku SET kode = ?, judul = ?, penulis = ?, tahun = ?, stok = ? WHERE id = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, buku);
            ps.setInt(6, buku.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AksesDataException("Gagal mengubah buku.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM buku WHERE id = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AksesDataException("Buku tidak dapat dihapus. Buku mungkin masih tercatat pada transaksi peminjaman.", e);
        }
    }

    private static Buku bacaBuku(ResultSet rs) throws SQLException {
        return new Buku(rs.getInt("id"), rs.getString("kode"), rs.getString("judul"),
                rs.getString("penulis"), rs.getInt("tahun"), rs.getInt("stok"));
    }

    private static void isiParameter(PreparedStatement ps, Buku buku) throws SQLException {
        ps.setString(1, buku.kode());
        ps.setString(2, buku.judul());
        ps.setString(3, buku.penulis());
        ps.setInt(4, buku.tahun());
        ps.setInt(5, buku.stok());
    }

    /** Exception runtime agar kontrak interface DAO P10 tetap sederhana. */
    public static class AksesDataException extends RuntimeException {
        public AksesDataException(String pesan, Throwable sebab) { super(pesan, sebab); }
    }
}
