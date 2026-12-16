# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
Saya membuat REST API menggunakan Spring Boot untuk mengelola data aset pada aplikasi Aset Pinjam. Saya mengimplementasikan fitur menambahkan aset, menampilkan seluruh aset, mencari aset berdasarkan kode, dan menghapus aset. Saya juga menghubungkan Controller dengan Service dan Repository, serta menggunakan AsetFactory dari modul core untuk membuat objek aset. Setelah implementasi selesai, saya menjalankan pengujian otomatis dan mencoba endpoint secara langsung melalui Swagger UI.

## Keputusan desain
Saya menggunakan pembagian tugas antara Controller, Service, dan Repository agar kode lebih terstruktur. Controller bertugas menerima request dan memberikan response, sedangkan Service menangani proses pengolahan data aset. Untuk membuat objek aset, saya menggunakan AsetFactory dengan menyesuaikan atribut berdasarkan jenis aset, yaitu RUANG, LAPTOP, dan ALAT_LAB. Atribut yang tidak boleh kosong diperiksa terlebih dahulu sebelum digunakan oleh Factory. Repository yang digunakan adalah InMemoryAsetRepository sesuai ketentuan tugas.

## Kendala
Kendala yang saya temui adalah ketika menjalankan Spring Boot API menggunakan perintah mvn -pl api spring-boot:run. Maven tidak dapat menemukan POM induk project pada repositori lokal. Saya mengatasinya dengan menjalankan mvn install -DskipTests dari folder utama project terlebih dahulu. Setelah proses instalasi berhasil, Spring Boot dapat dijalankan dan Swagger UI berhasil dibuka pada port 8080. Saya juga melakukan pengujian manual untuk memastikan aset yang dihapus benar-benar tidak ditemukan lagi.

## Bukti Pengujian Manual (Swagger UI)

Pengujian REST API dilakukan secara manual melalui Swagger UI pada alamat `http://localhost:8080/swagger-ui.html`.

1. POST `/api/aset` berhasil menambahkan aset dengan respons 201 Created.
2. GET `/api/aset` berhasil menampilkan daftar aset.
3. DELETE `/api/aset/{kode}` berhasil menghapus aset dengan respons 204 No Content.
4. GET `/api/aset/{kode}` setelah penghapusan menghasilkan 404 Not Found, yang menunjukkan bahwa aset sudah tidak ditemukan.

**Dokumentasi screenshot:**

![Pengujian POST](Screenshot_C/Screenshot_Swagger_Minggu12_POST.png)

![Pengujian GET](Screenshot_C/Screenshot_Swagger_Minggu12_GET.png)

![Pengujian DELETE](Screenshot_C/Screenshot_Swagger_Minggu12_DELETE.png)

![Pengujian 404 Not Found](Screenshot_C/Screenshot_Swagger_Minggu12_404.png)

## Penggunaan AI
- Alat yang dipakai: Chatgpt
- Bagian yang dibantu AI: bantuan memahami proses menjalankan Spring Boot dan pengujian melalui Swagger UI
- Prompt utama: Mengapa Spring Boot API tidak dapat dijalankan dan bagaimana cara mengatasinya?
- Yang saya ubah atau tolak dari saran AI, dan alasannya:Saya menyesuaikan kode yang diberikan dengan struktur package, class, dan method yang sudah tersedia pada project. Saya juga menjalankan pengujian untuk memastikan implementasi sesuai dengan ketentuan tugas.
- Satu hal yang saya pahami lebih baik sekarang: Saya memahami alur kerja REST API, yaitu request diterima oleh Controller, diproses oleh Service, kemudian berinteraksi dengan Repository. Saya juga memahami penggunaan HTTP status code seperti 201 Created, 200 OK, 204 No Content, dan 404 Not Found.
