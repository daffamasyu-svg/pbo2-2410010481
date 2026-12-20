# Dokumentasi Praktikum P13 — Exception Handling dan Unit Test

## Identitas Mahasiswa

- **Nama:** Daffa Masyu Abas
- **NPM:** 2410010481
- **Kelas:** 5B Reg BJM
- **Mata Kuliah:** Pemrograman Berbasis Objek 2 (TIF1508)
- **Pertemuan:** 13 — Exception Handling dan Unit Test

## 1. Deskripsi Praktikum

Praktikum P13 membahas penanganan exception, pencatatan kejadian menggunakan `java.util.logging`, pengujian unit menggunakan JUnit 5, serta pengelolaan kode menggunakan Git/GitHub. Proyek dibuat terpisah dengan nama `p13-exception-junit` dan package utama `id.ac.uniska.pbo2.siperpus`.

Tujuan praktikum:

1. Membedakan checked exception dan unchecked exception serta memilih jenis yang sesuai.
2. Membuat custom exception dengan pesan yang mudah dipahami pengguna.
3. Mencatat kejadian penting menggunakan logging.
4. Menulis unit test JUnit 5 untuk aturan bisnis dan validasi.
5. Menambahkan fitur perpanjangan peminjaman berdasarkan test yang disediakan.

## 2. Teknologi dan Konfigurasi

- JDK 21 atau lebih baru.
- Apache NetBeans.
- Apache Maven.
- JUnit 5.11.3.
- Maven Surefire Plugin 3.2.5.

Maven digunakan untuk mengelola konfigurasi proyek dan dependency, membangun aplikasi, serta menjalankan unit test. Pengujian service menggunakan DAO di memori sehingga tidak memerlukan koneksi MySQL.

## 3. Struktur Proyek

```text
p13-exception-junit/
├── pom.xml
├── README.md
└── src/
    ├── main/java/id/ac/uniska/pbo2/siperpus/
    │   ├── dao/
    │   │   ├── BukuDao.java
    │   │   ├── AnggotaDao.java
    │   │   ├── PeminjamanDao.java
    │   │   └── memori/
    │   ├── model/
    │   │   ├── Buku.java
    │   │   ├── Anggota.java
    │   │   └── Peminjaman.java
    │   ├── service/
    │   │   ├── AturanPeminjamanException.java
    │   │   └── PeminjamanService.java
    │   ├── util/Validator.java
    │   └── DemoPeminjaman.java
    └── test/java/id/ac/uniska/pbo2/siperpus/
        ├── service/
        │   ├── PeminjamanServiceTest.java
        │   └── PerpanjanganTest.java
        └── util/ValidatorTest.java
```

## 4. Dokumentasi Implementasi

### 4.1 Model dan DAO

Model `Anggota` dan `Peminjaman` merepresentasikan data anggota serta transaksi peminjaman. DAO mendefinisikan operasi akses data. Implementasi DAO di memori digunakan agar pengujian dapat berjalan tanpa database.

### 4.2 Custom Exception

`AturanPeminjamanException` merupakan checked exception (turunan `Exception`). Exception ini digunakan untuk kondisi aturan perpustakaan yang perlu ditangani pemanggil, misalnya anggota atau buku tidak ditemukan, stok habis, batas peminjaman tercapai, atau transaksi tidak dapat diproses.

### 4.3 PeminjamanService

`PeminjamanService` menjalankan aturan bisnis, di antaranya:

- Memastikan anggota dan buku tersedia.
- Menolak peminjaman ketika stok habis.
- Membatasi jumlah peminjaman aktif anggota maksimal tiga buku.
- Menentukan masa pinjam tujuh hari.
- Menghitung denda Rp1.000 per hari keterlambatan.
- Memproses pengembalian dan mengembalikan stok.
- Memperpanjang jatuh tempo satu kali selama tujuh hari sesuai aturan latihan mandiri.

### 4.4 Logging

Kelas service menggunakan `java.util.logging.Logger` untuk mencatat kejadian penting seperti peminjaman, pengembalian, dan perpanjangan. Pesan yang ditampilkan kepada pengguna dibuat mudah dipahami, sedangkan rincian teknis dicatat melalui log.

### 4.5 Validator dan JUnit

