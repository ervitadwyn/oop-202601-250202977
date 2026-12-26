package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.model.JenisAset;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Badan permintaan untuk membuat aset. Atribut yang dipakai bergantung pada jenis:
 * RUANG: kapasitas; LAPTOP: spesifikasi, nomorInventaris; ALAT_LAB: laboratorium, tingkatRisiko.
 *
 * <p>Minggu 13: tambahkan anotasi validasi Jakarta (@NotBlank, @NotNull, dan seterusnya) pada komponen record.
 */
public record AsetRequest(
        @NotNull(message = "Jenis aset wajib dipilih")
        JenisAset jenis,

        @NotBlank(message = "Kode aset tidak boleh kosong")
        String kode,

        @NotBlank(message = "Nama aset tidak boleh kosong")
        String nama,

        @Positive(message = "Kapasitas harus lebih dari 0")
        Integer kapasitas,

        String spesifikasi,

        String nomorInventaris,

        String laboratorium,

        String tingkatRisiko) {
}
