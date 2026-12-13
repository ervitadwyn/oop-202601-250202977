# Laporan Singkat Minggu 11 : Persistensi Data : DAO dan JDBC

# Tujuan dan ruang lingkup

Pada minggu ke-11, saya mengerjakan implementasi persistensi data menggunakan JDBC dengan PostgreSQL 16. Tujuan pengerjaan ini adalah agar data aset dan peminjaman tidak hanya tersimpan selama program berjalan, tetapi juga dapat disimpan dan diambil kembali dari database.

Implementasi mencakup dua kelas DAO, yaitu JdbcAsetDAO dan JdbcPeminjamanDAO. JdbcAsetDAO digunakan untuk menyimpan, mencari, menampilkan seluruh data, memperbarui, dan menghapus data aset. Sementara itu, JdbcPeminjamanDAO digunakan untuk menyimpan data peminjaman, mencari peminjaman berdasarkan ID, dan memperbarui status peminjaman.

# Desain

Saya menggunakan pola Data Access Object (DAO) untuk memisahkan proses akses database dari logika utama aplikasi. Dengan demikian, proses penyimpanan dan pengambilan data dikelola melalui kelas DAO masing-masing.

Kelas utama yang digunakan adalah:

1. JdbcAsetDAO: menangani operasi CRUD data aset menggunakan JDBC.

2. JdbcPeminjamanDAO: menangani penyimpanan dan pengambilan data peminjaman.

3. AsetFactory: membentuk kembali objek aset berdasarkan jenisnya ketika data dibaca dari database.

4. AsetDAO: digunakan oleh JdbcPeminjamanDAO untuk mencari data aset berdasarkan kode.

Dalam implementasinya, saya menggunakan PreparedStatement untuk menjalankan perintah SQL dan try-with-resources untuk membantu mengelola resource database agar ditutup setelah digunakan.

# Hasil

Database PostgreSQL 16 berhasil dijalankan melalui Docker. Tabel aset, peminjam, dan peminjaman berhasil diperiksa, serta data awal pada tabel peminjam berhasil dibaca.

Pengujian DAO Minggu 11 berhasil dijalankan dengan hasil:

Jumlah pengujian: 10

Gagal (Failures): 0

Error: 0

Dilewati (Skipped): 0

Hasil akhir menunjukkan seluruh pengujian DAO berhasil.

Bukti pengujian:
![Screenshot hasil](Screenshot/Screenshot_tes_Minggu11.png)

Commit GitHub:
https://github.com/ervitadwyn/oop-202601-250202977/commit/830e140

# Keputusan dan Asumsi

Pada minggu ini, saya memutuskan untuk menggunakan pola DAO agar proses akses database terpisah dari logika aplikasi. Saya juga menggunakan AsetFactory untuk membentuk objek sesuai jenis aset sehingga konsisten dengan rancangan sebelumnya.

Untuk pemetaan hierarki aset ke database relasional, saya menggunakan satu tabel aset untuk menyimpan seluruh jenis aset. Setiap jenis aset memiliki kolom atribut khusus masing-masing, sedangkan kolom yang tidak digunakan dapat bernilai NULL. Pendekatan ini mengikuti skema database yang telah disediakan dan tidak memerlukan perubahan skema.

Keputusan tersebut dicatat dalam docs/asumsi.md pada bagian A-17: Pemetaan hierarki aset ke satu tabel. Implementasi juga tetap mengikuti keputusan sebelumnya pada A-15 mengenai penggunaan Factory.

# Kendala dan Solusi

Beberapa kendala yang saya temui selama pengerjaan:

Docker Engine belum aktif. Saat pertama kali menjalankan PostgreSQL, perintah Docker Compose gagal karena Docker Desktop belum berjalan. Solusinya adalah menjalankan Docker Desktop terlebih dahulu, kemudian mengulangi perintah docker compose up -d.

Konfigurasi koneksi database. Aplikasi membutuhkan konfigurasi URL, username, dan password database melalui environment variable. Saya mengatasinya dengan menyiapkan file .env berdasarkan .env.example dan memuat konfigurasinya ke PowerShell.

Pengujian JdbcPeminjamanDAO belum berhasil. Pada pengujian awal, masih terdapat dua error karena metode simpan() belum diimplementasikan. Saya melengkapi implementasi JdbcPeminjamanDAO, kemudian menjalankan ulang pengujian hingga seluruh 10 tes berhasil.

# Refleksi

Jika mengulang pengerjaan ini, saya akan memeriksa kesiapan database dan konfigurasi koneksi sejak awal sebelum mulai mengimplementasikan DAO. Saya juga akan menguji setiap metode DAO secara bertahap agar kesalahan lebih mudah ditemukan dan diperbaiki. Dari pengerjaan ini, saya menjadi lebih memahami hubungan antara objek Java, pola DAO, JDBC, dan database PostgreSQL.
