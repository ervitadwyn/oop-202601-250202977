# Catatan Minggu 10: Design Pattern dan Testing

Salin berkas ini menjadi `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
Saya mengimplementasikan Design Pattern pada sistem Aset-Pinjam. saya membuat class AsetFactory untuk membantu proses pembuatan objek aset berdasarkan jenisnya, yaitu melalui metode buat(). saya menambahkan validasi terhadap argumen yang diberikan agar pembuatan objek tidak menerima data yang tidak sesuai. Selain itu, saya memperbaiki class LayananDenda dengan menerapkan dependency injection. Aturan perhitungan denda diberikan melalui constructor menggunakan AturanDenda, sehingga layanan tidak bergantung langsung pada satu jenis aturan perhitungan. saya juga menambahkan empat pengujian pada BatasBentrokTest untuk menguji batas waktu peminjaman, status peminjaman yang tidak lagi aktif, dan peminjaman aset yang sama oleh peminjam yang sama selama waktunya tidak bertabrakan.

## Keputusan desain
Saya menggunakan Factory Pattern melalui AsetFactory agar proses pembuatan objek aset terpusat dan dapat disesuaikan berdasarkan jenis aset. Saya juga menggunakan dependency injection pada LayananDenda agar aturan perhitungan denda dapat diberikan dari luar class. Dengan demikian, tanggung jawab layanan dan aturan perhitungan denda menjadi lebih terpisah. Keputusan mengenai pembuatan objek aset dan penggunaan aturan denda dicatat pada `docs/asumsi.md` dalam A-15 dan A-

## Kendala
Kendala yang saya temui adalah memastikan proses pembuatan objek aset sesuai dengan jenis aset dan jumlah argumen yang dibutuhkan. Saya mengatasinya dengan menambahkan validasi pada AsetFactory.
saya perlu menyesuaikan penggunaan AturanDenda pada LayananDenda agar aturan perhitungan diberikan melalui constructor. Setelah implementasi selesai, saya menjalankan kembali seluruh pengujian untuk memastikan perubahan tidak merusak fungsi dari minggu sebelumnya.

## Penggunaan AI
- Alat yang dipakai: Chatgpt
- Bagian yang dibantu AI: Memahami Factory Pattern, dependency injection, validasi pembuatan objek aset, serta penyusunan pengujian
- Prompt utama: Bantu aku memeriksa implementasi AsetFactory dan LayananDenda
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya menyesuaikan implementasi dengan struktur kode, nama atribut, dan ketentuan pengujian pada proyek.
- Satu hal yang saya pahami lebih baik sekarang: Factory Pattern dapat memusatkan proses pembuatan objek, sedangkan dependency injection memungkinkan suatu class menerima ketergantungan dari luar sehingga lebih fleksibel untuk diuji dan dikembangkan.
