// Nama : Daffa masyu abas
// NPM  : 2410010481
package id.ac.uniska.pbo2.uts;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class NilaiTableModel extends AbstractTableModel {

    private final String[] kolom = {"NPM", "Nama", "Tugas", "UTS", "UAS", "Akhir", "Huruf"};
    private final List<NilaiMahasiswa> daftar = new ArrayList<>();

    public void tambah(NilaiMahasiswa m) {
        daftar.add(m);
        fireTableRowsInserted(daftar.size() - 1, daftar.size() - 1);
    }

    public boolean npmSudahAda(String npm) {
        for (NilaiMahasiswa m : daftar) {
            if (m.getNpm().equals(npm)) {
                return true;
            }
        }
        return false;
    }

    public int getJumlah() {
        return daftar.size();
    }

    public double getRataRata() {
        if (daftar.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (NilaiMahasiswa m : daftar) {
            total += m.getNilaiAkhir();
        }
        return total / daftar.size();
    }

    @Override
    public int getRowCount() {
        return daftar.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Object getValueAt(int row, int col) {
        NilaiMahasiswa m = daftar.get(row);
        switch (col) {
            case 0: return m.getNpm();
            case 1: return m.getNama();
            case 2: return m.getTugas();
            case 3: return m.getUts();
            case 4: return m.getUas();
            case 5: return String.format("%.2f", m.getNilaiAkhir());
            case 6: return m.getHuruf();
            default: return "";
        }
    }
}