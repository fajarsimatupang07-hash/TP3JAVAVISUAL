# Character Manager – Sprint #6

## Deskripsi Project

Character Manager merupakan aplikasi berbasis Java Swing untuk mengelola data karakter game. Pada Sprint #6, aplikasi dikembangkan dengan menambahkan fitur form input karakter, validasi data, serta penerapan validasi pada lapisan View dan Model.

## Fitur Aplikasi

- Menampilkan daftar karakter.
- Menambahkan karakter melalui form input.
- Memilih role menggunakan JComboBox.
- Mengatur level menggunakan JSpinner (1–99).
- Memvalidasi nama karakter.
- Mencegah nama karakter duplikat.
- Membatasi level Mage maksimal 60.
- Membatasi jumlah karakter maksimal 20.
- Menampilkan pesan kesalahan secara langsung pada form.
- Memperbarui daftar karakter secara otomatis.
- Menampilkan total karakter dan rata-rata level.

## Struktur Package

**Package Model**
- Character.java
- CharacterManager.java
- CharacterType.java

**Package View**
- AppTheme.java
- CharacterFormPanel.java
- MainWindow.java

**Main.java**
- Menyiapkan data awal dan menjalankan aplikasi.

---

# TP14 – Character Manager Sprint #6

## A. Form Input dan Validasi

Pada Sprint #6, aplikasi Character Manager mendapatkan fitur form input untuk menambahkan karakter baru.

Komponen yang digunakan:
1. JTextField untuk memasukkan nama karakter.
2. JComboBox<CharacterType> untuk memilih role karakter.
3. JSpinner untuk menentukan level karakter dari 1 sampai 99.

Validasi nama dilakukan secara berurutan, yaitu kelengkapan, panjang nama, format nama, dan keunikan nama. Input dibersihkan menggunakan trim() sebelum diproses. Nilai spinner dibaca setelah commitEdit() agar nilai yang sedang diketik diterapkan terlebih dahulu.

Jika terjadi kesalahan, aplikasi menampilkan pesan secara langsung pada form, memberikan border merah pada field yang bermasalah, dan mengembalikan fokus ke komponen tersebut.

## B. Mini-Challenge dan Aturan Tambahan

### 1. Aturan Mage

Karakter dengan role MAGE tidak diperbolehkan memiliki level lebih dari 60. Aturan ini ditempatkan pada Model melalui constructor dan setter agar tetap berlaku meskipun data dibuat tanpa melalui form.

### 2. Aturan Nama

Nama karakter tidak boleh menggunakan spasi ganda. Aturan ini diperiksa pada View agar pengguna langsung mendapatkan informasi ketika format nama tidak sesuai.

### 3. Batas Jumlah Karakter

Jumlah karakter maksimal adalah 20. Aturan ini ditempatkan pada CharacterManager sebagai bagian dari pengelolaan data.

## C. Screenshot Pengujian

### 1. Error Nama Kosong

Masukkan nama kosong kemudian tekan tombol Tambah Karakter.

[![alt text](<Screenshot 2026-12-01 154553.png>)]

### 2. Error Nama Duplikat

Masukkan nama karakter yang sudah tersedia dalam daftar.

![alt text](<Screenshot 2026-12-01 154647.png>)

### 3. Berhasil Menambahkan Karakter

Masukkan nama karakter baru, pilih role, dan tentukan level yang valid.

![alt text](<Screenshot 2026-12-01 154647-1.png>)

## D. Tabel Pengujian

| No. | Input | Hasil yang Diharapkan | Hasil Nyata | Lapisan |
|---|---|---|---|---|
| 1 | Nama kosong | Ditolak | Isi setelah pengujian | View |
| 2 | Nama satu huruf | Ditolak | Isi setelah pengujian | View |
| 3 | Nama berupa angka | Ditolak | Isi setelah pengujian | View |
| 4 | Nama duplikat | Ditolak | Isi setelah pengujian | View |
| 5 | Mage level 70 | Ditolak | Isi setelah pengujian | Model |
| 6 | Warrior level 99 | Diterima | Isi setelah pengujian | Model |
| 7 | Nama dengan spasi ganda | Ditolak | Isi setelah pengujian | View |
| 8 | Menambahkan karakter ke-21 | Ditolak | Isi setelah pengujian | Model |

**Catatan Pengujian:**

Hasil nyata diisi berdasarkan pengujian langsung pada aplikasi. Jika hasil berbeda dari yang diharapkan, lakukan pemeriksaan kembali pada kode validasi dan dokumentasikan tindakan perbaikannya.

## E. Kompromi Sementara

Pada Sprint #6, aplikasi masih menggunakan ActionListener sederhana untuk menangani proses penambahan karakter. Ketika tombol ditekan, form melakukan validasi dan memanggil CharacterManager secara langsung. Pendekatan ini dipilih karena alur aplikasi masih sederhana dan mudah dipahami. Pada pengembangan berikutnya, proses tersebut dapat dipindahkan ke Controller agar tanggung jawab View, Model, dan Controller menjadi lebih terpisah.

## F. Analisis MVC

Analisis mengenai pemilihan komponen input, validasi format dan makna, validasi dua lapis, penanganan exception, serta penerapan MVC dapat dibaca melalui Google Docs berikut.

**Link Google Docs:**

https://docs.google.com/document/d/11HGHJwQti_jYGIr4xuTsfsoSqHzXrm702cHNH1I47JM/edit?usp=sharing

---

## Kesimpulan

Melalui Sprint #6, aplikasi Character Manager mengalami pengembangan pada fitur input dan validasi. Penggunaan JTextField, JComboBox, dan JSpinner membantu pengguna memasukkan data dengan lebih terstruktur. Validasi pada View memberikan umpan balik langsung, sedangkan validasi Model menjaga agar aturan aplikasi tetap berlaku meskipun data berasal dari luar form.

Dengan pengembangan ini, aplikasi menjadi lebih aman terhadap input yang tidak sesuai dan memiliki struktur kode yang lebih terorganisasi.

**Versi:** 0.6  
**Sprint:** #6  
**Tugas:** TP14  
**Bahasa Pemrograman:** Java  
**Framework GUI:** Java Swing