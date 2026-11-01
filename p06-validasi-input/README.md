# Validasi Input dan Kegunaan (Pertemuan 6)

Tugas Pertemuan 6, Pemrograman Berbasis Objek 2 (TIF1508), UNISKA Banjarmasin.

- Nama: Daffa Masyu Abas
- NPM: 2410010481
- Proyek: `p06-validasi-input`

## 1. Lembar Peer Review dari Teman

Lembar peer review diisi oleh teman saat meninjau form `FormAnggotaPerpustakaan` milik saya.

![Lembar peer review](img/peer-review.png)
untuk pengerjaan yang perlu di perbaiki sudah di kerjakan dan di perbaiki berdasarkan pratinjau.

Nama peninjau: M. Ridho Fadillah (2410010166)


## 2. Tangkapan Layar Form dengan Pesan Kesalahan

Form setelah tombol Daftar diklik dengan data salah. Garis merah, pesan di bawah isian, dan ringkasan jumlah kesalahan terlihat.

![Form dengan pesan kesalahan](img/pesan_eror.png)

## 3. Tangkapan Layar Jendela Navigator

Jendela Navigator memperlihatkan label pesan: `npmPesanLabel`, `namaPesanLabel`, `prodiPesanLabel`, `emailPesanLabel`, dan `hpPesanLabel`.

![Navigator dengan label pesan](img/navigator.png)

## 4. Jawaban Eksperimen Praktikum 4

**Eksperimen 1: mengetik huruf pada isian NPM.**
Huruf tidak muncul di isian sama sekali. Penyebabnya adalah baris `evt.consume();` di dalam `npmFieldKeyTyped`, yang dijalankan ketika `!Character.isDigit(evt.getKeyChar())` bernilai true. `consume()` membatalkan karakter sehingga tidak dimasukkan ke isian. Kondisi `penuh` pada baris yang sama juga membatasi NPM paling banyak 10 digit.

**Eksperimen 2: mengisi email dengan `siti@`, lalu menekan Tab.**
Pesan kesalahan muncul saat Tab ditekan, yaitu ketika fokus meninggalkan isian email. Saat itu event `focusLost` memanggil `emailFieldFocusLost`, yang menjalankan `periksaEmail()` karena isian tidak kosong. Pesan tidak muncul selama pengguna masih mengetik. Pesannya: "Format email belum benar, contoh: nama@contoh.com".

**Eksperimen 3: mengklik isian Nama tanpa mengetik, lalu menekan Tab.**
Tidak ada pesan kesalahan karena `namaFieldFocusLost` hanya memanggil `periksaNama()` jika `!namaField.getText().isBlank()`. Isian kosong tidak diperiksa saat fokus berpindah, sehingga pengguna yang hanya melewati isian tidak langsung ditandai salah. Isian kosong baru diperiksa saat tombol Daftar diklik.

**Eksperimen 4: mencentang persetujuan, lalu mengklik Daftar dengan form kosong.**
Isian NPM mendapat fokus. Method `daftar()` memeriksa semua isian sekaligus, mengumpulkan yang salah ke dalam list `salah` dengan urutan NPM, Nama, Program studi, Email, Nomor HP, lalu memanggil `salah.get(0).requestFocusInWindow()`. Karena NPM berada paling atas dalam list, NPM yang mendapat fokus. Label status menampilkan jumlah isian yang perlu diperbaiki.

**Eksperimen 5: menekan Alt bersama huruf N.**
Isian Nama lengkap (`namaField`) mendapat fokus. Properti yang mengaturnya adalah `displayedMnemonic` pada `namaLabel` yang bernilai `N`, bersama properti `labelFor` pada label yang sama yang menunjuk ke `namaField`. Mnemonic pada label memindahkan fokus ke komponen yang ditunjuk `labelFor`.

**Eksperimen 6: mengisi beberapa isian, mengklik Batal, lalu memilih No.**
Data tetap ada. Method `batal()` menampilkan dialog konfirmasi saat `adaIsian()` bernilai true, dan jika jawabannya bukan `YES_OPTION` method langsung `return` sebelum `kosongkan()` dipanggil. Jika form masih kosong, dialog konfirmasi tidak muncul.

## 5. Jawaban Pertanyaan Refleksi

**1. Mengapa aturan validasi dipisahkan ke kelas Validator, bukan ditulis langsung di event handler?**
Aturan validasi terpisah dari tampilan sehingga dapat diuji tanpa GUI (seperti pada `UjiValidator`, dan nanti dengan JUnit). Aturan yang sama juga bisa dipakai ulang oleh beberapa event handler atau beberapa form, dan perubahan aturan cukup dilakukan di satu tempat. Event handler menjadi pendek dan hanya mengurus tampilan.

**2. Mengapa isian kosong tidak langsung ditandai merah saat pengguna hanya melewatinya?**
Pengguna yang hanya melewati isian (misalnya dengan menekan Tab) belum tentu salah, karena mungkin akan kembali mengisinya nanti. Menandai merah terlalu cepat membuat pengguna merasa dimarahi sebelum sempat mengisi. Karena itu isian kosong baru diperiksa saat tombol Daftar diklik, sedangkan isian yang sudah diisi langsung diperiksa saat fokus berpindah.

**3. Tiga heuristik Nielsen yang diterapkan pada form beserta buktinya.**
- Pencegahan kesalahan: isian NPM hanya menerima angka dan paling banyak 10 digit melalui `evt.consume()` pada event `keyTyped`, sehingga karakter yang salah tidak pernah masuk.
- Membantu memperbaiki kesalahan: pesan di bawah isian menyebut isian yang salah dan cara memperbaikinya, misalnya "Format email belum benar, contoh: nama@contoh.com", disertai garis merah pada isian.
- Kendali dan kebebasan pengguna: tombol Batal meminta konfirmasi sebelum mengosongkan form yang sudah berisi data, dan pengguna dapat memilih No untuk mempertahankan isiannya.

**4. Mengapa pesan kesalahan tidak boleh hanya berupa warna merah?**
Sebagian pengguna buta warna sehingga tidak dapat membedakan merah dari warna lain. Pesan harus disertai teks yang menjelaskan isian mana yang salah dan cara memperbaikinya, agar informasinya tetap sampai tanpa bergantung pada warna.

**5. Temuan peer review mana yang paling bermanfaat bagi Anda dan mengapa?**
Temuan yang paling bermanfaat adalah ringkasan "isian perlu diperbaiki" yang tidak ikut berubah setelah isian diperbaiki. Saat membuat form, saya hanya menguji alur "klik Daftar lalu muncul kesalahan" dan tidak memikirkan apa yang dilihat pengguna sesudah memperbaikinya. Teman saya melihat form dari sudut pengguna, sehingga menemukan status yang sudah usang dan menyesatkan. Temuan ini membuat saya sadar bahwa umpan balik harus selalu diperbarui mengikuti keadaan form, bukan hanya ditampilkan sekali.

## 6. Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk membantu menyusun kerangka README ini, merapikan draf jawaban eksperimen dan refleksi, serta membantu menyusun contoh tabel temuan, menyusun code, juga membuatkan step pengerjaan berdasarkan modul.
