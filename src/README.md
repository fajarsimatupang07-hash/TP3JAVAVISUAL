# Character Manager

## Deskripsi Project
Character Manager merupakan aplikasi sederhana berbasis Java Swing yang digunakan untuk mengelola dan menampilkan data karakter game. Aplikasi ini menerapkan konsep Object-Oriented Programming (OOP), Model-View-Controller (MVC), serta penggunaan komponen GUI menggunakan Java Swing.

## Fitur Aplikasi
- Menampilkan daftar karakter game.
- Menampilkan nama, role, level, dan HP karakter.
- Menampilkan warna berbeda berdasarkan role karakter.
- Memberikan tampilan khusus untuk karakter dengan level 5 atau lebih.
- Menampilkan tooltip berisi informasi karakter.
- Menampilkan total karakter dan rata-rata level.

## Struktur Package
- `model` : Menyimpan data dan pengelolaan karakter.
- `view` : Menampilkan antarmuka aplikasi menggunakan Java Swing.
- `AppTheme.java` : Mengatur warna, font, border, dan tema aplikasi.
- `Main.java` : Menjalankan aplikasi dan menyiapkan data karakter.

---

# TP10 – Character Manager Sprint #4

## A. Implementasi Tema

Pada Sprint #4, aplikasi Character Manager mengalami pembaruan tampilan menggunakan class `AppTheme.java`.

Class AppTheme digunakan untuk mengatur seluruh warna, font, dan border agar tampilan aplikasi lebih konsisten dan mudah dikelola.

Warna karakter dibedakan berdasarkan role:
- Warrior: Merah.
- Mage: Biru.
- Archer: Hijau.
- Assassin: Ungu.

Karakter yang memiliki level 5 atau lebih akan ditampilkan menggunakan teks berwarna emas dan tebal.

## B. Perluasan dan Mini-Challenge

Pada bagian ini dilakukan penambahan dan pengembangan fitur aplikasi.

Fitur yang ditambahkan:
1. Karakter dengan level 5 atau lebih mendapatkan teks berwarna emas dan tebal.
2. Penambahan minimal 6 karakter dengan variasi level dan role.
3. Tooltip yang menampilkan informasi tambahan karakter ketika kursor diarahkan ke nama karakter.
4. Border kartu karakter mengikuti warna role masing-masing.

### Screenshot Sebelum (v0.3)

Tambahkan screenshot tampilan aplikasi sebelum pembaruan Sprint #4 di bawah ini.

[image-6.png]

### Screenshot Sesudah (v0.4)

Tambahkan screenshot tampilan aplikasi setelah pembaruan Sprint #4 di bawah ini.

[image-7.png]

## C. Alasan Penggunaan AppTheme

Warna disimpan di dalam `AppTheme` karena warna merupakan bagian dari tampilan antarmuka aplikasi, bukan bagian dari data karakter. Dengan memisahkan warna ke AppTheme, pengaturan tampilan menjadi lebih terstruktur dan mudah diperbarui. Jika ingin mengganti warna karakter, kita cukup mengubah pengaturan pada AppTheme tanpa harus mengubah class Character. Hal ini juga membantu menjaga penerapan konsep MVC agar bagian Model dan View memiliki tanggung jawab masing-masing.

## D. Dua Properti Tambahan

### 1. Tooltip

Tooltip digunakan untuk menampilkan informasi tambahan mengenai karakter ketika pengguna mengarahkan kursor ke nama karakter. Informasi yang ditampilkan meliputi nama, role, deskripsi role, dan HP. Properti ini membantu pengguna memahami informasi karakter tanpa membuat tampilan utama terlalu penuh.

### 2. Border Berdasarkan Role

Border digunakan untuk memberikan pembeda visual pada setiap kartu karakter berdasarkan role. Warrior memiliki border merah, Mage biru, Archer hijau, dan Assassin ungu. Dengan adanya border tersebut, pengguna dapat lebih mudah mengenali jenis karakter melalui tampilannya.

## E. Analisis MVC

Analisis mengenai JavaBeans, getter dan setter, pengaturan komponen Swing, logical font, serta penerapan MVC pada aplikasi Character Manager Sprint #4 dapat dibaca melalui Google Docs berikut:Link Google Docs TP10 Analisis Properti & MVC](https://docs.google.com/document/d/1jwWFHzncyJW6FZEWK7SYih6M9EN95PCkry7SBxZ7ZcI/edit?usp=sharing

