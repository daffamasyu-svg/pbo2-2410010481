package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/** Halaman transaksi peminjaman dan pengembalian. */
public class PanelPeminjaman extends JPanel {
    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    public PanelPeminjaman() {
        initComponents();
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        if (peminjamanTable.getColumnModel().getColumnCount() > 4) {
            peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
            peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);
        }
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        atasPanel = new JPanel(); formPanel = new JPanel(); peminjamanBaruLabel = new JLabel();
        anggotaLabel = new JLabel(); anggotaCombo = new JComboBox<>(); tanggalPinjamLabel = new JLabel();
        tanggalPinjamField = new JTextField(); bukuLabel = new JLabel(); bukuCombo = new JComboBox<>();
        pinjamButton = new JButton(); tengahPanel = new JPanel(); belumKembaliLabel = new JLabel();
        tabelScroll = new JScrollPane(); peminjamanTable = new JTable(); bawahPanel = new JPanel();
        kembaliPanel = new JPanel(); tanggalKembaliLabel = new JLabel(); tanggalKembaliField = new JTextField();
        kembalikanButton = new JButton(); statusLabel = new JLabel();

        setBorder(new EmptyBorder(12,12,12,12)); setLayout(new BorderLayout(0,16));
        atasPanel.setLayout(new BorderLayout(0,6)); peminjamanBaruLabel.setText("Peminjaman baru");
        atasPanel.add(peminjamanBaruLabel, BorderLayout.NORTH);
        formPanel.setLayout(new GridBagLayout()); GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4,4,4,4); g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx=0; g.gridy=0; formPanel.add(anggotaLabel,g); anggotaLabel.setText("Anggota");
        g.gridx=1; g.weightx=1; formPanel.add(anggotaCombo,g);
        g.gridx=2; g.weightx=0; formPanel.add(tanggalPinjamLabel,g); tanggalPinjamLabel.setText("Tanggal pinjam");
        g.gridx=3; formPanel.add(tanggalPinjamField,g);
        g.gridx=0; g.gridy=1; formPanel.add(bukuLabel,g); bukuLabel.setText("Buku");
        g.gridx=1; g.weightx=1; formPanel.add(bukuCombo,g);
        g.gridx=3; g.weightx=0; formPanel.add(pinjamButton,g); pinjamButton.setText("Pinjam");
        atasPanel.add(formPanel, BorderLayout.CENTER); add(atasPanel, BorderLayout.NORTH);
        tengahPanel.setLayout(new BorderLayout(0,6)); belumKembaliLabel.setText("Buku yang belum dikembalikan");
        tengahPanel.add(belumKembaliLabel, BorderLayout.NORTH); peminjamanTable.setModel(model);
        tabelScroll.setViewportView(peminjamanTable); tengahPanel.add(tabelScroll, BorderLayout.CENTER);
        bawahPanel.setLayout(new BorderLayout(0,8)); kembaliPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        tanggalKembaliLabel.setText("Tanggal kembali"); kembaliPanel.add(tanggalKembaliLabel);
        kembaliPanel.add(tanggalKembaliField); kembalikanButton.setText("Kembalikan");
        kembalikanButton.setEnabled(false); kembaliPanel.add(kembalikanButton);
        bawahPanel.add(kembaliPanel, BorderLayout.NORTH); statusLabel.setText(" ");
        bawahPanel.add(statusLabel, BorderLayout.SOUTH); tengahPanel.add(bawahPanel, BorderLayout.SOUTH);
        add(tengahPanel, BorderLayout.CENTER);
    }
    // </editor-fold>//GEN-END:initComponents

    public JButton getPinjamButton(){return pinjamButton;}
    public JButton getKembalikanButton(){return kembalikanButton;}
    public String getTanggalPinjam(){return tanggalPinjamField.getText();}
    public String getTanggalKembali(){return tanggalKembaliField.getText();}
    public Anggota getAnggotaTerpilih(){return (Anggota)anggotaCombo.getSelectedItem();}
    public Buku getBukuTerpilih(){return (Buku)bukuCombo.getSelectedItem();}
    public BarisLaporan getPeminjamanTerpilih(){int r=peminjamanTable.getSelectedRow();return r<0?null:model.get(peminjamanTable.convertRowIndexToModel(r));}
    public void setTanggal(String s){tanggalPinjamField.setText(s);tanggalKembaliField.setText(s);}
    public void tampilkanPilihan(List<Anggota>a,List<Buku>b){anggotaCombo.setModel(new DefaultComboBoxModel<>(a.toArray(Anggota[]::new)));bukuCombo.setModel(new DefaultComboBoxModel<>(b.toArray(Buku[]::new)));}
    public void tampilkanPeminjamanAktif(List<BarisLaporan>x,LocalDate t){model.setData(x,t);}
    public void tampilkanInfo(String s){JOptionPane.showMessageDialog(this,s,"SiPerpus",JOptionPane.INFORMATION_MESSAGE);}
    public void tampilkanPeringatan(String s){JOptionPane.showMessageDialog(this,s,"Perhatian",JOptionPane.WARNING_MESSAGE);}
    public void tampilkanKesalahan(String s){JOptionPane.showMessageDialog(this,s,"Kesalahan",JOptionPane.ERROR_MESSAGE);}
    public boolean konfirmasi(String s){return JOptionPane.showConfirmDialog(this,s,"Konfirmasi",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION;}

    // Variables declaration - do not modify
    private JLabel anggotaLabel, belumKembaliLabel, bukuLabel, peminjamanBaruLabel, tanggalKembaliLabel, tanggalPinjamLabel, statusLabel;
    private JComboBox<Anggota> anggotaCombo; private JComboBox<Buku> bukuCombo;
    private JPanel atasPanel, bawahPanel, formPanel, kembaliPanel, tengahPanel;
    private JButton kembalikanButton, pinjamButton; private JScrollPane tabelScroll;
    private JTable peminjamanTable; private JTextField tanggalKembaliField, tanggalPinjamField;
    // End of variables declaration
}
