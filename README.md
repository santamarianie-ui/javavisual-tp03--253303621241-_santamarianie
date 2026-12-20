# Character Manager â€” TP03

## Deskripsi Proyek

Character Manager merupakan aplikasi sederhana berbasis Java untuk membuat dan mengelola data karakter. Proyek ini dibuat untuk memenuhi tugas TP03 mata kuliah Java Visual SIH-6406 di Universitas Prima Indonesia.

## Identitas Mahasiswa

- Nama: Santa Mariani Elisabeth Simangunsong
- NIM: 253303621241
- Program Studi: Sistem Informasi
- Mata Kuliah: Java Visual SIH-6406

## Fitur Program

1. Membuat objek karakter menggunakan constructor.
2. Menggunakan enum CharacterType.
3. Mengelola atribut nama, tipe, level, HP, dan attack power.
4. Menggunakan getter dan setter.
5. Menggunakan toString() untuk menampilkan informasi karakter.
6. Menggunakan isAlive() untuk memeriksa kondisi karakter.
7. Menggunakan setMana() dengan validasi nilai mana.

## Struktur Proyek

```text
PROJECT CHARACTER MANAGER/
â”œâ”€â”€ src/
â”‚   â””â”€â”€ com/
â”‚       â””â”€â”€ unpri/
â”‚           â””â”€â”€ charactermanager/
â”‚               â”œâ”€â”€ model/
â”‚               â”‚   â”œâ”€â”€ Character.java
â”‚               â”‚   â””â”€â”€ CharacterType.java
â”‚               â””â”€â”€ Main.java
â”œâ”€â”€ output-terminalTP3.png
â””â”€â”€ README.md
```

## Screenshot Output Program

![Output Terminal TP03](output-terminalTP3.png)

## Dokumentasi Google Docs

