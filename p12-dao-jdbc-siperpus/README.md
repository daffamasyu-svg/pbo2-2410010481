# P12 – Integrasi GUI dan Database dengan DAO (SiPerpus)

## Identitas

- **Nama:** Daffa Masyu Abas
- **NPM:** 2410010481
- **Kelas:** 5B Reg BJM
- **Mata Kuliah:** Pemrograman Berbasis Objek 2

## Deskripsi Proyek

Proyek ini merupakan kelanjutan aplikasi SiPerpus dari Pertemuan 10 dan 11. Pada Pertemuan 12, penyimpanan data buku menggunakan implementasi `BukuDaoJdbc` yang mengakses MySQL melalui JDBC. Tampilan GUI dan alur MVC tetap dipertahankan, sedangkan kode SQL dipusatkan pada lapisan DAO.

## Struktur dan Perubahan P12

- `config/Database.java`: satu-satunya kelas yang membuka koneksi MySQL dengan membaca `config.properties`.
- `dao/DataAksesException.java`: membungkus `SQLException` menjadi exception aplikasi yang tidak mengharuskan interface DAO bergantung pada JDBC.
- `dao/jdbc/BukuDaoJdbc.java`: implementasi `BukuDao` untuk operasi SELECT, INSERT, UPDATE, dan DELETE menggunakan `PreparedStatement`.
- `controller/BukuController.java`: setiap aksi dijalankan melalui `jalankan()` agar kegagalan akses data ditampilkan sebagai pesan yang dapat dipahami.
- `AplikasiBuku.java`: menggunakan `new BukuDaoJdbc()` dan menampilkan keterangan MySQL pada judul jendela.
- `Buku`, `BukuDao`, `PanelBuku`, `DialogBuku`, `JendelaBuku`, dan `BukuTableModel` tetap menjadi bagian model, kontrak DAO, dan GUI.

## Persiapan Menjalankan Aplikasi

1. Gunakan JDK 21 atau lebih baru dan Apache NetBeans.
2. Jalankan MySQL melalui Laragon.
3. Jika database belum tersedia, impor `database/pbo2_perpustakaan.sql` melalui HeidiSQL/phpMyAdmin. **Perhatian:** skrip tersebut menjalankan `DROP DATABASE IF EXISTS` sehingga database lama dengan nama yang sama akan dibuat ulang.
4. Salin `config.example.properties` menjadi `config.properties` pada folder utama proyek.
5. Sesuaikan `db.url`, `db.user`, dan `db.password` dengan konfigurasi MySQL lokal. Jangan mengunggah `config.properties` ke GitHub karena sudah tercantum dalam `.gitignore`.
6. Buka proyek melalui NetBeans, tunggu Maven mengunduh dependensi, lalu jalankan `id.ac.uniska.pbo2.siperpus.AplikasiBuku`.

Dependensi utama: MySQL Connector/J 8.4.0 dan FlatLaf 3.5.4. Proyek dikonfigurasi untuk Java 21.

## Jawaban Eksperimen Praktikum 6

Jawaban berikut menjelaskan hasil yang diharapkan berdasarkan alur program dan struktur database pada modul. Pengujian langsung di komputer dengan Laragon/NetBeans perlu dilakukan untuk mencatat hasil aktual.

### 1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.

Pada P12, data buku yang ditambahkan disimpan ke tabel `buku` di MySQL. Setelah aplikasi ditutup dan dijalankan kembali, data tersebut tetap tersedia karena tersimpan secara permanen di database. Berbeda dengan P10 yang menggunakan `BukuDaoMemori`, data tambahan di memori akan hilang ketika aplikasi ditutup karena penyimpanannya hanya berada di dalam List selama program berjalan.

### 2. Pilih buku PBO-001 lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?

Penghapusan ditolak karena buku dengan kode `PBO-001` sudah memiliki riwayat peminjaman pada tabel `peminjaman`. Kolom `peminjaman.buku_id` memiliki foreign key yang mengacu ke `buku.id`, sehingga MySQL menolak penghapusan data buku yang masih direferensikan.

Pesan khusus berasal dari blok `catch (SQLIntegrityConstraintViolationException)` pada `BukuDaoJdbc.hapus()`. Exception tersebut dibungkus menjadi `DataAksesException` dengan pesan **“Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman.”** Kemudian `BukuController.jalankan()` menampilkan pesan melalui view.

### 3. Klik Stop di Laragon, lalu klik Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.

Saat MySQL dihentikan, operasi pencarian tidak dapat membuka koneksi database. DAO membungkus `SQLException` menjadi `DataAksesException` dengan pesan utama **“Data buku gagal dibaca.”** Controller menampilkan pesan tersebut beserta detail penyebab dari JDBC, yang umumnya berupa kegagalan komunikasi/koneksi ke server MySQL (*Communications link failure*). Setelah MySQL dijalankan kembali, pencarian dapat dilakukan lagi.

### 4. Di HeidiSQL, jalankan `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'`, lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?

Tabel berubah karena ketika tombol Cari ditekan, controller memanggil DAO untuk menjalankan query `SELECT` ke MySQL. `BukuDaoJdbc` membaca data terbaru dari database dan mengubah setiap baris `ResultSet` menjadi object `Buku`. Karena aplikasi mengambil data langsung dari database, perubahan yang dilakukan melalui HeidiSQL ikut ditampilkan setelah pencarian/muat ulang data.

### 5. Ganti kembali `new BukuDaoJdbc()` menjadi `BukuDaoMemori.denganContoh()`. Apakah aplikasi masih berjalan saat MySQL mati?

Ya, aplikasi tetap dapat berjalan untuk data contoh yang disediakan `BukuDaoMemori`, meskipun MySQL mati. Implementasi tersebut menyimpan data pada `List` di memori dan tidak membuka koneksi database. Namun, perubahan data hanya bersifat sementara dan akan hilang ketika aplikasi ditutup. Untuk mengembalikan aplikasi ke mode P12, gunakan lagi `new BukuDaoJdbc()`.

## Deklarasi Penggunaan AI

Saya menggunakan **ChatGPT (OpenAI)** sebagai alat bantu untuk:
1. Membaca dan memahami instruksi Modul Praktikum P12.
2. membantu mengatasi eror pada tahan compile pada project
3. Membantu menyusun dokumentasi proyek dan draf jawaban Eksperimen Praktikum 6.

Saya tetap bertanggung jawab untuk memeriksa kode, menjalankan aplikasi, menguji operasi CRUD dan skenario eksperimen pada lingkungan NetBeans serta MySQL/Laragon, dan memastikan hasil akhirnya sesuai dengan kondisi pengujian sebenarnya.

