# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

## A-01: Kesamaan keluaran tiga paradigma
- Pertanyaan: Apa ketiga paradigma ini harus menghasilkan keluaran yang sama?
- Keputusan: Ketiga Paradigma menggunakan format sapaan yang sama agar hasilnya konsisten
- Alasan: Membandingkan pendekatan prosedural, OOP, dan fungsional dalam menyelesaikkan kebutuhan yang sama
- Dampak ke kode : HelloProsedural, HelloOOP, dan HelloFungsional
- Tes yang membuktikan: `core/src/test/java/id/ac/upb/asetpinjam/Minggu01Test.java`

## A-02: Pengelolaan data pada pendekatan OOP
- Pertanyaan: Bagaimana data nama dan NIM dikelola dalam pendekatan OOP?
- Keputusan: Atribut dibuat private dan nilainya diberikan melalui konstruktor
- Alasan: Enkapsulasi membantu membatasi akses langsung terhadap data objek
- Dampak ke kode : Class HelloOOP
- Tes yang membuktikan: `core/src/test/java/id/ac/upb/asetpinjam/Minggu01/Minggu01Test.java`

## A-03: Kode aset tidak dapat diubah
- Pertanyaan: Apa kode aset boleh diubah setelah objek dibuat?
- Keputusan: Kode ditetapkan melalui konstruktor dan tidak memiliki setter
- Alasan: Kode digunakan sebagai identitas aset sehingga perlu dihindari perubahan
- Dampak ke kode : Konstruktor dan getter pada class aset
- Tes yang membuktikan: `core/src/main/java/id/ac/upb/asetpinjam/Minggu02AsetTest.java`

## A-04: Validasi dan normalisasi data aset
- Pertanyaan: Bagaimana jika kode atau nama aset bernilai kosong atau spasi?
- Keputusan: Ditolak menggunakan IllegalArgumentException. spasi awal dan akhir kode serta nama di hapus menggunakan trim(), tetapi huruf besar kecil tetap di pertahankan 
- Alasan: Data aset harus menimiliki nilai yang valid dan tersimpan dengan lebih rapih
- Dampak ke kode : Konstruktor aset dan setter setNama
- Tes yang membuktikan: `core/src/main/java/id/ac/upb/asetpinjam/Minggu02AsetTest.java`

## A-05: Nilai awal dan validasi status aset
- Pertanyaan: Bagaimana status dan kondisi awal aset di tentukan, dan apakah keduanya boleh bernilai kosong?
- Keputusan: Status awal adalah tersedia, konsisi awal adala baik, dan setter menolak nilai kosong
- Alasan: setiap aset perlu memilki status dan konsiis yang jelas sejak objek dibuat
- Dampak ke kode : Konstruktor aset dan setter setNama
- Tes yang membuktikan: `core/src/main/java/id/ac/upb/asetpinjam/Minggu02AsetTest.java`

## A-06: Rumus denda progresif
- Pertanyaan: Bagaimana denda progresif ditentukan berdasarkan jumlah hari keterlambatan?
- Keputusan: Keterlambatan 0 hari dikenakan denda 0, keterlambatan 1-7 hari menggunakan 1 kali denda flat, 8-14 hari menggunakan 2 kali denda flat, 15-29 hari menggunakan 3 kali denda flat, dan 30 hari atau lebih menggunakan 4 kali denda flat
- Alasan: denda meningkat secara bertahap sesuai lama keterlambatan, tidak lebih murah dari pada denda flat untuk jumlah hari yang sama, dan lebih tinggi pada hari ke-30
- Dampak ke kode : perubahan pada denda progresif
- Tes yang membuktikan: `core/src/test/java/id/ac/upb/asetpinjam/Minggu05AbstraksiTest.java`

## A-07: Batas waktu bentrok
- Pertanyaan: Apakah peminjaman pukul 09.00–11.00 dan 11.00–13.00 pada aset yang sama dianggap bentrok?
- Keputusan: tidak bentrok apabila waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya
- Alasan: aset dapat digunakan oleh peminjam berikutnya setelah waktu peminjaman sebelumnya berakhir. Kedua peminjaman tidak memiliki waktu yang tumpang tindih.
- Dampak ke kode : pemeriksaan bentrok menggunakan kondisi waktu mulai peminjaman baru lebih awal dari waktu selesai peminjaman lama, dan waktu selesai peminjaman baru lebih akhir dari waktu mulai peminjaman lama. maka dari itu, batas akhir interval tidak termasuk dalam rentang peminjaman
- Tes yang membuktikan: `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/BatasBentrokTest.java`