[Klik di sini untuk membuka dokumentasi TP03](https://1drv.ms/w/c/251df1b2271152b7/IQDOIzRPL0X9RJSt5G3MWP8qAX0iatopkNdcXdhgxL9yHEo?e=0T0GFn)

## Kesimpulan

Melalui tugas ini, saya mempelajari penerapan konsep Object-Oriented Programming dalam Java, meliputi class, object, constructor, enum, encapsulation, getter, setter, dan validasi input.

# Character Manager â€” TP05  AP6

## Deskripsi Proyek

Character Manager merupakan aplikasi berbasis Java yang digunakan untuk mengelola data karakter. Proyek ini dibuat untuk memenuhi tugas AP6 mata kuliah Java Visual SIH-6406, Program Studi Sistem Informasi, Universitas Prima Indonesia.

Tugas ini mengimplementasikan konsep Object-Oriented Programming (OOP), pengelolaan koleksi objek menggunakan ArrayList, encapsulation, reference, serta analisis perilaku program.

## Identitas Mahasiswa

- **Nama:** Santa Mariani Elisabeth Simangunsong
- **NIM:** 253303621241
- **Program Studi:** Sistem Informasi
- **Mata Kuliah:** Java Visual SIH-6406
- **Tugas:** AP6

## Struktur Proyek

Sesuaikan struktur berikut dengan folder proyek yang sebenarnya.

```text
Character Manager/
â”œâ”€â”€ src/
â”‚   â””â”€â”€ com/
â”‚       â””â”€â”€ unpri/
â”‚           â””â”€â”€ charactermanager/
â”‚               â”œâ”€â”€ model/
â”‚               â”‚   â”œâ”€â”€ Character.java
â”‚               â”‚   â”œâ”€â”€ CharacterType.java
â”‚               â”‚   â””â”€â”€ CharacterManager.java
â”‚               â””â”€â”€ Main.java
â”œâ”€â”€ output-AP6.png
â””â”€â”€ README.md
```

## Bagian A â€” Implementasi Core

Implementasi utama terdiri dari beberapa method berikut:

1. `equals()` membandingkan objek Character berdasarkan nama.
2. `addCharacter()` menambahkan karakter dan menolak nama duplikat.
3. `findByName()` mencari karakter berdasarkan nama.
4. `removeCharacter()` menghapus karakter berdasarkan nama.
5. `getTotalCharacters()` menghitung jumlah karakter.
6. `getAllCharacters()` mengembalikan salinan ArrayList agar daftar internal tidak dapat dimodifikasi secara langsung.

Penggunaan `equals()` memungkinkan sistem mengenali dua objek dengan nama yang sama sebagai karakter yang dianggap sama untuk kebutuhan pengecekan duplikat.

## Bagian B â€” Mini-Challenge

Dua method tambahan yang diimplementasikan:

- `getAverageLevel()` menghitung rata-rata level seluruh karakter. Jika daftar kosong, method mengembalikan nilai 0 agar tidak terjadi pembagian dengan nol.
- `findByType(CharacterType type)` mencari dan mengembalikan ArrayList berisi karakter yang memiliki tipe sesuai parameter.

Kedua method diuji melalui `Main.java` untuk memperlihatkan hasil penghitungan rata-rata level dan pencarian berdasarkan tipe karakter.

## Bagian C â€” Fitur Analitik Rancangan Sendiri

### Method countByType()

Saya menambahkan method `countByType(CharacterType type)` pada class `CharacterManager`.

Method ini digunakan untuk menghitung jumlah karakter berdasarkan tipe tertentu, seperti WARRIOR, MAGE, ARCHER, dan HEALER.

Saya memilih fitur ini karena pengguna dapat mengetahui komposisi karakter berdasarkan kategorinya tanpa menghitung satu per satu secara manual.

Method ini juga menerapkan prinsip encapsulation karena hanya mengembalikan hasil berupa angka dan tidak mengekspos ArrayList internal. Dengan demikian, struktur data yang dikelola oleh CharacterManager tetap terlindungi.

## Pengujian Program

Pengujian dilakukan melalui `Main.java`, meliputi:

1. Menambahkan beberapa karakter.
2. Mencoba menambahkan karakter dengan nama duplikat.
3. Mencari karakter berdasarkan nama.
4. Menghitung jumlah karakter.
5. Menguji salinan ArrayList dengan mengosongkan list hasil salinan.
6. Menghitung rata-rata level.
7. Mencari karakter berdasarkan tipe.
8. Menghitung jumlah karakter berdasarkan tipe.
9. Menghapus karakter.
10. Menguji rata-rata level ketika daftar karakter kosong.

## Screenshot Hasil Program

![Output Program AP6](output-AP6.png)

*Ganti nama gambar jika screenshot yang digunakan memiliki nama file berbeda.*

## Bagian D â€” Dokumentasi Analisis Reference dan Rancangan

Dokumentasi analisis minimal 500 kata yang membahas reference, primitive value, static variable, equals(), dan risiko pengembalian ArrayList asli dapat dibaca melalui Google Docs berikut:

**[Buka Dokumentasi Analisis AP6](https://1drv.ms/w/c/251df1b2271152b7/IQCC9eXdnZzNTpthjK4rfdtdAey2ET7hRoo_OO944kTWW3w?e=bNPHt9)**

Dokumen dibagikan dengan akses **Siapa saja yang memiliki link â€” Pelihat**.

## Kesimpulan

Melalui tugas AP6, saya mempelajari cara mengelola kumpulan objek menggunakan ArrayList, menerapkan equals() untuk membandingkan objek, menjaga encapsulation, serta memahami perbedaan antara reference dan object. Saya juga mengembangkan fitur analitik sendiri melalui method countByType() untuk menambah kemampuan pengelolaan karakter.

# Character Manager Sprint 3 â€“ GUI DAN MVC (JAVA SWING)

## A. Implementasi MainWindow

Pada tugas ini, aplikasi Character Manager dikembangkan dari program berbasis console menjadi aplikasi GUI menggunakan Java Swing.

Implementasi terdiri dari:
- `Main.java` sebagai titik awal program.
- `CharacterManager.java` sebagai pengelola kumpulan data karakter.
- `MainWindow.java` sebagai tampilan utama aplikasi yang menggunakan `JFrame`.

MainWindow berada di package `com.unpri.charactermanager.view` dan menggunakan inheritance dengan memperluas class `JFrame`.

Data karakter ditampilkan secara dinamis menggunakan perulangan berdasarkan data yang diperoleh dari CharacterManager, bukan dengan membuat JLabel secara manual untuk setiap karakter.

GUI dijalankan menggunakan `SwingUtilities.invokeLater()` agar pembuatan komponen Swing dilakukan melalui Event Dispatch Thread.

## B. Perluasan Data dan Mini-Challenge

Aplikasi menggunakan delapan karakter, yaitu:

| No. | Nama | Tipe | Level |
|---|---|---|---:|
| 1 | Arjuna | WARRIOR | 5 |
| 2 | Merlin | MAGE | 3 |
| 3 | Athena | ARCHER | 4 |
| 4 | Leon | WARRIOR | 8 |
| 5 | Luna | HEALER | 5 |
| 6 | Raka | MAGE | 5 |
| 7 | Freya | HEALER | 6 |
| 8 | Orion | ARCHER | 4 â†’ 6 |

### Karakter Baru dan Alasan Pemilihan

- **Leon â€“ WARRIOR, Level 8:** ditambahkan sebagai karakter petarung dengan level tinggi.
- **Luna â€“ HEALER, Level 5:** ditambahkan sebagai karakter pendukung dengan level menengah.
- **Raka â€“ MAGE, Level 5:** ditambahkan untuk menambah variasi karakter penyihir.
- **Freya â€“ HEALER, Level 6:** ditambahkan sebagai karakter pendukung dengan level lebih tinggi.
- **Orion â€“ ARCHER, Level 4:** ditambahkan sebagai karakter pemanah. Levelnya kemudian diubah menjadi 6 untuk pengujian perubahan statistik.

### Pengujian Rata-rata Level

**Sebelum perubahan:**
- Jumlah karakter: 8
- Total level: 40
- Rata-rata level: 5.00

**Sesudah perubahan:**
- Jumlah karakter: 8
- Total level: 42
- Rata-rata level: 5.25

Perubahan dilakukan dengan menaikkan level Orion dari 4 menjadi 6. Nilai rata-rata dihitung otomatis menggunakan metode `getAverageLevel()` pada CharacterManager.

### Screenshot Sebelum Perubahan

![Screenshot sebelum perubahan - rata-rata 5.00](screenshot sebelumTP08.png)

### Screenshot Sesudah Perubahan

![Screenshot sesudah perubahan - rata-rata 5.25](screenshot sesudahTP08.png)

## C. Aliran Data dan Konsep MVC

`Main.java` membuat objek karakter dan memasukkannya ke dalam `CharacterManager`. `CharacterManager` berperan sebagai pengelola data karakter dan menyediakan daftar karakter serta statistik yang dibutuhkan aplikasi. `MainWindow.java` menerima objek CharacterManager melalui constructor, kemudian mengambil data dan menampilkannya secara dinamis menggunakan perulangan. Alur ini menerapkan pemisahan Model dan View dalam pendekatan MVC sederhana, meskipun pengambilan data pada implementasi ini belum dimediasi oleh class Controller terpisah.

## D. Dokumentasi Analisis GUI dan MVC

Dokumen analisis konseptual TP8:

**[Buka Google Docs â€“ Analisis GUI dan MVC TP8](https://1drv.ms/w/c/251df1b2271152b7/IQDomeX7PMiESIK6f-oBvQmGAUg8kMyukQFxZFaOk1m-GmE?e=LI1h4o)**

Dokumen membahas:
1. Perbedaan program sekuensial dan event-driven.
2. Fungsi SwingUtilities.invokeLater().
3. Kesalahan dan perbaikan kode JFrame.
4. Relasi is-a dan has-a.
5. Penempatan proses pengambilan data berdasarkan prinsip MVC.

## Kesimpulan

Melalui TP8, aplikasi Character Manager berhasil dikembangkan menggunakan Java Swing. Aplikasi dapat menampilkan data karakter secara dinamis dan menghitung rata-rata level berdasarkan data yang dikelola CharacterManager. Pengujian dilakukan dengan membandingkan rata-rata level sebelum perubahan sebesar 5.00 dan sesudah perubahan sebesar 5.25.


# Character Manager 4 - TP10 (AP13)
 
## Identitas
- Nama: Santa Mariani Elisabeth Simangunsong
- NIM: 253303621241
- Program Studi: Sistem Informasi
- Mata Kuliah: Java Visual
- Dosen Pengampu: Pak Evta

## Deskripsi Project

Character Manager merupakan aplikasi berbasis Java Swing yang digunakan untuk menampilkan dan mengelola informasi karakter. Pada TP10, aplikasi dikembangkan dengan menerapkan pemisahan tampilan menggunakan AppTheme agar pengaturan warna, font, dan border lebih terorganisasi.

Pengembangan ini juga menerapkan konsep pemrograman berorientasi objek serta pemisahan tanggung jawab antara Model dan View.

## Teknologi yang Digunakan
- Java
- Java Swing
- Visual Studio Code
- Git dan GitHub

## Struktur Project

```text
src/
â””â”€â”€ com/
    â””â”€â”€ unpri/
        â””â”€â”€ charactermanager/
            â”œâ”€â”€ Main.java
            â”œâ”€â”€ model/
            â”‚   â”œâ”€â”€ Character.java
            â”‚   â”œâ”€â”€ CharacterManager.java
            â”‚   â””â”€â”€ CharacterType.java
            â””â”€â”€ view/
                â”œâ”€â”€ AppTheme.java
                â””â”€â”€ MainWindow.java
```

## Implementasi TP10

### A. AppTheme

AppTheme.java dibuat di dalam package view untuk memusatkan pengaturan tampilan aplikasi.

Implementasi AppTheme meliputi:
- Konstanta warna untuk background, teks, dan setiap role karakter.
- Konstanta font untuk judul, teks normal, teks penekanan, dan teks kecil.
- Pengaturan border untuk header, panel, footer, scroll pane, dan kartu karakter.
- Metode `colorFor()` untuk menentukan warna kartu berdasarkan role.
- Metode `borderFor()` untuk menentukan border berdasarkan role.

Dengan pemisahan ini, MainWindow tidak perlu membuat pengaturan warna dan font secara langsung.

### B. Pengembangan MainWindow v0.4

MainWindow dikembangkan menggunakan AppTheme sebagai sumber pengaturan tampilan.

Implementasi meliputi:
- Menampilkan daftar karakter menggunakan Java Swing.
- Memberikan warna kartu berdasarkan role karakter.
- Menggunakan `setOpaque(true)` agar background kartu terlihat.
- Menggunakan font dan border dari AppTheme.
- Menggunakan `pack()` untuk menyesuaikan ukuran jendela dengan komponen.
- Menampilkan informasi karakter melalui tooltip.

### C. Mini-Challenge: Level Tinggi

Karakter dengan level minimal 5 mendapatkan tampilan khusus berupa warna emas dan font bold.

Batas level disimpan sebagai konstanta bernama `HIGH_LEVEL_THRESHOLD` di AppTheme, sehingga angka batas tidak ditulis berulang kali secara langsung di MainWindow.

### D. Dua Properti Tambahan

**1. Tooltip informasi HP dan ATK**

Setiap kartu karakter memiliki tooltip yang menampilkan informasi HP dan ATK ketika pengguna mengarahkan kursor ke kartu.

Alasan: Pengguna dapat melihat informasi tambahan tanpa membuat tampilan utama terlalu penuh.

**2. Border berdasarkan role karakter**

Setiap role memiliki warna border yang berbeda.

Alasan: Perbedaan border membantu pengguna mengenali kategori karakter dengan lebih mudah.

## Data Karakter

Aplikasi menggunakan delapan karakter dengan variasi role dan level.

| No. | Nama | Role | Level |
|---|---|---|---:|
| 1 | Arjuna | WARRIOR | 5 |
| 2 | Merlin | MAGE | 3 |
| 3 | Athena | ARCHER | 4 |
| 4 | Leon | WARRIOR | 8 |
| 5 | Luna | HEALER | 5 |
| 6 | Raka | MAGE | 5 |
| 7 | Freya | HEALER | 6 |
| 8 | Orion | ARCHER | 6 |

## Screenshot Aplikasi

### Sebelum Perubahan - MainWindow v0.3

Screenshot berikut menunjukkan tampilan aplikasi sebelum penerapan AppTheme dan fitur tambahan TP10.

![Screenshot Sebelum TP10](screenshot-sebelumTP10.png)

### Sesudah Perubahan - MainWindow v0.4

Screenshot berikut menunjukkan tampilan aplikasi setelah penerapan AppTheme, warna berdasarkan role, border, tooltip, dan penekanan visual untuk karakter dengan level minimal 5.

![Screenshot Sesudah TP10](screenshot-sesudahTP10.png)

## Analisis Konseptual

Pengaturan warna, font, dan border sebaiknya diletakkan di AppTheme karena semuanya merupakan bagian dari tanggung jawab tampilan (View). Character sebagai Model bertugas menyimpan dan mengelola informasi karakter seperti nama, role, dan level, bukan menentukan bagaimana karakter tersebut harus ditampilkan.

Jika pengaturan tampilan dimasukkan ke dalam Character, akan terjadi ketergantungan antara Model dan komponen antarmuka. Akibatnya, perubahan desain dapat memengaruhi kelas Model dan membuat kode lebih sulit dirawat. Selain itu, penggunaan Model untuk berbagai jenis tampilan menjadi kurang fleksibel karena aturan visual tercampur dengan data bisnis.

Dengan menggunakan AppTheme, pengaturan tampilan dapat digunakan kembali dan diubah secara terpusat tanpa harus mengubah Character.

## Kesimpulan

Melalui TP10, saya memahami pentingnya pemisahan tanggung jawab antara Model dan View dalam pengembangan aplikasi Java Swing. Penggunaan AppTheme membuat pengaturan warna, font, dan border lebih terstruktur. Selain itu, penggunaan konstanta, tooltip, border berdasarkan role, serta `pack()` membantu menghasilkan aplikasi yang lebih konsisten dan mudah dikembangkan.

## Analisis Konseptual - Bagian D

Dokumen analisis TP10:

**Google Docs:** [AnalisakonseptualTP10](https://1drv.ms/w/c/251df1b2271152b7/IQCFOvzJMssEQY9wVb61MHpGAUGGpOqxPtRRH5LmwujDa30?e=WfMdr0)

Pastikan dokumen berisi analisis minimal 500 kata dan dapat diakses oleh siapa saja yang memiliki link dengan izin Viewer (Pelihat).


# Character Manager Sprint 5 â€“ TP12 (AP16)
## Sprint #5: Layout, UI Responsif & Analisis MVC

### Identitas Mahasiswa
- Nama: Santa Mariani Elisabeth Simangunsong
- NIM: 253303621241
- Program Studi: Sistem Informasi
- Mata Kuliah: Java Visual
- Dosen Pengampu: Pak Evta

---

## 1. Deskripsi Project

Character Manager merupakan aplikasi desktop berbasis Java Swing yang digunakan untuk menampilkan informasi karakter berdasarkan nama, role, dan level.

Pada TP12, aplikasi dikembangkan menjadi MainWindow v0.5 dengan menerapkan BorderLayout, JScrollPane, BoxLayout, dan GridLayout. Pengembangan ini bertujuan membuat tampilan aplikasi lebih terstruktur serta tetap rapi ketika ukuran jendela diperbesar atau diperkecil.

Aplikasi juga menerapkan pemisahan tanggung jawab antara Model dan View agar pengelolaan data karakter tidak tercampur dengan pengaturan tampilan.

## 2. Teknologi yang Digunakan

- Java
- Java Swing
- Visual Studio Code
- Git dan GitHub
- Java AWT Layout Manager

## 3. Struktur Project

```text
src/
â””â”€â”€ com/
    â””â”€â”€ unpri/
        â””â”€â”€ charactermanager/
            â”œâ”€â”€ Main.java
            â”œâ”€â”€ model/
            â”‚   â”œâ”€â”€ Character.java
            â”‚   â”œâ”€â”€ CharacterManager.java
            â”‚   â””â”€â”€ CharacterType.java
            â””â”€â”€ view/
                â”œâ”€â”€ AppTheme.java
                â””â”€â”€ MainWindow.java
```

## 4. Implementasi TP12

### A. BorderLayout pada MainWindow v0.5

MainWindow menggunakan BorderLayout dengan empat wilayah utama:

| Wilayah | Komponen | Fungsi |
|---|---|---|
| NORTH | Header dan statistik | Menampilkan judul serta informasi statistik |
| CENTER | JScrollPane | Menampilkan daftar kartu karakter |
| EAST | Panel legenda | Menampilkan kategori role karakter |
| SOUTH | Status bar | Menampilkan informasi status dan versi aplikasi |

Penggunaan BorderLayout membantu membagi tampilan menjadi beberapa wilayah sehingga setiap bagian mempunyai fungsi yang jelas.

### B. Daftar Karakter dan JScrollPane

Daftar karakter ditempatkan pada JPanel yang menggunakan BoxLayout dengan orientasi Y_AXIS. Setiap kartu karakter ditambahkan ke panel tersebut secara vertikal.

Panel daftar kemudian ditempatkan pada bagian NORTH dari panel pembungkus yang menggunakan BorderLayout. Panel pembungkus tersebut dimasukkan ke dalam JScrollPane.

Penggunaan JScrollPane memungkinkan pengguna melihat seluruh daftar karakter meskipun ukuran jendela terbatas. Selain itu, setPreferredSize digunakan untuk menentukan ukuran awal area scroll.

### C. Legenda Role dengan BoxLayout

Panel legenda menggunakan BoxLayout dengan orientasi Y_AXIS agar setiap role tersusun secara vertikal.

Legenda dibuat menggunakan perulangan CharacterType.values(), sehingga seluruh kategori role yang tersedia pada enum dapat ditampilkan secara otomatis.

Komponen Box.createVerticalStrut() digunakan untuk memberikan jarak antaritem, sedangkan Box.createVerticalGlue() digunakan untuk mengisi ruang kosong.

### D. Status Bar

Status bar ditempatkan pada wilayah SOUTH menggunakan BorderLayout.

- Bagian kiri menampilkan informasi status aplikasi.
- Bagian kanan menampilkan versi aplikasi, yaitu v0.5.

Penggunaan BorderLayout memudahkan pemisahan informasi di sisi kiri dan kanan.

## 5. Panel Tambahan

Pada TP12, saya menambahkan panel statistik menggunakan GridLayout(2, 2).

Panel tersebut menampilkan empat informasi:
1. Total karakter.
2. Rata-rata level.
3. Jumlah karakter dengan level tinggi.
4. Jumlah role.

Saya memilih GridLayout karena empat informasi statistik membutuhkan pembagian ruang yang sama dalam dua baris dan dua kolom. Dengan susunan tersebut, informasi lebih mudah dibaca dan terlihat teratur.

Layout yang tidak saya pilih adalah FlowLayout karena susunan komponennya mengikuti aliran horizontal dan dapat berpindah baris ketika ruang tersedia berubah. Untuk panel statistik ini, saya membutuhkan susunan yang tetap dan konsisten.

## 6. Data Karakter

Aplikasi menggunakan delapan karakter dengan variasi role dan level.

| No. | Nama | Role | Level |
|---|---|---|---:|
| 1 | Arjuna | WARRIOR | 5 |
| 2 | Merlin | MAGE | 3 |
| 3 | Athena | ARCHER | 4 |
| 4 | Leon | WARRIOR | 8 |
| 5 | Luna | HEALER | 5 |
| 6 | Raka | MAGE | 5 |
| 7 | Freya | HEALER | 6 |
| 8 | Orion | ARCHER | 6 |

Total level: 42

Rata-rata level:

42 / 8 = 5,25

## 7. Wireframe Aplikasi

Wireframe berikut menggambarkan susunan komponen MainWindow v0.5.

```text
+------------------------------------------------------+
|                    NORTH                             |
|                 CHARACTER MANAGER                    |
|------------------------------------------------------|
| Total Karakter | Rata-rata Level                     |
| Level Tinggi   | Jumlah Role                         |
+--------------------------------------+---------------+
|                                      |               |
|              CENTER                  |     EAST      |
|                                      |               |
|          DAFTAR KARAKTER             |    LEGENDA    |
|                                      |               |
|          +------------------+        |   WARRIOR     |
|          | Arjuna - Lv. 5   |        |   MAGE        |
|          +------------------+        |   ARCHER      |
|          | Merlin - Lv. 3   |        |   HEALER      |
|          +------------------+        |               |
|          | Athena - Lv. 4   |        |               |
|          +------------------+        |               |
|          | Karakter lain    |        |               |
|          +------------------+        |               |
|                                      |               |
|             SCROLL PANE              |               |
+--------------------------------------+---------------+
| Status aplikasi                  v0.5                |
|                     SOUTH                            |
+------------------------------------------------------+
```

## 8. Screenshot Pengujian Responsivitas

### A. Ukuran Awal

Screenshot menunjukkan tampilan aplikasi ketika pertama kali dijalankan dengan ukuran jendela awal.

![Ukuran Awal](screenshot/ukuran-awal.png)

### B. Jendela Dilebarkan

Screenshot menunjukkan perubahan tampilan ketika jendela diperbesar. Daftar karakter dan wilayah lainnya menyesuaikan ruang yang tersedia.

![Jendela Dilebarkan](screenshot/jendela-dilebarkan.png)

### C. Jendela Dikecilkan

Screenshot menunjukkan tampilan ketika ukuran jendela diperkecil. JScrollPane digunakan agar daftar karakter tetap dapat diakses melalui scrollbar.

![Jendela Dikecilkan](screenshot/jendela-dikecilkan.png)

## 9. Tabel Pengamatan Resize

| Kondisi | Prediksi | Hasil Pengamatan |
|---|---|---|
| Ukuran awal | Seluruh wilayah terlihat sesuai ukuran awal | Isi aplikasi tampil sesuai susunan layout |
| Jendela dilebarkan | Area CENTER memperoleh ruang lebih besar | Daftar karakter menyesuaikan ruang yang tersedia |
| Jendela dikecilkan | Area daftar menjadi lebih terbatas dan scrollbar digunakan | Daftar karakter tetap dapat diakses melalui scrollbar |

## 10. Struktur Panel Bersarang

Struktur tampilan aplikasi dimulai dari MainWindow yang memiliki mainPanel dengan BorderLayout. Pada wilayah NORTH terdapat header dan panel statistik yang menggunakan GridLayout. Wilayah CENTER berisi JScrollPane yang membungkus panel daftar karakter, sedangkan panel daftar menggunakan BoxLayout untuk menyusun kartu secara vertikal. Wilayah EAST berisi legenda dengan BoxLayout Y_AXIS dan wilayah SOUTH berisi status bar dengan BorderLayout.

Struktur panel bersarang ini membuat setiap bagian aplikasi memiliki tanggung jawab tampilan yang terpisah sehingga lebih mudah diatur dan dikembangkan.

## 11. Pemisahan Model dan View

Seluruh kode yang berhubungan dengan layout dan tampilan ditempatkan pada package view. Sementara itu, package model tetap bertanggung jawab terhadap pengelolaan data karakter.

Sebagai contoh, jika pada pengembangan berikutnya daftar karakter ingin ditampilkan menggunakan JTable Ð²Ð¼ÐµÑÑ‚Ð¾ kumpulan JLabel, perubahan dapat dilakukan pada bagian View tanpa harus mengubah kelas Character dan CharacterManager selama metode akses data yang digunakan tetap sesuai.

Ketika komponen ditambahkan setelah jendela ditampilkan, revalidate() digunakan agar layout dihitung ulang, sedangkan repaint() digunakan untuk menggambar ulang tampilan agar perubahan terlihat pada layar.

## 12. Kesimpulan

Melalui TP12, saya memahami penggunaan berbagai Layout Manager dalam pengembangan aplikasi Java Swing. BorderLayout membantu membagi wilayah utama aplikasi, BoxLayout digunakan untuk menyusun daftar karakter dan legenda secara vertikal, sedangkan GridLayout digunakan untuk panel statistik.

Penggunaan JScrollPane membantu menjaga agar seluruh daftar karakter tetap dapat diakses ketika ukuran jendela berubah. Saya juga memahami pentingnya pemisahan Model dan View agar pengembangan tampilan tidak memengaruhi pengelolaan data karakter.

## 13. Analisis Konseptual â€“ Bagian D

Dokumen analisis TP12 membahas penggunaan Layout Manager, perilaku BorderLayout, perbandingan GridLayout dan BoxLayout, pemisahan Model dan View, serta fungsi revalidate() dan repaint().

**Google Docs:** [Analisis Konseptual TP12](https://1drv.ms/w/c/251df1b2271152b7/IQCOfKQ78xtuRYq8kcwh4ExlAcLfAHPzwWQOznSiiwf0_mw?e=qzxEG0)

# Character Manager — TP14

## Deskripsi Proyek

Character Manager merupakan aplikasi desktop berbasis Java Swing untuk membuat, menambahkan, dan mengelola data karakter berdasarkan nama, role, dan level. Proyek ini dikembangkan untuk memenuhi tugas TP14 mata kuliah Java Visual SIH-6406 di Universitas Prima Indonesia.

Pada TP14, aplikasi dikembangkan dengan menambahkan form input, validasi nama, validasi level, serta aturan tambahan melalui Mini Challenge. Pengembangan tetap mempertahankan tampilan dan fitur dari sprint sebelumnya, seperti kartu karakter berdasarkan role, statistik karakter, legenda role, dan status bar.

## Identitas Mahasiswa

- Nama: Santa Mariani Elisabeth Simangunsong
- NIM: 253303621241
- Program Studi: Sistem Informasi
- Mata Kuliah: Java Visual SIH-6406

## Fitur Program

1. Mengelola data karakter menggunakan class `Character`.
2. Menggunakan enum `CharacterType` untuk menentukan role karakter.
3. Menggunakan `CharacterManager` untuk menyimpan dan mengelola daftar karakter.
4. Menggunakan `JTextField` untuk memasukkan nama karakter.
5. Menggunakan `JComboBox` untuk memilih role karakter.
6. Menggunakan `JSpinner` untuk menentukan level karakter dengan rentang 1–99.
7. Melakukan validasi nama berdasarkan kelengkapan, panjang, format, dan keunikan.
8. Menerapkan aturan nama tidak boleh memiliki dua spasi berurutan.
9. Menerapkan aturan khusus Mage dengan level maksimal 60 pada Model.
10. Menerapkan batas maksimal 20 karakter dalam daftar.
11. Menampilkan pesan kesalahan secara langsung pada form.
12. Menggunakan `refreshList()` untuk memperbarui daftar karakter dan statistik.
13. Menampilkan total karakter, rata-rata level, level tertinggi, dan jumlah role.
14. Menampilkan kartu karakter dengan warna berbeda berdasarkan role.
15. Menggunakan `equals()` dan `hashCode()` untuk membandingkan karakter berdasarkan nama tanpa membedakan huruf besar dan kecil.

## Struktur Proyek

```text
PROJECT CHARACTER MANAGER/
├── src/
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── Main.java
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterManager.java
│               │   └── CharacterType.java
│               └── view/
│                   ├── AppTheme.java
│                   ├── CharacterFormPanel.java
│                   └── MainWindow.java
├── screenshot/
│   ├── validasi-nama-kosong.png
│   ├── validasi-nama-duplikat.png
│   └── karakter-berhasil-ditambahkan.png
└── README.md
```

## Screenshot Output Program

### 1. Validasi Nama Kosong

Menampilkan pesan kesalahan ketika pengguna mencoba menambahkan karakter tanpa mengisi nama.

![Validasi Nama Kosong](screenshot/validasi-nama-kosong.png)

### 2. Validasi Nama Duplikat

Menampilkan pesan kesalahan ketika pengguna memasukkan nama karakter yang sudah terdaftar.

![Validasi Nama Duplikat](screenshot/validasi-nama-duplikat.png)

### 3. Berhasil Menambahkan Karakter

Menampilkan karakter baru yang berhasil ditambahkan ke dalam daftar karakter.

![Berhasil Menambahkan Karakter](screenshot/karakter-berhasil-ditambahkan.png)

## Dokumentasi Google Docs

[Klik di sini untuk membuka dokumentasi TP14](https://1drv.ms/w/c/251df1b2271152b7/IQBJgsAJcgtnRKcjleH8zaLtAexQqIRoGEMk_8PtBXcpHxs?e=pnp3Zj)

Dokumentasi berisi pembahasan mengenai pemilihan komponen form, perbedaan validasi format dan semantik, validasi dua lapisan View dan Model, pesan kesalahan, serta analisis penggunaan `getSelectedItem()`, `getValue()`, dan kompromi implementasi MVC.

## Kesimpulan

Melalui tugas TP14 ini, saya mempelajari penerapan validasi input pada aplikasi Java Swing dengan menggunakan komponen form yang sesuai. Saya juga memahami pembagian tanggung jawab validasi antara View dan Model, penerapan exception handling menggunakan `IllegalArgumentException`, serta pengelolaan data karakter menggunakan `CharacterManager`. Selain itu, tugas ini membantu saya memahami pentingnya validasi dua lapisan agar aturan program tetap diterapkan meskipun data tidak dimasukkan melalui form. Pengembangan ini juga meningkatkan pemahaman saya mengenai konsep MVC dan proses integrasi antara tampilan dengan pengelolaan data karakter.