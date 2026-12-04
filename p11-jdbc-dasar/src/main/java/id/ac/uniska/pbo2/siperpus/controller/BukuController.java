package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import java.util.List;

/** Controller mengatur alur aksi tanpa membuat view mengakses DAO secara langsung. */
public class BukuController {
    private final BukuDao dao;
    private final PanelBuku view;

    public BukuController(BukuDao dao, PanelBuku view) {
        this.dao = dao;
        this.view = view;
        view.getTambahButton().addActionListener(e -> tambah());
        view.getUbahButton().addActionListener(e -> ubah());
        view.getHapusButton().addActionListener(e -> hapus());
        view.getCariButton().addActionListener(e -> muatData());
        view.getCariField().addActionListener(e -> muatData());
        muatData();
    }

    public void muatData() {
        try {
            String kata = view.getKataKunci();
            List<Buku> data = kata.isEmpty() ? dao.semua() : dao.cari(kata);
            view.tampilkanData(data);
        } catch (RuntimeException e) {
            view.tampilkanKesalahan(pesanError(e));
        }
    }

    private void tambah() {
        Buku isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Buku", isian);
            if (isian == null) return;
            try {
                if (dao.cariKode(isian.kode()) == null) break;
                view.tampilkanKesalahan("Kode " + isian.kode() + " sudah dipakai buku lain.");
            } catch (RuntimeException e) {
                view.tampilkanKesalahan(pesanError(e));
                return;
            }
        }
        try {
            dao.tambah(isian);
            muatData();
            view.tampilkanInfo("Buku \"" + isian.judul() + "\" berhasil ditambahkan.");
        } catch (RuntimeException e) {
            view.tampilkanKesalahan(pesanError(e));
        }
    }

    private void ubah() {
        Buku lama = view.getBukuTerpilih();
        if (lama == null) return;
        Buku isian = lama;
        while (true) {
            isian = view.tampilkanDialog("Ubah Buku", isian);
            if (isian == null) return;
            try {
                Buku pemilikKode = dao.cariKode(isian.kode());
                if (pemilikKode == null || pemilikKode.id() == lama.id()) break;
                view.tampilkanKesalahan("Kode " + isian.kode() + " sudah dipakai buku lain.");
            } catch (RuntimeException e) {
                view.tampilkanKesalahan(pesanError(e));
                return;
            }
        }
        try {
            dao.ubah(isian);
            muatData();
            view.tampilkanInfo("Buku \"" + isian.judul() + "\" berhasil diubah.");
        } catch (RuntimeException e) {
            view.tampilkanKesalahan(pesanError(e));
        }
    }

    private void hapus() {
        Buku buku = view.getBukuTerpilih();
        if (buku == null) return;
        if (view.konfirmasi("Hapus buku \"" + buku.judul() + "\"?")) {
            try {
                dao.hapus(buku.id());
                muatData();
                view.tampilkanInfo("Buku \"" + buku.judul() + "\" berhasil dihapus.");
            } catch (RuntimeException e) {
                view.tampilkanKesalahan(pesanError(e));
            }
        }
    }

    private static String pesanError(Throwable e) {
        Throwable akar = e;
        while (akar.getCause() != null) akar = akar.getCause();
        return akar.getMessage() == null ? e.getMessage() : akar.getMessage();
    }
}
