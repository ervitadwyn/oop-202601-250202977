# Catatan Minggu 09: Exception dan Validasi Peminjaman

## Yang saya kerjakan
Pada minggu ini saya membuat beberapa custom exception untuk menangani kesalahan dalam proses peminjaman. Exception yang dibuat meliputi PeminjamanBentrokException, KuotaHabisException, dan StatusTidakSahException. Saya juga menambahkan validasi pengajuan peminjaman pada JadwalPeminjaman dan validasi perpindahan status pada Peminjaman.

## Keputusan desain
Saya menggunakan custom exception agar setiap kesalahan memiliki jenis dan pesan yang jelas. Pemeriksaan bentrok dilakukan berdasarkan aset dan rentang waktu peminjaman. Kuota laptop hanya menghitung peminjaman berstatus DISETUJUI dan DIPINJAM. Perpindahan status peminjaman juga dibatasi sesuai aturan bisnis. Keputusan terkait aturan ambigu dicatat pada `docs/asumsi.md.`

## Kendala
Kendala yang saya temui adalah menyesuaikan constructor exception dengan parameter yang dibutuhkan oleh pengujian. Saya mengatasinya dengan memeriksa pesan kesalahan dan parameter constructor, kemudian menjalankan kembali pengujian sampai seluruh tes berhasil.

## Penggunaan AI
- Alat yang dipakai: ChatGPT.
- Bagian yang dibantu AI: Memahami custom exception, validasi bentrok, kuota laptop, dan perpindahan status
- Prompt utama: Membantu memeriksa implementasi exception dan validasi peminjaman berdasarkan aturan bisnis Minggu 9.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya menyesuaikan implementasi dan keputusan desain dengan struktur kode serta aturan pada proyek.
- Satu hal yang saya pahami lebih baik sekarang: Custom exception dapat digunakan untuk membedakan jenis kesalahan sehingga penanganan kesalahan dalam program menjadi lebih jelas.