`Validator` memeriksa isian seperti NPM, email, kode buku, dan tahun terbit. JUnit 5 digunakan untuk menguji hasil validasi dan aturan bisnis. Test mengikuti pola Arrange, Act, Assert: menyiapkan data, menjalankan aksi, kemudian memeriksa hasil.

## 5. Hasil Pengujian yang Ditargetkan Modul

Modul menetapkan 29 test bawaan:

- 12 test `PeminjamanServiceTest`.
- 17 test `ValidatorTest`.

Latihan mandiri menambahkan 4 test `PerpanjanganTest`, sehingga target akhir menjadi **33 test lulus**.

> **Status verifikasi:** hasil aktual 33 test belum dikonfirmasi dari lingkungan dokumentasi ini karena perintah Maven (`mvn`) tidak tersedia. Jalankan **Test** pada proyek di NetBeans atau `mvn test` pada terminal. Setelah berhasil, masukkan screenshot hasil aktual pada bagian 8. Jangan mengisi status lulus sebelum hasil pengujian benar-benar terlihat.

## 6. Catatan Eksperimen Praktikum 6

Modul meminta setiap perubahan dilakukan satu per satu, kemudian test dijalankan, kegagalan dan pesannya dicatat, lalu kode dikembalikan ke kondisi semula sebelum eksperimen berikutnya.


### Eksperimen 1 — Mengubah DENDA_PER_HARI menjadi 2000

**Perubahan:** ubah konstanta `DENDA_PER_HARI` dari `1000` menjadi `2000`.

**Dampak yang diperkirakan:** test yang mengharapkan denda Rp1.000 per hari tidak lagi sesuai. `kembaliTerlambatDikenaiDenda` mengharapkan Rp3.000 untuk keterlambatan tiga hari, sedangkan hasil perhitungan menjadi Rp6.000. Kasus parameterisasi `hitungDendaSesuaiHariTerlambat` yang mengharapkan Rp1.000 dan Rp5.000 juga akan menerima hasil dua kali lipat.

**Makna:** perubahan tarif denda memengaruhi aturan bisnis dan hasil perhitungan. Test membantu mendeteksi ketidaksesuaian antara implementasi dengan ketentuan yang diuji.


### Eksperimen 2 — Menghilangkan Math.max(0, hariTerlambat)

**Perubahan:** ubah rumus menjadi `hariTerlambat * DENDA_PER_HARI` tanpa pembatas nilai minimum nol.

**Dampak yang diperkirakan:** kasus pengembalian sebelum jatuh tempo menghasilkan nilai denda negatif. Pada test parameterisasi `hitungDendaSesuaiHariTerlambat`, skenario keterlambatan -2 hari mengharapkan denda 0, tetapi rumus baru menghasilkan -2000.

**Makna:** `Math.max(0, hariTerlambat)` diperlukan agar denda tidak pernah bernilai negatif ketika buku dikembalikan sebelum atau tepat pada tanggal jatuh tempo.

### Eksperimen 3 — Menonaktifkan pemeriksaan sudahKembali()

**Perubahan:** jadikan pemeriksaan `peminjaman.sudahKembali()` pada method `kembalikan` sebagai komentar.

**Dampak yang diperkirakan:** test `kembalikanDuaKaliDitolak` gagal karena pengembalian kedua tidak lagi ditolak. Assertion `assertThrows` tidak menerima `AturanPeminjamanException`; proses juga berisiko menambah stok untuk kedua kalinya.

**Makna:** pemeriksaan status pengembalian mencegah satu transaksi diselesaikan lebih dari sekali dan menjaga konsistensi stok.


### Eksperimen 4 — Menghapus anotasi @BeforeEach

**Perubahan:** hapus anotasi `@BeforeEach` pada method `siapkanData()` di `PeminjamanServiceTest`.

**Dampak yang diperkirakan:** JUnit menggunakan instance test baru untuk setiap test secara default. Tanpa `@BeforeEach`, data dan object service tidak disiapkan sebelum masing-masing test. Field seperti `bukuDao`, `peminjamanDao`, `service`, `buku`, dan `anggota` tetap belum diinisialisasi sehingga test `PeminjamanServiceTest` diperkirakan gagal dengan `NullPointerException`.

**Makna:** `@BeforeEach` memastikan setiap test memulai kondisi awal yang konsisten dan tidak bergantung pada test lain.


## 7. Jawaban Pertanyaan Refleksi

