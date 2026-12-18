# Character Manager — TP3 (Java Visual SIH-6406)

## TP12 — Character Manager v0.5

### 1. Deskripsi Project

Character Manager v0.5 merupakan aplikasi berbasis Java Swing yang digunakan untuk menampilkan dan mengelola data karakter. Aplikasi ini menerapkan konsep Object-Oriented Programming (OOP) serta penggunaan berbagai layout manager untuk mengatur tampilan antarmuka. Pada versi ini, aplikasi dikembangkan menggunakan BorderLayout sebagai layout utama, JScrollPane untuk daftar karakter, serta beberapa panel tambahan menggunakan GridLayout, FlowLayout, dan BoxLayout.

### 2. Wireframe Aplikasi

Berikut merupakan gambaran rancangan antarmuka aplikasi Character Manager v0.5.

```text
+--------------------------------------------------+
|              CHARACTER MANAGER v0.5              |
+--------------------------------------------------+
|                    NORTH                         |
|                  Header Panel                    |
+---------------------------+----------------------+
|                           |                      |
|          CENTER           |        EAST          |
|                           |                      |
|      Character List       |   Character Legend   |
|       (JScrollPane)       |   (BoxLayout Y_AXIS) |
|                           |                      |
|                           |                      |
+---------------------------+----------------------+
|                    SOUTH                         |
|                   Status Bar                     |
|                     v0.5                         |
+--------------------------------------------------+
```

Wireframe tersebut menggambarkan pembagian antarmuka menggunakan BorderLayout yang terdiri dari empat wilayah utama, yaitu NORTH, CENTER, EAST, dan SOUTH.

### 3. Screenshot Aplikasi

#### 3.1 Screenshot Tampilan Utama

Screenshot ini memperlihatkan keseluruhan tampilan aplikasi Character Manager v0.5 setelah dijalankan.

![Screenshot Tampilan Utama](tp12-main.png)

#### 3.2 Screenshot Daftar Karakter dan Legenda

Screenshot ini memperlihatkan daftar karakter yang ditempatkan di dalam JScrollPane serta legenda jenis karakter pada bagian EAST.

![Screenshot Daftar Karakter](tp12-character-list.png)

#### 3.3 Screenshot Resize Aplikasi

Screenshot ini memperlihatkan perubahan tampilan aplikasi ketika ukuran jendela diperbesar dan diperkecil.

![Screenshot Resize](tp12-resize.png)

### 4. Tabel Pengamatan Resize

Pengujian resize dilakukan dengan mengubah ukuran jendela aplikasi untuk mengamati perubahan posisi dan ukuran setiap komponen.

| Komponen | Prediksi | Hasil Pengamatan |
|---|---|---|
| Header (NORTH) | Tetap berada di bagian atas | Header tetap berada di bagian atas aplikasi dan lebarnya menyesuaikan ukuran jendela. |
| Daftar Karakter (CENTER) | Mengikuti perubahan ukuran ruang utama | Area daftar karakter ikut melebar ketika jendela diperbesar dan menyempit ketika jendela diperkecil. |
| Legenda (EAST) | Tetap berada di sisi kanan | Panel legenda tetap berada di sebelah kanan daftar karakter dan tersusun secara vertikal. |
| Status Bar (SOUTH) | Tetap berada di bagian bawah | Status bar tetap berada di bagian bawah aplikasi dan menyesuaikan lebar jendela. |
| JScrollPane | Menampilkan scroll ketika konten melebihi area | Scrollbar dapat digunakan untuk melihat daftar karakter ketika jumlah karakter melebihi area yang tersedia. |

#### Kesimpulan Pengamatan Resize

