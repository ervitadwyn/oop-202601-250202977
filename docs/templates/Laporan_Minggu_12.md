# Laporan Singkat Minggu 12
## REST API Dasar dengan Spring Boot

# Tujuan dan Ruang Lingkup

Pada Minggu 12, saya mengerjakan REST API menggunakan Spring Boot pada project Aset Pinjam. Tujuan pengerjaan ini adalah memahami alur komunikasi antara Controller, Service, dan Repository serta menerapkan endpoint REST untuk mengelola data aset.

Ruang lingkup pengerjaan meliputi pembuatan empat endpoint, yaitu:
- `POST /api/aset` untuk menambahkan aset.
- `GET /api/aset` untuk menampilkan seluruh aset.
- `GET /api/aset/{kode}` untuk mencari aset berdasarkan kode.
- `DELETE /api/aset/{kode}` untuk menghapus aset berdasarkan kode.

# Desain

Implementasi menggunakan tiga lapisan utama:

1. **AsetController**: menerima HTTP request dan mengembalikan HTTP response kepada pengguna.
2. **AsetService**: menangani proses pengolahan data aset, termasuk pemetaan `AsetRequest` dan pembuatan objek melalui `AsetFactory`.
3. **InMemoryAsetRepository**: menyimpan, mencari, menampilkan, dan menghapus data aset selama aplikasi berjalan.

Pembuatan objek aset dilakukan menggunakan `AsetFactory` dari modul core. Pemetaan atribut disesuaikan dengan jenis aset, yaitu RUANG, LAPTOP, dan ALAT_LAB. Pembagian tersebut digunakan agar Controller tidak memuat logika bisnis dan setiap kelas memiliki tanggung jawab yang jelas.

# Hasil Pengujian

Pengujian dilakukan melalui dua cara, yaitu pengujian otomatis menggunakan `Minggu12AsetApiTest` dan pengujian manual melalui Swagger UI.

Hasil pengujian otomatis menunjukkan bahwa seluruh 6 pengujian API berhasil dijalankan tanpa kegagalan maupun error.

Pengujian manual melalui Swagger UI juga berhasil dengan hasil berikut:

| Pengujian | Hasil |
|---|---|
| POST tambah aset | 201 Created |
| GET seluruh aset | 200 OK |
| GET berdasarkan kode | 200 OK |
| DELETE aset | 204 No Content |
| GET setelah aset dihapus | 404 Not Found |

Hasil tersebut menunjukkan bahwa proses penambahan, pencarian, penampilan, dan penghapusan aset telah berjalan sesuai ketentuan tugas.

**Berhasil menjalankan `mvn -pl api spring-boot:run`**
![HASIL](Screenshot/Screenshot_mvn_Minggu12_spring-boot.png)

**Dokumentasi hasil pengujian Swagger UI:**

![Pengujian POST](Screenshot/Screenshot_Swagger_Minggu12_POST.png)

![Pengujian GET](Screenshot/Screenshot_Swagger_Minggu12_GET.png)

![Pengujian DELETE](Screenshot/Screenshot_Swagger_Minggu12_DELETE.png)

![Pengujian 404 Not Found](Screenshot/Screenshot_Swagger_Minggu12_404.png)

**Tautan commit:** [minggu-12: ringkasan](https://github.com/ervitadwyn/oop-202601-250202977/commit/7bec45c)

# Keputusan dan Asumsi

Beberapa keputusan desain yang diterapkan dalam pengerjaan ini adalah:

- Controller hanya menangani request dan response, sedangkan proses pengolahan data dilakukan oleh Service.
- Pembuatan objek aset menggunakan `AsetFactory` agar sesuai dengan jenis aset dan aturan pada modul core.
- Atribut yang dibutuhkan oleh Factory diperiksa sebelum digunakan agar nilai null atau kosong dapat ditangani dengan baik.
- Repository menggunakan `InMemoryAsetRepository` sesuai ketentuan Minggu 12.

Keputusan tersebut merupakan keputusan teknis dalam implementasi API dan tidak mengubah aturan bisnis utama yang telah ditetapkan dalam `docs/asumsi.md`.

# Kendala dan Solusi

Kendala yang saya temui selama pengerjaan antara lain:

1. **Maven tidak dapat menemukan POM induk project.** 
Saya mengatasinya dengan menjalankan `mvn install -DskipTests` dari folder utama project sebelum menjalankan Spring Boot.
2. **Memahami alur Controller, Service, dan Repository.** 
Saya mengatasinya dengan memisahkan tanggung jawab setiap kelas dan memastikan Controller hanya memanggil Service.
3. **Memastikan endpoint berjalan sesuai ketentuan.** 
Saya mengatasinya dengan melakukan pengujian otomatis dan mencoba setiap endpoint melalui Swagger UI.
4. **Memastikan proses penghapusan berhasil.** 
Saya melakukan request GET kembali setelah DELETE dan memperoleh respons 404 Not Found.

# Refleksi

Jika mengulang pengerjaan ini, saya akan membuat pengujian tambahan untuk setiap jenis aset, termasuk pengujian ketika atribut yang dibutuhkan tidak diisi atau memiliki nilai yang tidak sesuai. Dengan demikian, saya dapat memastikan bahwa API tidak hanya berhasil menangani data yang valid, tetapi juga dapat menangani masukan yang tidak sesuai dengan baik.