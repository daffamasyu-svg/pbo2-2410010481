package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.siperpus.view.JendelaBuku;
import javax.swing.SwingUtilities;

/**
 * Titik awal aplikasi. Implementasi DAO menggunakan MySQL,
 * sedangkan view dan controller tetap dipisahkan.
 */
public class AplikasiBuku {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            BukuDao dao = new BukuDaoJdbc();
            JendelaBuku jendela = new JendelaBuku("SiPerpus: Data Buku (MySQL)");
            new BukuController(dao, jendela.getBukuPanel());
            jendela.setVisible(true);
        });
    }
}
