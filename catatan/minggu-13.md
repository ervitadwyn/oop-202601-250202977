# Catatan Minggu 13: Validasi, Exception Handling, Stream, dan Generics

## Yang saya kerjakan

Saya mengerjakan pengembangan API aset dengan menambahkan validasi menggunakan Jakarta Validation pada AsetRequest. Saya juga menambahkan penanganan exception secara terpusat menggunakan GlobalExceptionHandler agar setiap kesalahan menghasilkan respons HTTP yang sesuai. Selain itu, saya menerapkan Java Stream pada LaporanController untuk menghitung jumlah aset berdasarkan jenisnya dan membuat generic record Halaman<T> sebagai penerapan konsep Generics.

## Keputusan desain

### 1. Validasi Atribut Aset

saya menggunakan anotasi @NotNull pada jenis aset dan @NotBlank pada kode serta nama aset. Untuk kapasitas digunakan @Positive agar nilainya harus lebih dari nol jika diisi.

Atribut khusus seperti kapasitas, spesifikasi, nomor inventaris, laboratorium, dan tingkat risiko tidak diberi @NotNull secara global karena setiap jenis aset memiliki kebutuhan atribut yang berbeda. Validasi atribut tersebut dilakukan melalui AsetService dan AsetFactory. Keputusan ini dicatat pada A-18 di docs/asumsi.md.

### 2. Exception Handling

Saya menggunakan GlobalExceptionHandler untuk menangani exception secara terpusat dengan pemetaan:
- AsetTidakDitemukanException menjadi HTTP 404.
- AsetSudahAdaException menjadi HTTP 409.
- MethodArgumentNotValidException menjadi HTTP 400.
- IllegalArgumentException menjadi HTTP 400.

### 3. Pengolahan Data dengan Java Stream

Saya menggunakan Stream dengan Collectors.groupingBy dan Collectors.counting pada LaporanController untuk mengelompokkan aset berdasarkan jenisnya dan menghitung jumlah setiap kelompok.

### 4. Penerapan Generics

Saya membuat generic record Halaman<T> agar satu struktur data dapat digunakan untuk menampung berbagai tipe data. Contohnya Halaman<AsetResponse> untuk data respons aset dan Halaman<String> untuk data teks.

Penggunaan Generics membuat kode lebih fleksibel, dapat digunakan kembali, dan tidak perlu membuat class berbeda untuk setiap tipe data.

## Kendala

Kendala yang saya temui adalah menentukan validasi yang sesuai untuk setiap jenis aset karena atribut yang dibutuhkan tidak sama. Jika semua atribut diberi @NotNull, permintaan pembuatan aset akan selalu gagal ketika atribut milik jenis aset lain tidak diisi.

Saya mengatasinya dengan membedakan validasi umum pada AsetRequest dan validasi atribut khusus pada AsetService serta AsetFactory. Saya juga mempelajari penggunaan groupingBy dan counting untuk mengelompokkan serta menghitung data aset menggunakan Java Stream.

## Penggunaan AI

- Alat yang dipakai: ChatGPT.
- Bagian yang dibantu AI: AsetRequest,  GlobalExceptionHandler, AsetFactory, dan Halaman<T>
- Prompt utama: Buat GlobalExceptionHandler untuk menangani AsetTidakDitemukanException, AsetSudahAdaException, MethodArgumentNotValidException, dan IllegalArgumentException.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya mempertahankan validasi atribut khusus berdasarkan jenis aset, bukan memberikan @NotNull pada seluruh atribut. Hal ini karena setiap jenis aset memiliki kebutuhan atribut yang berbeda. Saya juga mempertahankan AsetRepository dan AsetResponse karena keduanya sudah disediakan dosen.
- Satu hal yang saya pahami lebih baik sekarang: Saya memahami bahwa validasi data dapat dilakukan pada beberapa lapisan sesuai tanggung jawabnya. Saya juga lebih memahami penggunaan exception handling untuk menghasilkan respons HTTP yang konsisten, Java Stream untuk mengolah kumpulan data, dan Generics agar satu class dapat digunakan untuk berbagai tipe data.
