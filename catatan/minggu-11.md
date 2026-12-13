# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
saya mengimplementasikan persistensi data menggunakan DAO dan JDBC dengan database PostgreSQL 16. Saya membuat `JdbcAsetDAO` untuk mengelola data aset, meliputi menyimpan, mencari, menampilkan seluruh data, memperbarui, dan menghapus aset. Saya juga mengimplementasikan `JdbcPeminjamanDAO` untuk menyimpan data peminjaman, mencari peminjaman berdasarkan ID, dan memperbarui status peminjaman. Setelah implementasi selesai, saya menjalankan pengujian DAO dan seluruh 10 pengujian berhasil.

## Keputusan desain
digunakan pola DAO agar proses akses database terpisah dari logika utama aplikasi. Operasi database menggunakan `PreparedStatement` dan `try-with-resources` agar parameter query lebih aman serta koneksi dan resource JDBC dapat ditutup dengan baik. Untuk membuat kembali objek aset dari database, saya memanfaatkan `AsetFactory` sehingga proses pembuatan objek tetap mengikuti struktur kelas yang sudah ada.

## Kendala
Kendala yang saya temui adalah menjalankan PostgreSQL melalui Docker Desktop karena Docker Engine awalnya belum aktif. Saya mengatasinya dengan menjalankan Docker Desktop terlebih dahulu, kemudian menjalankan container database. Kendala berikutnya muncul ketika pengujian `JdbcPeminjamanDAO` masih gagal karena metode `simpan()` belum diimplementasikan. Setelah melengkapi implementasi DAO tersebut, seluruh 10 pengujian Minggu 11 berhasil dijalankan.

## Penggunaan AI
- Alat yang dipakai: Chatgpt
- Bagian yang dibantu AI: Penelurusan kesalahan saat pengujian
- Prompt utama: Bantu analisis error pengujian DAO dan berikan langkah perbaikannya.
- Yang saya ubah atau tolak dari saran AI, dan alasannya:  Saya menyesuaikan implementasi dengan struktur kelas, nama atribut, dan metode yang sudah tersedia di project agar tidak mengubah rancangan yang telah dibuat sebelumnya.
- Satu hal yang saya pahami lebih baik sekarang: Saya lebih memahami cara menghubungkan aplikasi Java dengan PostgreSQL menggunakan JDBC, serta peran DAO dalam memisahkan proses akses database dari logika aplikasi.
