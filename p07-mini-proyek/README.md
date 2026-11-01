# Katalog Buku Perpustakaan

Mini proyek individual Pertemuan 7, Pemrograman Berbasis Objek 2 (TIF1508), UNISKA Banjarmasin.

- Nama: Daffa masyu abas
- NPM: 2410010481
- Proyek: `p07-mini-proyek`

## Video Demo

https://drive.google.com/file/d/1Az06HkO_cWwx2xFSzICDw447Mj46Qe1a/view?usp=sharing

## Fitur

| No | Fitur | Keterangan |
|----|-------|------------|
| 1 | Tabel buku | Kolom kode, judul, penulis, tahun terbit, status, memakai `BukuTableModel` (AbstractTableModel) |
| 2 | Data contoh | 5 buku saat aplikasi dibuka |
| 3 | Tambah dan ubah | `DialogBuku` (JDialog Form modal), kode dan judul wajib diisi, tahun angka 1900 sampai tahun sekarang |
| 4 | Hapus | Dengan konfirmasi, memakai `convertRowIndexToModel` |
| 5 | Menu | Menu File dan Buku dengan mnemonic, accelerator Ctrl+N (Tambah), Ctrl+E (Ubah), Ctrl+D (Hapus) |
| 6 | Pencarian | Menyaring berdasarkan kode, judul, atau penulis |
| 7 | Status | Jumlah buku yang ditampilkan dan jumlah buku yang tersedia |
| 8 | Tampilan | JFrame Form dan JDialog Form (file `.form`), FlatLaf, tombol Ubah dan Hapus aktif sesuai pilihan |

## Struktur Kelas

| Kelas | Jenis | Fungsi |
|-------|-------|--------|
| `StatusBuku` | Enum | Status Tersedia atau Dipinjam |
| `Buku` | Record | Data satu buku |
| `BukuTableModel` | AbstractTableModel | Menghubungkan daftar buku dengan JTable |
| `DialogBuku` | JDialog Form | Dialog tambah dan ubah buku |
| `KatalogBuku` | JFrame Form | Jendela utama |

## Peta Event

### KatalogBuku

| Komponen | Event | Method yang dipanggil |
|----------|-------|-----------------------|
| `tambahButton`, `tambahItem` | Action: actionPerformed | `tambah()` |
| `ubahButton`, `ubahItem` | Action: actionPerformed | `ubah()` |
| `hapusButton`, `hapusItem` | Action: actionPerformed | `hapus()` |
| `cariField` | Key: keyReleased | `saring()` |
| `bukuTable` | Mouse: mouseClicked | Klik dua kali memanggil `ubah()` |
| `keluarItem` | Action: actionPerformed | `dispose()` |
| `bukuTable` (selection) | ListSelectionListener (di konstruktor) | `perbaruiTombol()` |

### DialogBuku

| Komponen | Event | Method yang dipanggil |
|----------|-------|-----------------------|
| `simpanButton` | Action: actionPerformed | `simpan()` (validasi, lalu `dispose()`) |
| `batalButton` | Action: actionPerformed | `dispose()` |

## Cara Menjalankan

1. Buka proyek `p07-mini-proyek` di Apache NetBeans (JDK 21 atau lebih baru).
2. Klik kanan proyek, pilih Build.
3. Jalankan `KatalogBuku.java` (Run File).

## Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk: [SESUAIKAN DENGAN YANG SEBENARNYA, contoh: memahami langkah-langkah praktikum, membantu menyusun kerangka kode `BukuTableModel`, `DialogBuku`, dan `KatalogBuku`, membantu mencari penyebab error saat mengetik kode, dan membantu menyusun README ini]. Seluruh kode saya ketik, jalankan, dan uji sendiri di NetBeans.