### 1. Mengapa AturanPeminjamanException checked, sedangkan DataAksesException unchecked?

`AturanPeminjamanException` dibuat checked karena pelanggaran aturan peminjaman merupakan kondisi yang dapat diperkirakan dan perlu dipikirkan oleh pemanggil. Contohnya stok habis atau batas pinjam tercapai; aplikasi dapat menangani kondisi tersebut dan menyampaikan pesan yang sesuai kepada pengguna. `DataAksesException` dibuat unchecked karena kegagalan akses data atau database merupakan masalah teknis yang umumnya tidak dapat diperbaiki secara langsung pada setiap tempat pemanggilan.

### 2. Apa perbedaan pesan untuk pengguna dan catatan log untuk programmer?

Pesan untuk pengguna harus singkat, jelas, dan menggunakan bahasa yang mudah dipahami, misalnya “Stok buku sedang habis.” Catatan log ditujukan kepada programmer atau pengelola aplikasi untuk membantu penelusuran kejadian dan masalah teknis. Informasi teknis seperti detail kegagalan, kelas, atau konteks proses lebih tepat dicatat di log daripada ditampilkan kepada pengguna.

### 3. Mengapa unit test service tidak memakai MySQL?

Unit test service berfokus memeriksa aturan bisnis, bukan menguji koneksi atau operasi database. DAO di memori menyediakan data uji tanpa membutuhkan server MySQL, sehingga test lebih cepat, sederhana, dan hasilnya tidak bergantung pada konfigurasi atau ketersediaan database.

### 4. Test mana yang gagal pada eksperimen nomor 2, dan apa arti kegagalan tersebut?

Berdasarkan kode test pada modul, skenario yang menguji denda ketika pengembalian dua hari sebelum jatuh tempo pada method `hitungDendaSesuaiHariTerlambat` diperkirakan gagal. Test mengharapkan denda 0, tetapi setelah `Math.max(0, hariTerlambat)` dihapus, hasilnya menjadi -2000. Kegagalan ini menunjukkan bahwa rumus harus membatasi hari keterlambatan minimum nol agar denda tidak negatif. Nama test dan pesan aktual tetap perlu dicocokkan dengan hasil yang tampil saat eksperimen dijalankan.

### 5. Apa manfaat menulis test lebih dahulu seperti pada latihan perpanjangan?

Test lebih dahulu menjelaskan perilaku dan aturan yang harus dipenuhi sebelum implementasi dibuat. Test menjadi acuan yang jelas, membantu menemukan kasus yang terlewat, dan memberi umpan balik ketika kode belum sesuai. Pada latihan ini, empat test memeriksa penambahan tujuh hari, batas satu kali perpanjangan, penolakan jika terlambat, dan penolakan jika peminjaman sudah dikembalikan.

## 8. Dokumentasi Screenshot

Tambahkan screenshot dari panel **Test Results** NetBeans yang menunjukkan total **33 test lulus**, tanpa failure, error, atau skipped.

**Screenshot hasil pengujian 33 test:**



## 9. Deklarasi Penggunaan AI

Saya menggunakan ChatGPT sebagai alat bantu untuk memahami materi praktikum P13, membantu menyusun dokumentasi README, merangkum fungsi bagian program, serta menyusun draf penjelasan eksperimen dan pertanyaan refleksi. Kode dan hasil pengujian tetap perlu diperiksa dan dijalankan kembali oleh saya di Apache NetBeans.



## 11. Kesimpulan

Praktikum P13 menunjukkan bahwa exception handling membantu aplikasi menangani pelanggaran aturan dengan pesan yang sesuai, sedangkan logging menyediakan catatan kejadian untuk kebutuhan penelusuran oleh programmer. Unit test JUnit 5 memeriksa validasi dan aturan bisnis secara terpisah menggunakan DAO di memori sehingga pengujian tidak bergantung pada MySQL. Eksperimen memperlihatkan pentingnya menjaga ketentuan perhitungan denda, mencegah pengembalian ganda, dan menyiapkan data awal setiap test melalui `@BeforeEach`. Latihan perpanjangan menerapkan pengembangan berdasarkan test untuk memastikan aturan perpanjangan dipenuhi. Praktikum dinyatakan selesai setelah seluruh 33 test berhasil dijalankan, hasil eksperimen aktual dicatat, screenshot dilampirkan, dan proyek didorong ke repository GitHub.

---


