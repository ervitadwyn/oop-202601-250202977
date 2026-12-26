# Laporan Singkat Minggu 13
## Validasi, Exception Handling, Java Stream, dan Generics

# Tujuan dan Ruang Lingkup

Pada Minggu 13, saya mengembangkan fitur API pada aplikasi AsetPinjam dengan menambahkan validasi data, penanganan kesalahan, pengolahan data menggunakan Java Stream, serta penerapan Generics. Tujuannya adalah agar data aset yang masuk dapat diperiksa terlebih dahulu, kesalahan API dapat ditampilkan dengan respons yang lebih terstruktur, dan data aset dapat diolah berdasarkan jenisnya.

Ruang lingkup pengerjaan meliputi penambahan validasi pada `AsetRequest`, penggunaan `@Valid` pada `AsetController`, penanganan exception melalui `GlobalExceptionHandler`, pengelompokan data aset berdasarkan jenis menggunakan Java Stream pada `LaporanController`, serta penerapan konsep Generics melalui kelas `Halaman<T>`.

# Desain

Beberapa kelas utama yang digunakan dalam pengerjaan Minggu 13 adalah:

1. **AsetRequest**  
   Digunakan sebagai objek penerimaan data dari pengguna API. Validasi ditambahkan menggunakan anotasi Jakarta Validation, seperti `@NotNull` untuk jenis aset, `@NotBlank` untuk kode dan nama aset, serta `@Positive` untuk kapasitas.

2. **AsetController**  
   Menggunakan anotasi `@Valid` pada parameter `@RequestBody` agar data permintaan diperiksa sebelum diproses lebih lanjut.

3. **GlobalExceptionHandler**  
   Menggunakan `@RestControllerAdvice` untuk menangani kesalahan secara terpusat. Setiap jenis kesalahan diberikan HTTP status yang sesuai, seperti 400 untuk validasi atau permintaan yang tidak valid, 404 ketika aset tidak ditemukan, dan 409 ketika kode aset sudah digunakan.

4. **LaporanController**  
   Menggunakan Java Stream untuk mengelompokkan aset berdasarkan jenisnya. Proses pengelompokan dilakukan dengan `Collectors.groupingBy()` dan `Collectors.counting()` sehingga jumlah aset pada setiap jenis dapat diketahui.

5. **Halaman<T>**  
   Digunakan sebagai contoh penerapan Generics. Tipe data `T` memungkinkan kelas ini digunakan untuk menampung berbagai jenis data tanpa harus membuat kelas baru untuk setiap tipe data.

Desain tersebut dipilih agar validasi, penanganan kesalahan, pengolahan data, dan penggunaan tipe data generik memiliki tanggung jawab masing-masing sehingga kode lebih terstruktur dan mudah dikembangkan.

# Hasil

Pengujian dilakukan melalui PowerShell dengan hasil pengujian menunjukkan bahwa seluruh modul berhasil dibangun dengan status **BUILD SUCCESS**.

Rincian hasil pengujian:
- Total pengujian: 91.
- Pengujian berhasil: 81.
- Gagal: 0.
- Error: 0.
- Dilewati (skipped): 10.

Pada pengujian API, terdapat 13 pengujian yang berhasil, termasuk 7 pengujian khusus Minggu 13. Tidak ditemukan kegagalan maupun error pada pengujian tersebut.

**Bukti hasil pengerjaan:**
Tangkapan layar terminal yang menunjukkan `BUILD SUCCESS`.
![Pengujian](Screenshot/Screenshot_Tes_Minggu13.png)

Tautan commit: https://github.com/ervitadwyn/oop-202601-250202977/commit/5983f67b3b06cb962c011f27750fef0fcef0166b

# Keputusan dan Asumsi

Keputusan desain pada Minggu 13 dicatat dalam `docs/asumsi.md`, khususnya:

**A-18: Validasi atribut khusus berdasarkan jenis aset.**

Atribut setiap jenis aset tidak diberi validasi `@NotNull` secara global karena kebutuhan atributnya berbeda. Aset RUANG membutuhkan kapasitas, LAPTOP membutuhkan spesifikasi dan nomor inventaris, sedangkan ALAT_LAB membutuhkan nama laboratorium dan tingkat risiko.

Oleh karena itu, validasi atribut khusus dilakukan berdasarkan jenis aset melalui `AsetService` dan `AsetFactory`. Keputusan ini bertujuan agar validasi tidak mewajibkan atribut yang sebenarnya tidak digunakan oleh jenis aset lainnya.

# Kendala dan Solusi

Beberapa kendala yang ditemui selama pengerjaan adalah:

1. **Validasi atribut setiap jenis aset berbeda.**  
   Solusi: validasi atribut umum diterapkan pada `AsetRequest`, sedangkan atribut khusus diperiksa berdasarkan jenis aset melalui `AsetService` dan `AsetFactory`.

2. **Penanganan kesalahan API sebelumnya belum terpusat.**  
   Solusi: menambahkan `GlobalExceptionHandler` agar kesalahan dapat ditangani pada satu tempat dan menghasilkan respons dengan HTTP status yang sesuai.

3. **Pengelompokan jumlah aset berdasarkan jenis membutuhkan pengolahan data.**  
   Solusi: menggunakan Java Stream dengan `groupingBy()` dan `counting()` agar data dapat dikelompokkan dan dihitung secara lebih ringkas.

### 6. Refleksi

Jika mengulang pengerjaan Minggu 13, saya akan lebih dahulu menyusun skenario pengujian untuk setiap jenis aset dan kemungkinan kesalahan input sebelum mengimplementasikan validasi. Dengan begitu, kebutuhan validasi dapat diketahui lebih awal dan proses pengembangan menjadi lebih terarah. Saya juga ingin mengembangkan penggunaan Generics agar tidak hanya menjadi contoh kelas terpisah, tetapi dapat digunakan secara langsung dalam respons API.