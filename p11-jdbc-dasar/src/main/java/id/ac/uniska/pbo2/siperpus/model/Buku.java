/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.model;

/**
 *
 * @author Daffa masyu abas (2410010481)
 */
public record Buku(int id, String kode, String judul, String penulis, int tahun, int stok) {
public Buku denganId(int idBaru) {
        return new Buku(idBaru, kode, judul, penulis, tahun, stok);
    }

    /** Salinan buku dengan stok baru, dipakai saat buku dipinjam atau dikembalikan. */
    public Buku denganStok(int stokBaru) {
        return new Buku(id, kode, judul, penulis, tahun, stokBaru);
    }
}