## A-08: Pembulatan denda keterlambatan
- Pertanyaan: Bagaimana denda dihitung jika keterlambatan kurang dari satu hari atau lebih dari satu hari?
- Keputusan: Keterlambatan dibulatkan ke atas. Terlambat 1 menit dihitung 1 hari, sedangkan 25 jam dihitung 2 hari.
- Alasan: Setiap keterlambatan tetap dikenai denda agar aturan mudah dipahami dan diterapkan.
- Dampak ke kode: Jumlah hari keterlambatan harus dibulatkan sebelum diberikan ke metode hitungDenda yang menerima bilangan bulat.
- Tes yang membuktikan: Perlu tes tambahan untuk konversi durasi menjadi hari. `core/src/test/java/id/ac/upb/asetpinjam/Minggu09ExceptionTest.java`

## A-09: Peminjaman aset yang sama dalam satu hari
- Pertanyaan: Bolehkah satu peminjam meminjam aset yang sama dua kali pada hari yang sama?
- Keputusan: Boleh, selama rentang waktu kedua peminjaman tidak tumpang tindih.
- Alasan: Aset dapat digunakan kembali setelah peminjaman sebelumnya selesai.
- Dampak ke kode: Pemeriksaan bentrok didasarkan pada tumpang tindih waktu, bukan identitas peminjam atau kesamaan tanggal saja.
- Tes yang membuktikan: Tes bentrok pada JadwalPeminjaman. `core/src/test/java/id/ac/upb/asetpinjam/Minggu09ExceptionTest.java`

## A-10: Kerusakan aset tanpa saksi
- Pertanyaan: Siapa yang menanggung biaya jika kondisi aset memburuk saat dikembalikan tanpa saksi?
- Keputusan: Biaya kerusakan tidak langsung dibebankan kepada peminjam apabila tidak tersedia saksi atau bukti yang cukup.
- Alasan: Pembebanan biaya harus didasarkan pada bukti yang dapat dipertanggungjawabkan.
- Dampak ke kode: Penentuan tanggung jawab kerusakan memerlukan proses pemeriksaan dan bukti; belum menjadi bagian implementasi Minggu 9.
- Tes yang membuktikan:

## A-11: Aset rusak sebelum serah terima
- Pertanyaan: Apa yang terjadi jika aset rusak setelah peminjaman disetujui tetapi sebelum serah terima?
- Keputusan: Aset tidak boleh diserahkan. Peminjaman yang sudah disetujui dapat dibatalkan.
- Alasan: Aset harus dalam kondisi layak sebelum digunakan peminjam.
- Dampak ke kode: Perubahan status DISETUJUI menjadi DIBATALKAN diperbolehkan. Pemeriksaan kondisi aset sebelum serah terima perlu dilakukan pada proses serah terima.
- Tes yang membuktikan:  `core/src/test/java/id/ac/upb/asetpinjam/Minggu09ExceptionTest.java`

## A-12: Pembatalan mendadak
- Pertanyaan: Apakah pembatalan kurang dari satu jam sebelum waktu mulai dikenai sanksi?
- Keputusan: Tidak ada sanksi pembatalan mendadak dalam cakupan sistem saat ini. Status DIAJUKAN juga tidak dapat langsung berubah menjadi DIBATALKAN.
- Alasan: Aturan bisnis yang tersedia belum menetapkan mekanisme dan besaran sanksi pembatalan.
- Dampak ke kode: Perpindahan status mengikuti daftar transisi yang sudah ditetapkan.
- Tes yang membuktikan: Minggu09ExceptionTest untuk perpindahan status yang tidak sah.`core/src/test/java/id/ac/upb/asetpinjam/Minggu09ExceptionTest.java`

## A-13: Status peminjaman yang menempati jadwal
- Pertanyaan: Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih menempati jadwal?
- Keputusan: DITOLAK dan DIBATALKAN tidak menempati jadwal. DIAJUKAN, DISETUJUI, DIPINJAM, dan TERLAMBAT tetap diperhitungkan dalam pemeriksaan bentrok.
- Alasan: Peminjaman yang ditolak atau dibatalkan tidak lagi menggunakan waktu dan aset yang dijadwalkan.
- Dampak ke kode: Pemeriksaan bentrok hanya memperhitungkan status peminjaman yang masih aktif.
- Tes yang membuktikan: Tes bentrok pada JadwalPeminjaman. `core/src/test/java/id/ac/upb/asetpinjam/Minggu09ExceptionTest.java`

