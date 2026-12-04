package id.ac.uniska.pbo2.p11;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Membaca kredensial dari config.properties, tidak menanamkan password di source code. */
public final class KoneksiDatabase {
    private static final Path FILE_KONFIGURASI = Path.of("config.properties");

    private KoneksiDatabase() { }

    /** Membuka koneksi baru. Pemanggil wajib menutupnya dengan try-with-resources. */
    public static Connection buka() throws SQLException {
        Properties konfigurasi = bacaKonfigurasi();
        String url = wajib(konfigurasi, "db.url");
        String user = wajib(konfigurasi, "db.user");
        String password = konfigurasi.getProperty("db.password", "");
        return DriverManager.getConnection(url, user, password);
    }

    private static Properties bacaKonfigurasi() {
        if (!Files.exists(FILE_KONFIGURASI)) {
            throw new IllegalStateException(
                    "File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.");
        }
        Properties konfigurasi = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE_KONFIGURASI)) {
            konfigurasi.load(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membaca config.properties.", e);
        }
        return konfigurasi;
    }

    private static String wajib(Properties p, String nama) {
        String nilai = p.getProperty(nama);
        if (nilai == null || nilai.isBlank()) {
            throw new IllegalStateException("Properti " + nama + " belum diisi di config.properties.");
        }
        return nilai.trim();
    }
}
