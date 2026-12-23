package id.ac.uniska.pbo2.siperpus.model;
public enum StatusPeminjaman {SEMUA("Semua status"),BELUM_KEMBALI("Belum kembali"),TERLAMBAT("Terlambat"),SUDAH_KEMBALI("Sudah kembali");private final String label;StatusPeminjaman(String s){label=s;}public String toString(){return label;}}