Berdasarkan pengujian perubahan ukuran jendela, aplikasi Character Manager v0.5 dapat menyesuaikan tata letak komponennya. Panel NORTH dan SOUTH tetap berada pada posisi masing-masing, sedangkan panel CENTER menyesuaikan ruang yang tersedia. Panel EAST tetap berada di sebelah kanan dan menampilkan legenda secara vertikal. Penggunaan JScrollPane membantu pengguna melihat seluruh daftar karakter ketika jumlah data melebihi area tampilan. Dengan demikian, penggunaan layout manager membuat tampilan aplikasi lebih fleksibel ketika ukuran jendela berubah.

### 5. Struktur Panel Bersarang

Aplikasi Character Manager v0.5 menggunakan BorderLayout sebagai layout utama yang membagi tampilan menjadi beberapa wilayah, yaitu NORTH, CENTER, EAST, dan SOUTH. Pada bagian CENTER, daftar karakter ditempatkan di dalam JScrollPane agar pengguna tetap dapat melihat data ketika jumlah karakter bertambah. Bagian EAST menggunakan panel legenda dengan BoxLayout Y_AXIS sehingga informasi jenis karakter tersusun secara vertikal dan rapi. Selain itu, aplikasi menggunakan panel tambahan dengan GridLayout dan FlowLayout untuk mengatur komponen tertentu agar susunan antarmuka lebih terstruktur.

### 6. Alasan Pemilihan Layout

Layout manager dipilih berdasarkan kebutuhan dan fungsi masing-masing komponen dalam aplikasi.

**a. BorderLayout**

BorderLayout digunakan sebagai layout utama karena mampu membagi tampilan menjadi beberapa wilayah, yaitu NORTH, CENTER, EAST, dan SOUTH. Dengan pembagian tersebut, komponen aplikasi dapat ditempatkan secara terstruktur.

**b. BoxLayout Y_AXIS**

BoxLayout dengan orientasi Y_AXIS digunakan pada panel legenda agar daftar jenis karakter tersusun secara vertikal. Penggunaan strut dan glue membantu mengatur jarak antarkomponen agar tampilan lebih rapi.

**c. GridLayout**

GridLayout digunakan pada panel tambahan untuk menyusun komponen dalam bentuk baris dan kolom sehingga susunannya lebih teratur.

**d. FlowLayout**

FlowLayout digunakan pada panel tambahan agar komponen dapat disusun secara berurutan sesuai ruang yang tersedia.

**e. Layout yang Ditolak**

Layout absolut menggunakan `setLayout(null)` tidak digunakan karena mengharuskan pengaturan posisi dan ukuran setiap komponen secara manual. Cara tersebut kurang fleksibel ketika ukuran jendela berubah. Oleh karena itu, layout manager lebih sesuai digunakan karena dapat membantu mengatur posisi dan ukuran komponen secara otomatis.

### 7. Link Google Docs — Bagian D

Dokumentasi analisis dan pembahasan Bagian D untuk TP12 dapat diakses melalui tautan berikut.

**Google Docs Bagian D:**

[[Masukkan link Google Docs TP12 di sini](https://docs.google.com/document/d/1aSLAwPE3TZgDM0YRAJNUbVUi2udqK9S4OKQcfDByAmI/edit?usp=sharing)]

### 8. Identitas Mahasiswa

- **Nama:** Royson Fajar Simatupang
- **NIM:** 253303621268
- **Mata Kuliah:** Pemrograman 3 (Java Visual)
- **Kode Kelas:** SIH-6406
- **Project:** Character Manager v0.5
- **Tugas:** TP12

---

**Penutup**

Melalui pengembangan Character Manager v0.5, penggunaan berbagai layout manager pada Java Swing dapat diterapkan untuk menghasilkan antarmuka yang lebih terstruktur dan fleksibel. Penggunaan BorderLayout, BoxLayout, GridLayout, FlowLayout, serta JScrollPane membantu mengatur komponen aplikasi sesuai fungsi masing-masing. Pengujian resize juga memberikan pemahaman mengenai bagaimana komponen antarmuka menyesuaikan perubahan ukuran jendela aplikasi.
