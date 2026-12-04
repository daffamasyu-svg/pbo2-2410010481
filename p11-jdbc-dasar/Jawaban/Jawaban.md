# Jawaban Praktikum PBO 2 Pertemuan 10

Nama: Daffa Masyu Abas
NPM: 2410010481
Kelas: 5B REG BJM

## Eksperimen Praktikum 6

1. **`new BukuDaoMemori()`**
   Tabel kosong dan status menampilkan "Menampilkan 0 buku", karena DAO
   dibuat tanpa data contoh. Hanya kelas AplikasiBuku yang perlu diubah,
   karena di sanalah DAO dibuat. Controller hanya mengenal tipe BukuDao.

2. **Tambah buku berkode PBO-001**
   Kode yang sudah dipakai memunculkan pesan kesalahan. Setelah pesan
   ditutup, dialog muncul lagi dengan isian sebelumnya, karena controller
   mengirim buku hasil isian sebagai nilai awal pemanggilan dialog berikutnya
   di dalam perulangan while.

3. **`dao.hapus` dipindah ke PanelBuku**
   PanelBuku harus mengimpor BukuDao (paket dao). Ini melanggar MVC karena
   view menjadi tahu cara data disimpan. Memanggil DAO adalah tugas
   controller, sedangkan view hanya menampilkan data.

4. **Method `stokHabis()` di BukuDao**
   BukuDaoMemori gagal dikompilasi dengan pesan "is not abstract and does
   not override abstract method stokHabis()". Kelas yang implements interface
   wajib mengimplementasikan semua method-nya. Controller dan view tidak
   terpengaruh karena hanya memakai tipe interface.

5. **Tombol Cetak tanpa event**
   Yang perlu diubah adalah BukuController: PanelBuku hanya menambah getter
   tombol, lalu controller memasang listener dan logika cetaknya seperti
   tombol Tambah, Ubah, dan Hapus. Bukan PanelBuku, karena view tidak boleh
   berisi logika aksi.

## Pertanyaan Refleksi

1. **Inheritance vs realization**
   Inheritance: garis utuh berkepala segitiga kosong (kelas mewarisi kelas,
   extends). Realization: garis putus-putus berkepala segitiga kosong
   (kelas mengimplementasikan interface, implements).

2. **Mengapa dao bertipe BukuDao, bukan BukuDaoMemori?**
   Agar controller hanya bergantung pada kontrak, bukan pada cara
   penyimpanan tertentu. Penyimpanan bisa diganti (misalnya ke database)
   tanpa mengubah controller dan tampilan.

3. **Tanggung jawab yang tidak boleh ada di view**
   Mengakses atau memanggil DAO secara langsung, dan logika menanggapi aksi
   pengguna (misalnya menyimpan atau menghapus data). Itu tugas controller.

4. **Relasi dan multiplicity terpenting di topik kelompok**
   Topik kelompok kami adalah SiRental (rental kendaraan). Kelas Penyewaan
   menjadi pusat transaksi dengan dua relasi terpenting:

   - **Kendaraan 1 dengan 0..\* Penyewaan** (relasi "disewa"). Satu kendaraan
     bisa disewa berkali-kali dari waktu ke waktu, sedangkan satu transaksi
     penyewaan hanya untuk satu kendaraan. Relasi ini penting karena dari
     sinilah status kendaraan ("tersedia" atau "disewa") dikendalikan, supaya
     kendaraan yang sedang disewa tidak disewakan ganda. Di database, relasi
     ini menjadi foreign key plat_nomor di tabel penyewaan.
   - **Penyewaan 1 dengan 0..1 Pengembalian** (relasi "memiliki"). Setiap
     penyewaan paling banyak punya satu pengembalian. Penyewaan yang belum
     dikembalikan belum punya data pengembalian (0), dan yang sudah
     dikembalikan punya tepat satu (1). Relasi ini penting karena denda
     keterlambatan dihitung dari data pengembalian, dan di database ia
     menjadi kolom id_penyewaan di tabel pengembalian dengan constraint
     UNIQUE.

   Relasi lain mengikuti pola yang sama, yaitu Pelanggan 1 dengan 0..\*
   Penyewaan, Petugas 1 dengan 0..\* Penyewaan, dan Petugas 1 dengan 0..\*
   Pengembalian.

5. **Jika penyimpanan diganti MySQL**
   Dibuat kelas baru (misalnya BukuDaoJdbc implements BukuDao), dan
   AplikasiBuku diubah untuk memakainya. Dependency driver ditambahkan di
   pom.xml. BukuController, PanelBuku, dan Buku tidak perlu diubah.

## Deklarasi Penggunaan AI

Saya menggunakan Claude (AI) sebagai pemandu langkah pengerjaan di NetBeans,
untuk membantu mencari penyebab error kompilasi, dan untuk membantu merapikan
jawaban.
