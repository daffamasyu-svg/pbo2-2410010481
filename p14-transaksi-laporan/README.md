# P14 – Transaksi, Laporan, dan Uji Kegunaan SiPerpus

## Identitas
- **Nama:** Daffa Masyu Abas
- **NPM:** 2410010481
- **Kelas:** 5B Reg BJM

## Informasi Proyek
- Mata kuliah: Pemrograman Berbasis Objek 2 (PBO 2)
- Pertemuan: 14
- Nama proyek Maven: `p14-transaksi-laporan`
- Package: `id.ac.uniska.pbo2.siperpus`
- Java: JDK 21

Proyek ini merupakan kelanjutan proyek SiPerpus P12 DAO JDBC. Implementasi P14 mengikuti struktur package SiPerpus dan materi transaksi, laporan, ekspor CSV, serta cetak pada Modul Praktikum P14.

## Struktur utama
- `model`: Buku, Anggota, Peminjaman, BarisLaporan, RekapBuku, StatusPeminjaman.
- `dao`: kontrak Buku, Anggota, Peminjaman, dan Laporan.
- `dao/jdbc`: implementasi JDBC untuk tabel buku, anggota, peminjaman, dan query laporan.
- `dao/memori`: DAO di memori untuk unit test aturan transaksi.
- `service`: aturan transaksi peminjaman, pengembalian, denda, dan perpanjangan dari P13.
- `controller`: controller buku, anggota, peminjaman, dan laporan.
- `view`: halaman buku, anggota, peminjaman, laporan, model tabel, dan jendela utama.
- `util`: Validator, Format, dan EksporCsv.
- `src/test`: unit test JUnit.

## Persiapan database
1. Jalankan MySQL melalui Laragon.
2. Buka HeidiSQL/phpMyAdmin, lalu jalankan `database/pbo2_perpustakaan.sql`.
3. Salin `config.example.properties` menjadi `config.properties` di folder utama proyek.
4. Sesuaikan `db.url`, `db.user`, dan `db.password` dengan konfigurasi MySQL lokal.

**Perhatian:** skrip SQL menghapus dan membuat ulang database `pbo2_perpustakaan`, termasuk data contoh.

## Menjalankan dan menguji
- Jalankan aplikasi melalui kelas `id.ac.uniska.pbo2.siperpus.AplikasiSiPerpus`.
- Jalankan seluruh unit test dengan perintah `mvn test` atau klik kanan proyek lalu pilih **Test** di NetBeans.
- Modul P14 menetapkan target **39 test lulus**.

## Jawaban Eksperimen Praktikum 6 – Modul P14

### 1. Mengganti `IS NULL` menjadi `= NULL`
Jika kondisi `p.tanggal_kembali IS NULL` diganti menjadi `p.tanggal_kembali = NULL`, halaman Peminjaman tidak menampilkan data peminjaman aktif. Dalam SQL, perbandingan dengan `NULL` menggunakan operator `=` tidak menghasilkan nilai TRUE; hasilnya UNKNOWN. Karena itu, pemeriksaan nilai kosong harus menggunakan `IS NULL`. Setelah eksperimen, kondisi dikembalikan menjadi `IS NULL`.

### 2. Meminjam buku empat kali oleh anggota yang sama
Peminjaman keempat ditolak setelah anggota memiliki tiga peminjaman aktif. Pesan yang ditampilkan menjelaskan bahwa anggota sudah meminjam tiga buku dan harus mengembalikan salah satunya terlebih dahulu. Pengecekan tersebut dilakukan oleh `PeminjamanService.pinjam()` dan pelanggarannya dilempar sebagai `AturanPeminjamanException`.

### 3. Mengembalikan buku setelah jatuh tempo dan membuka tab Buku
Stok buku langsung bertambah karena `PeminjamanService.kembalikan()` memperbarui data peminjaman sekaligus menambah stok buku melalui `BukuDao`. Ketika tab Buku dibuka kembali, event perubahan tab pada `JendelaUtama` menjalankan aksi penyegaran controller Buku, sehingga stok terbaru langsung dibaca dan ditampilkan tanpa menekan tombol muat ulang.

## Jawaban Eksperimen Tugas 2 – Halaman Laporan

### 1. Laporan September 2026 dengan status Terlambat
Hasil dapat berbeda ketika diuji pada hari yang berbeda karena status Terlambat dihitung terhadap tanggal acuan saat aplikasi dijalankan (`LocalDate.now()`). Peminjaman yang belum dikembalikan baru masuk kategori terlambat ketika `jatuh_tempo` lebih kecil daripada tanggal acuan. Data dan tanggal saat pengujian juga memengaruhi baris yang tampil.

### 2. Menguji Ekspor CSV di Excel
Kolom Denda dapat dijumlahkan dengan `SUM` apabila nilai yang diekspor tetap berupa angka. Model tabel menyimpan denda sebagai `Long`, dan ekspor menulis nilai angka tanpa menambahkan teks format seperti `Rp`. File menggunakan pemisah titik koma dan penanda UTF-8 sesuai modul. Uji buka di Excel tetap perlu dilakukan pada komputer pengguna.

### 3. Mencetak laporan ke PDF
Fitur Cetak meneruskan tabel aktif ke `JTable.print` dengan judul laporan dan format nomor halaman. Pada dialog cetak, pilih **Microsoft Print to PDF**, simpan berkas, lalu periksa judul serta nomor halaman pada hasil PDF.

## Uji Kegunaan
Modul meminta pengujian antarkelompok dengan minimal 3 peserta dan 4 skenario tugas. Pengujian harus dilakukan kepada peserta nyata yang belum pernah menggunakan aplikasi. Catatan hasil, waktu, kesalahan, ucapan peserta, temuan, tingkat keparahan, dan bukti tangkapan layar tidak boleh direkayasa, sehingga bagian hasil observasi dan perbaikan berbasis peserta perlu diisi setelah sesi pengujian benar-benar dilakukan.

Empat skenario yang dapat digunakan sesuai contoh modul:
1. Mendaftarkan anggota baru bernama Rina Wati dengan NPM `2410010099`.
2. Mencatat peminjaman buku *Clean Code* dan meminta peserta menyebutkan tanggal jatuh tempo.
3. Mencatat pengembalian buku oleh Nur Aisyah dan meminta peserta menyebutkan denda.
4. Menghasilkan file CSV daftar peminjaman bulan September 2026 untuk dibuka di Excel.


## Dokumentasi Hasil Uji coba

![Hasil Pengujian Maven](hasil_test.png)

![Hasil cetak laporan](cetak.png)

![Hasil Eksport CSV](eksport.png)

## Deklarasi Penggunaan AI
Saya menggunakan ChatGPT sebagai alat bantu untuk memahami instruksi Modul P14, membantu menyusun dan memeriksa kode program, serta menyusun dokumentasi dan jawaban eksperimen. Seluruh hasil program tetap perlu diperiksa dan diuji kembali oleh saya sebelum dikumpulkan.

## Catatan pelaksanaan
Hasil uji kegunaan dengan peserta, tangkapan layar hasil Test Results di NetBeans, dan bukti cetak PDF/ekspor CSV merupakan bukti pelaksanaan yang harus dihasilkan dari pengujian langsung. README ini tidak mengklaim bukti tersebut sudah dilakukan.
