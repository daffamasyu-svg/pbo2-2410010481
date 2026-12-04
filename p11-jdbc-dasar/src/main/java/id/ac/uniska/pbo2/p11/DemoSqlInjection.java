package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Demonstrasi edukatif perbedaan query rentan dan query aman dengan PreparedStatement. */
public class DemoSqlInjection {
    public static void main(String[] args) {
        String username = "admin' -- ";
        String password = "tebakan";
        try {
            System.out.println("Username pengujian: " + username);
            System.out.println("Login dengan penggabungan String: "
                    + (loginTidakAman(username, password) ? "BERHASIL" : "ditolak"));
            System.out.println("Login dengan PreparedStatement: "
                    + (loginAman(username, password) ? "BERHASIL" : "ditolak"));
        } catch (SQLException | IllegalStateException e) {
            System.err.println("Demo gagal: " + e.getMessage());
            System.exit(1);
        }
    }

    /** Hanya untuk demonstrasi di database latihan; jangan dipakai di aplikasi nyata. */
    static boolean loginTidakAman(String username, String password) throws SQLException {
        String sql = "SELECT COUNT(*) FROM pengguna WHERE username = '" + username
                + "' AND password_hash = SHA2('" + password + "', 256)";
        System.out.println("Query demonstrasi rentan: " + sql);
        try (Connection conn = KoneksiDatabase.buka();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getInt(1) > 0;
        }
    }

    /** Query aman: input menjadi parameter data, bukan bagian dari sintaks SQL. */
    static boolean loginAman(String username, String password) throws SQLException {
        String sql = "SELECT COUNT(*) FROM pengguna WHERE username = ? "
                + "AND password_hash = SHA2(?, 256)";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }
}
