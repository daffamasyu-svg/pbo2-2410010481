package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Latihan mandiri P11: CRUD anggota.
 * Semua query memakai PreparedStatement dan semua resource JDBC ditutup otomatis.
 */
public class CrudAnggotaKonsol {
    public static void main(String[] args) {
        String npmUji = "2410099999";
        try {
            // Membersihkan sisa data uji jika program sebelumnya terhenti sebelum selesai.
            hapusNpm(npmUji);

            int id = tambah(npmUji, "Anggota Uji P11", "Teknik Informatika", "uji.p11@contoh.com");
            System.out.println("Anggota uji berhasil ditambahkan dengan ID: " + id);

            System.out.println("\\nHasil pencarian nama:");
            cariNama("Anggota Uji");

            int berubah = ubahEmail(npmUji, "uji.p11.updated@contoh.com");
            System.out.println("\\nEmail diubah, baris terpengaruh: " + berubah);

            System.out.println("\\nDaftar anggota setelah perubahan:");
            tampilkanSemua();

            int dihapus = hapusNpm(npmUji);
            System.out.println("\\nAnggota uji dihapus, baris terpengaruh: " + dihapus);
        } catch (SQLException | IllegalStateException e) {
            System.err.println("Operasi CRUD anggota gagal: " + e.getMessage());
            System.exit(1);
        }
    }

    /** CREATE: menyimpan anggota dan mengembalikan ID dari MySQL. */
    public static int tambah(String npm, String nama, String prodi, String email) throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            if (email == null || email.isBlank()) ps.setNull(4, java.sql.Types.VARCHAR);
            else ps.setString(4, email);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
                throw new SQLException("ID anggota baru tidak dikembalikan oleh MySQL.");
            }
        }
    }

    /** READ: menampilkan NPM, nama, dan prodi berdasarkan urutan NPM. */
    public static void tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.printf("%-12s | %-25s | %s%n", "NPM", "NAMA", "PRODI");
            System.out.println("---------------------------------------------------------------");
            while (rs.next()) {
                System.out.printf("%-12s | %-25s | %s%n",
                        rs.getString("npm"), rs.getString("nama"), rs.getString("prodi"));
            }
        }
    }

    /** READ dengan parameter: mencari anggota yang namanya mengandung kata tertentu. */
    public static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi, email FROM anggota WHERE nama LIKE ? ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.printf("%s | %s | %s | %s%n",
                            rs.getString("npm"), rs.getString("nama"),
                            rs.getString("prodi"), rs.getString("email"));
                }
            }
        }
    }

    /** UPDATE: mengubah email berdasarkan NPM dan mengembalikan jumlah baris terpengaruh. */
    public static int ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (emailBaru == null || emailBaru.isBlank()) ps.setNull(1, java.sql.Types.VARCHAR);
            else ps.setString(1, emailBaru);
            ps.setString(2, npm);
            return ps.executeUpdate();
        }
    }

    /** DELETE: menghapus anggota berdasarkan NPM dan mengembalikan jumlah baris terpengaruh. */
    public static int hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            return ps.executeUpdate();
        }
    }
}
