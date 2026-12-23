package id.ac.uniska.pbo2.siperpus.view;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.ChangeEvent;

/** Jendela utama SiPerpus dengan navigasi tab. */
public class JendelaUtama extends JFrame {
    private final List<Runnable> aksiSaatDibuka = new ArrayList<>();

    public JendelaUtama(String judul) {
        initComponents();
        setTitle(judul);
        setSize(1100,640);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        halamanTab=new JTabbedPane(); menuBar=new JMenuBar(); fileMenu=new JMenu(); keluarItem=new JMenuItem();
        bantuanMenu=new JMenu(); tentangItem=new JMenuItem();
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("SiPerpus"); getContentPane().setLayout(new BorderLayout());
        halamanTab.addChangeListener(evt -> halamanTabStateChanged(evt));
        getContentPane().add(halamanTab,BorderLayout.CENTER);
        fileMenu.setText("File"); fileMenu.setMnemonic('F'); keluarItem.setText("Keluar");
        keluarItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q,InputEvent.CTRL_DOWN_MASK));
        keluarItem.addActionListener(evt -> keluarItemActionPerformed(evt)); fileMenu.add(keluarItem);
        menuBar.add(fileMenu); bantuanMenu.setText("Bantuan"); bantuanMenu.setMnemonic('B');
        tentangItem.setText("Tentang"); tentangItem.addActionListener(evt -> tentangItemActionPerformed(evt));
        bantuanMenu.add(tentangItem); menuBar.add(bantuanMenu); setJMenuBar(menuBar);
    }
    // </editor-fold>//GEN-END:initComponents

    private void halamanTabStateChanged(ChangeEvent evt) {
        int indeks=halamanTab.getSelectedIndex();
        if(indeks>=0 && indeks<aksiSaatDibuka.size()) aksiSaatDibuka.get(indeks).run();
    }
    private void keluarItemActionPerformed(ActionEvent evt) {
        dispatchEvent(new WindowEvent(this,WindowEvent.WINDOW_CLOSING));
    }
    private void tentangItemActionPerformed(ActionEvent evt) {
        JOptionPane.showMessageDialog(this,"SiPerpus\nContoh proyek Pemrograman Berbasis Objek 2\nUNISKA Banjarmasin","Tentang",JOptionPane.INFORMATION_MESSAGE);
    }
    public void tambahHalaman(String judul,JPanel panel,Runnable saatDibuka){aksiSaatDibuka.add(saatDibuka);halamanTab.addTab(judul,panel);}

    // Variables declaration - do not modify
    private JMenuBar menuBar; private JMenu fileMenu,bantuanMenu; private JMenuItem keluarItem,tentangItem;
    private JTabbedPane halamanTab;
    // End of variables declaration
}
