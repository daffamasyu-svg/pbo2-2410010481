# Jawaban Praktikum PBO 2 Pertemuan 11

Nama: Daffa Masyu Abas  
NPM: 2410010481  
Kelas: 5B REG BJM

## Eksperimen Praktikum 6

1. **Laragon dihentikan, kemudian `UjiKoneksi` dijalankan.**  
   Koneksi akan gagal karena server MySQL tidak aktif. Program menampilkan pesan kegagalan koneksi dari `SQLException` (umumnya komunikasi dengan server gagal).

2. **`config.properties` diganti nama menjadi `config.txt`.**  
   Program menghasilkan `IllegalStateException` karena file konfigurasi yang diwajibkan tidak ditemukan. Exception dilempar dari method `KoneksiDatabase.bacaKonfigurasi()` dan diteruskan melalui `KoneksiDatabase.buka()`.

3. **Kode buku `PBO-101` diubah menjadi `PBO-001`.**  
   INSERT ditolak karena `PBO-001` sudah ada pada tabel `buku`. Constraint `UNIQUE` pada kolom `kode` mencegah kode buku yang sama disimpan dua kali.

4. **Baris `ps.setString(1, "%" + kata + "%")` pada `cariJudul` dihapus.**  
   Parameter pertama pada query `LIKE ?` tidak pernah diisi. Saat `executeQuery()` dijalankan, JDBC akan menghasilkan `SQLException` karena nilai parameter belum ditentukan.

## Mengapa anggota 2410010001 tidak dapat dihapus?

Anggota tersebut sudah digunakan pada tabel `peminjaman` melalui `anggota_id`. Foreign key `fk_peminjaman_anggota` menghubungkan `peminjaman.anggota_id` dengan `anggota.id`. MySQL menolak penghapusan agar data transaksi peminjaman tidak menjadi yatim (orphan). Tidak ada aturan `ON DELETE CASCADE` pada constraint tersebut.

## Pertanyaan Refleksi

1. **Apa perbedaan `executeQuery` dan `executeUpdate`?**  
   `executeQuery()` digunakan untuk menjalankan SELECT dan menghasilkan `ResultSet`. `executeUpdate()` digunakan untuk INSERT, UPDATE, dan DELETE serta mengembalikan jumlah baris yang terpengaruh.

2. **Mengapa nomor parameter PreparedStatement dimulai dari 1?**  
   JDBC memberi nomor parameter berdasarkan urutan tanda tanya (`?`) di dalam query. Penomoran JDBC dimulai dari 1, bukan berdasarkan nomor kolom pada tabel.

3. **Mengapa input `admin' --` dapat membuat login tembus pada query yang tidak aman?**  
   Karena input digabung langsung ke teks SQL. Tanda petik menutup nilai username, sedangkan `-- ` memulai komentar SQL sehingga pemeriksaan password setelahnya diabaikan. `PreparedStatement` mencegah hal ini karena input diperlakukan sebagai nilai data.

4. **Apa akibatnya jika Connection tidak pernah ditutup?**  
   Koneksi yang terus terbuka menghabiskan sumber daya dan batas koneksi MySQL. Akhirnya aplikasi dapat kesulitan atau gagal membuka koneksi baru. `try-with-resources` menutupnya otomatis.

5. **Mengapa kredensial database tidak boleh ditulis di dalam kode?**  
   Karena kode dapat dibagikan atau diunggah ke repository. Jika username dan password tertanam di source code, orang lain dapat memperoleh akses ke database. Kredensial disimpan di `config.properties` dan file itu dikecualikan dari Git melalui `.gitignore`.

## Deklarasi Penggunaan AI

Saya menggunakan ChatGPT untuk membantu membaca dan memahami Modul P11, meninjau proyek P10, membantu implementasi koneksi JDBC dan CRUD sesuai modul, serta menyusun draf jawaban eksperimen dan refleksi. Saya tetap perlu menjalankan dan memeriksa aplikasi pada lingkungan NetBeans dan MySQL saya sendiri.

## Checklist pengumpulan

- [ ] Repository berisi proyek Maven SiPerpus dan `CrudAnggotaKonsol`.
- [ ] `config.example.properties` ikut disimpan di repository.
- [ ] `config.properties` tidak muncul pada `git status`.
- [ ] Database SQL berhasil dijalankan.
- [ ] `UjiKoneksi` berhasil menampilkan MySQL dan nama database.
- [ ] `CrudAnggotaKonsol` berhasil dijalankan dan keluarannya diambil sebagai screenshot.
- [ ] Jawaban eksperimen dan deklarasi penggunaan AI disertakan.
- [ ] Commit dibuat dengan pesan yang menjelaskan perubahan.
