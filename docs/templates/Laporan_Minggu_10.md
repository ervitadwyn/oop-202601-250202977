# Laporan Singkat Minggu 10 : Design Pattern dan Testing

# Tujuan dan ruang lingkup
Pada minggu ke-10, saya mempelajari dan menerapkan Design Pattern serta Testing pada proyek Aset-Pinjam. Implementasi yang saya lakukan meliputi pembuatan class AsetFactory untuk memusatkan proses pembuatan objek aset berdasarkan jenisnya dan penerapan dependency injection pada class LayananDenda agar aturan perhitungan denda dapat diberikan melalui constructor.

Selain itu, saya menambahkan pengujian mandiri untuk memastikan aturan peminjaman, batas waktu, dan status peminjaman berjalan sesuai dengan keputusan desain yang telah ditentukan.

# Desain

Terdapat dua bagian utama yang saya implementasikan:

AsetFactory: Menggunakan Factory Pattern untuk memusatkan proses pembuatan objek aset berdasarkan JenisAset. Setiap jenis aset memiliki kebutuhan argumen yang berbeda. Factory juga melakukan validasi terhadap jumlah dan nilai argumen yang diberikan.

LayananDenda: Menggunakan dependency injection dengan menerima objek AturanDenda melalui constructor. Dengan demikian, layanan perhitungan denda tidak bergantung langsung pada satu implementasi aturan tertentu.

Saya juga menambahkan pengujian pada BatasBentrokTest untuk memastikan batas waktu peminjaman, peminjaman berulang oleh peminjam yang sama, serta pengaruh status peminjaman terhadap pemeriksaan bentrok.

# Hasil

Hasil pengujian menunjukkan:

Total pengujian: 68

Pengujian gagal: 0

Error: 0

Pengujian dilewati: 0

Status pembangunan proyek: BUILD SUCCESS

Seluruh pengujian dari minggu 1 sampai minggu 10 berhasil dijalankan.

Bukti pengujian
![Screenshot hasil](Screenshot/Screenshot_tes_Minggu10.png)

Tautan commit: https://github.com/ervitadwyn/oop-202601-250202977/commit/48c1fcb

Manfaat Testing yang saya Rasakan

Melalui testing, saya merasa lebih mudah mengetahui apakah program sudah berjalan sesuai dengan aturan yang ditentukan. Testing membantu saya menemukan kesalahan lebih cepat, memastikan perubahan kode tidak merusak fungsi yang sudah dibuat pada minggu sebelumnya, serta memberikan keyakinan bahwa fitur yang dikembangkan dapat berjalan dengan baik. Saya juga menjadi lebih memahami pentingnya menguji berbagai kondisi, termasuk kondisi batas dan kemungkinan kesalahan input, bukan hanya menguji ketika program berjalan dalam kondisi normal.

# Keputusan dan asumsi

Keputusan desain yang diterapkan pada minggu ini dicatat dalam `docs/asumsi.md`, yaitu:

A-15: Pembuatan objek aset melalui factory. Proses pembuatan objek aset dipusatkan pada AsetFactory agar pembuatan objek berdasarkan jenis aset lebih terstruktur dan tervalidasi.

A-16: Injeksi aturan perhitungan denda. LayananDenda menerima AturanDenda melalui constructor agar implementasi aturan perhitungan dapat dipisahkan dari layanan.

# Kendala dan solusi 

Beberapa kendala yang saya temui selama pengerjaan:

Setiap jenis aset memiliki kebutuhan argumen yang berbeda. Saya mengatasinya dengan membuat pemeriksaan jumlah dan nilai argumen pada AsetFactory.

LayananDenda perlu menggunakan aturan perhitungan yang diberikan dari luar class. Saya mengatasinya dengan menerapkan dependency injection melalui constructor.

Pengujian mandiri belum memenuhi jumlah minimal yang diperiksa oleh pengujian otomatis. Saya menambahkan empat pengujian pada BatasBentrokTest hingga jumlah pengujian aktif menjadi sembilan.

# Refleksi

Jika mengulang pengerjaan ini, saya akan menyusun pengujian sejak awal bersamaan dengan implementasi setiap fitur. Dengan begitu, kesalahan dan kekurangan pengujian dapat diketahui lebih cepat. Saya juga ingin lebih memahami penerapan Design Pattern agar dapat menentukan pola desain yang sesuai dengan kebutuhan dan struktur program.
