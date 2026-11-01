# Jawaban Eksperimen dan Pertanyaan Refleksi Praktikum 5

Nama: Daffa masyu abas
NPM: 2410010481
Proyek: p07-tabel-dan-menu

## A. Jawaban Eksperimen

### Eksperimen 1: baris fireTableRowsInserted dijadikan komentar

Tabel tidak langsung berubah setelah kontak baru ditambahkan. Data sudah masuk ke list `daftar`, tetapi JTable tidak diberi tahu sehingga tidak menggambar ulang. Label status menjadi janggal (misalnya "Menampilkan 5 dari 6 kontak") karena jumlah baris model sudah bertambah sedangkan tabel masih menampilkan 5 baris. Kesimpulan: setiap perubahan data di model wajib diikuti method `fire...`.

### Eksperimen 2: barisTerpilih diganti menjadi return kontakTable.getSelectedRow();

Setelah mencari "ah", Ahmad Fauzi berada di baris tampilan 1, sedangkan baris model nomor 1 adalah Budi Santoso. Dialog konfirmasi menampilkan "Hapus kontak Budi Santoso?", bukan Ahmad Fauzi. Jika dijawab Yes, kontak yang salah terhapus. Karena itu `convertRowIndexToModel` wajib dipakai.

### Eksperimen 3: super(pemilik, judul, true) diubah menjadi false

Dialog tidak lagi mengunci jendela utama, sehingga jendela utama tetap bisa diklik saat dialog terbuka. `setVisible(true)` tidak lagi menunggu dialog ditutup, sehingga `tampilkan()` langsung mengembalikan `hasil` yang masih `null`. Akibatnya kontak yang diisi di dialog tidak ditambahkan ke tabel.

### Eksperimen 4: Ctrl+E dan Ctrl+D saat tidak ada baris dipilih

`perbaruiTombol()` memanggil `ubahItem.setEnabled(false)` dan `hapusItem.setEnabled(false)` saat tidak ada baris terpilih. Menu item yang nonaktif tidak menjalankan acceleratornya. Ctrl+N tetap bekerja karena `tambahItem` tidak pernah dinonaktifkan.

### Eksperimen 5: accelerator hapusItem diubah menjadi Delete tanpa Ctrl

Di `initComponents()`, baris `hapusItem.setAccelerator(...)` berubah dari `KeyStroke.getKeyStroke(KeyEvent.VK_D, InputEvent.CTRL_DOWN_MASK)` menjadi `KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0)`. Yang berubah adalah kode tombol (VK_D menjadi VK_DELETE) dan modifier (CTRL_DOWN_MASK menjadi 0).

### Eksperimen 6: model dibuat setelah initComponents()

Program gagal berjalan dengan pesan error: [TULIS PESAN ERROR PERSIS YANG MUNCUL DI OUTPUT, kemungkinan Cannot set a null TableModel]. Penyebabnya, `initComponents()` dipanggil lebih dulu dan menjalankan `kontakTable.setModel(model)` saat `model` masih `null`, karena baru diisi setelahnya. Karena itu atribut `model` harus dibuat saat dideklarasikan, sebelum `initComponents()` dipanggil.

## B. Jawaban Pertanyaan Refleksi

### 1. Mengapa JTable disebut tidak menyimpan data?

JTable hanya menampilkan. Setiap kali menggambar, JTable bertanya ke TableModel: berapa baris, berapa kolom, apa judulnya, dan apa isi tiap sel. Data sebenarnya disimpan di model (misalnya `List<Kontak>`).

### 2. Apa yang terjadi jika model lupa memanggil method fire setelah data berubah?

Data di model berubah, tetapi tabel tidak tahu sehingga tidak menggambar ulang. Tampilan tidak sinkron dengan data (lihat Eksperimen 1).

### 3. Perbedaan mnemonic dan accelerator pada menu

Mnemonic dipakai untuk membuka menu dengan Alt + huruf (misalnya Alt+K membuka menu Kontak). Accelerator menjalankan aksi item menu langsung dengan pintasan seperti Ctrl+N, tanpa membuka menu.

### 4. Mengapa dialog tambah dan ubah dibuat modal?

Modal mengunci jendela utama sampai dialog ditutup, sehingga pengguna tidak bisa mengubah data di jendela utama saat mengisi form. `setVisible(true)` juga menunggu dialog ditutup, sehingga `tampilkan()` bisa langsung membaca hasil isian di baris berikutnya (lihat Eksperimen 3).

### 5. Contoh kasus tanpa convertRowIndexToModel menyebabkan data yang salah terhapus

Tabel disaring dengan kata "ah", lalu Ahmad Fauzi (baris tampilan 1) dipilih dan dihapus. Tanpa konversi, program memakai angka 1 sebagai baris model, padahal baris model 1 adalah Budi Santoso. Yang terhapus Budi Santoso, bukan Ahmad Fauzi. Hal yang sama bisa terjadi saat tabel diurutkan.

### 6. Mengapa atribut model harus sudah dibuat sebelum initComponents() dipanggil?

`initComponents()` dipanggil di awal konstruktor dan menjalankan `kontakTable.setModel(model)`. Jika `model` baru dibuat setelahnya, nilainya masih `null` saat `setModel` dijalankan sehingga terjadi error (lihat Eksperimen 6). Dengan menginisialisasi saat deklarasi, `model` sudah ada sebelum konstruktor berjalan.
