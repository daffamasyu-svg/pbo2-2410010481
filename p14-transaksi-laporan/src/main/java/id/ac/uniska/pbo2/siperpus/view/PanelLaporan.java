package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.*;
import java.awt.*;
import java.awt.print.PrinterException;
import java.io.File;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.TableModel;

/** Halaman daftar peminjaman dengan filter dan rekap buku. */
public class PanelLaporan extends JPanel {
    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    public PanelLaporan() {
        initComponents();
        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        filterPanel=new JPanel(); dariLabel=new JLabel(); dariField=new JTextField(); sampaiLabel=new JLabel();
        sampaiField=new JTextField(); statusCombo=new JComboBox<>(StatusPeminjaman.values()); tampilkanButton=new JButton();
        jenisLaporanTab=new JTabbedPane(); daftarScroll=new JScrollPane(); peminjamanTable=new JTable();
        rekapScroll=new JScrollPane(); rekapTable=new JTable(); bawahPanel=new JPanel(); ringkasanLabel=new JLabel();
        tombolPanel=new JPanel(); eksporButton=new JButton(); cetakButton=new JButton();
        setBorder(new EmptyBorder(12,12,12,12)); setLayout(new BorderLayout(0,8));
        filterPanel.setLayout(new FlowLayout(FlowLayout.LEFT,8,5)); dariLabel.setText("Dari"); filterPanel.add(dariLabel);
        dariField.setColumns(9); filterPanel.add(dariField); sampaiLabel.setText("Sampai"); filterPanel.add(sampaiLabel);
        sampaiField.setColumns(9); filterPanel.add(sampaiField); filterPanel.add(statusCombo);
        tampilkanButton.setText("Tampilkan"); filterPanel.add(tampilkanButton); add(filterPanel,BorderLayout.NORTH);
        peminjamanTable.setModel(peminjamanModel); daftarScroll.setViewportView(peminjamanTable); jenisLaporanTab.addTab("Daftar Peminjaman",daftarScroll);
        rekapTable.setModel(rekapModel); rekapScroll.setViewportView(rekapTable); jenisLaporanTab.addTab("Rekap per Buku",rekapScroll);
        add(jenisLaporanTab,BorderLayout.CENTER); bawahPanel.setLayout(new BorderLayout()); ringkasanLabel.setText(" ");
        bawahPanel.add(ringkasanLabel,BorderLayout.WEST); tombolPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        eksporButton.setText("Ekspor CSV"); tombolPanel.add(eksporButton); cetakButton.setText("Cetak"); tombolPanel.add(cetakButton);
        bawahPanel.add(tombolPanel,BorderLayout.EAST); add(bawahPanel,BorderLayout.SOUTH);
    }
    // </editor-fold>//GEN-END:initComponents

    public void setRentang(String a,String b){dariField.setText(a);sampaiField.setText(b);}
    public String getDari(){return dariField.getText();} public String getSampai(){return sampaiField.getText();}
    public StatusPeminjaman getStatus(){return (StatusPeminjaman)statusCombo.getSelectedItem();}
    public JButton getTampilkanButton(){return tampilkanButton;} public JButton getEksporButton(){return eksporButton;} public JButton getCetakButton(){return cetakButton;}
    public String getJudulLaporanAktif(){return jenisLaporanTab.getSelectedIndex()==0?"Daftar Peminjaman":"Rekap per Buku";}
    public TableModel getModelAktif(){return jenisLaporanTab.getSelectedIndex()==0?peminjamanModel:rekapModel;}
    public void tampilkanLaporan(List<BarisLaporan>p,List<RekapBuku>r,LocalDate t){peminjamanModel.setData(p,t);rekapModel.setData(r);}
    public void tampilkanRingkasan(String s){ringkasanLabel.setText(s);}
    public File pilihFileCsv(String nama){JFileChooser c=new JFileChooser();c.setSelectedFile(new File(nama));return c.showSaveDialog(this)==JFileChooser.APPROVE_OPTION?c.getSelectedFile():null;}
    public boolean cetakTabelAktif(String judul)throws PrinterException{return (jenisLaporanTab.getSelectedIndex()==0?peminjamanTable:rekapTable).print(JTable.PrintMode.FIT_WIDTH,new java.text.MessageFormat(judul),new java.text.MessageFormat("Halaman {0}"));}
    public void tampilkanInfo(String s){JOptionPane.showMessageDialog(this,s);}
    public void tampilkanPeringatan(String s){JOptionPane.showMessageDialog(this,s,"Perhatian",JOptionPane.WARNING_MESSAGE);}
    public void tampilkanKesalahan(String s){JOptionPane.showMessageDialog(this,s,"Kesalahan",JOptionPane.ERROR_MESSAGE);}

    // Variables declaration - do not modify
    private JTextField dariField,sampaiField; private JComboBox<StatusPeminjaman> statusCombo;
    private JButton tampilkanButton,eksporButton,cetakButton; private JLabel dariLabel,sampaiLabel,ringkasanLabel;
    private JPanel filterPanel,bawahPanel,tombolPanel; private JTabbedPane jenisLaporanTab;
    private JScrollPane daftarScroll,rekapScroll; private JTable peminjamanTable,rekapTable;
    // End of variables declaration
}
