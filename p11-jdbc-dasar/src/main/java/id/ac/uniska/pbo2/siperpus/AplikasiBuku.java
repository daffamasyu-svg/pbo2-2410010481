package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.siperpus.view.JendelaBuku;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** Titik masuk aplikasi SiPerpus dengan penyimpanan MySQL melalui JDBC. */
public class AplikasiBuku {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            try {
                BukuDao dao = new BukuDaoJdbc();
                JendelaBuku jendela = new JendelaBuku("SiPerpus: Data Buku");
                new BukuController(dao, jendela.getBukuPanel());
                jendela.setVisible(true);
            } catch (RuntimeException e) {
                JOptionPane.showMessageDialog(null,
                        "Aplikasi tidak dapat terhubung ke database.\\n"
                        + "Pastikan MySQL aktif, database sudah diimpor, dan config.properties benar.\\n\\n"
                        + e.getMessage(),
                        "Koneksi Database Gagal", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