## A-14: Penghitungan kuota laptop
- Pertanyaan: Apakah pengajuan berstatus DIAJUKAN dihitung dalam kuota laptop?
- Keputusan: DIAJUKAN tidak dihitung dalam kuota. Hanya peminjaman berstatus DISETUJUI dan DIPINJAM yang dihitung.
- Alasan: Kuota dihitung berdasarkan laptop yang sudah disetujui atau sedang dipinjam.
- Dampak ke kode: Pemeriksaan kuota laptop hanya menghitung status DISETUJUI dan DIPINJAM milik peminjam yang sama.
- Tes yang membuktikan: Tes kuota pada JadwalPeminjaman. `core/src/test/java/id/ac/upb/asetpinjam/Minggu09ExceptionTest.java`

## A-15: Pembuatan objek aset melalui factory
- Pertanyaan: Bagaimana objek aset dibuat berdasarkan jenis aset yang dipilih?
- Keputusan: Pembuatan objek aset dilakukan melalui AsetFactory.buat() berdasarkan JenisAset. Factory juga memvalidasi jumlah dan nilai argumen yang diberikan. Argumen yang tidak sesuai ditolak menggunakan IllegalArgumentException.
- Alasan: Memusatkan proses pembuatan objek agar kode pemanggil tidak perlu menentukan sendiri proses pembuatan setiap jenis aset.
- Dampak ke kode: Class AsetFactory.
- Tes yang membuktikan: `core/src/test/java/id/ac/upb/asetpinjam/Minggu10PatternTest.java`

## A-16: Injeksi aturan perhitungan denda
- Pertanyaan: Bagaimana LayananDenda menggunakan aturan perhitungan denda?
- Keputusan: LayananDenda menerima objek AturanDenda melalui constructor dan menyimpannya sebagai atribut. LayananDenda menolak aturan bernilai null.
- Alasan: Memisahkan layanan perhitungan denda dari implementasi aturan yang digunakan sehingga aturan dapat diganti tanpa mengubah layanan.
- Dampak ke kode: Class LayananDenda dan AturanDenda.
- Tes yang membuktikan: `core/src/test/java/id/ac/upb/asetpinjam/Minggu10PatternTest.java`

## A-17: Pemetaan hierarki aset ke satu tabel
- Pertanyaan: Bagaimana hierarki kelas aset disimpan dalam database relasional?
- Keputusan: Seluruh jenis aset disimpan dalam satu tabel `aset`. Atribut khusus setiap jenis aset disimpan pada kolom masing-masing, sedangkan kolom yang tidak digunakan bernilai null.
- Alasan: Mengikuti skema database yang telah disediakan dan memudahkan pengelolaan berbagai jenis aset dalam satu tabel.
- Dampak ke kode: `JdbcAsetDAO` dan `AsetFactory`.
- Tes yang membuktikan: `Minggu11DaoTest.java`.


## A-18: Validasi atribut khusus berdasarkan jenis aset
- Pertanyaan: Bagaimana validasi dilakukan terhadap atribut yang berbeda pada setiap jenis aset?
- Keputusan: Atribut `kapasitas`, `spesifikasi`, `nomorInventaris`, `laboratorium`, dan `tingkatRisiko` tidak diberi validasi `@NotNull` secara global. Setiap atribut divalidasi berdasarkan jenis aset melalui `AsetService` dan `AsetFactory`.
- Alasan: Setiap jenis aset memiliki kebutuhan atribut yang berbeda. RUANG membutuhkan kapasitas, LAPTOP membutuhkan spesifikasi dan nomor inventaris, sedangkan ALAT_LAB membutuhkan laboratorium dan tingkat risiko.
- Dampak ke kode: `AsetRequest`, `AsetService`, dan `AsetFactory`.
- Tes yang membuktikan:`api/src/test/java/id/ac/upb/asetpinjam/api/Minggu13LanjutanApiTest.java`

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: (isi)
- Alasan: (isi)
- Dampak ke kode: (isi)
- Tes yang membuktikan: (isi)

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.
