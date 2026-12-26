package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;

import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Minggu 12: logika aplikasi di antara controller dan repository.
 * Gunakan AsetFactory dari modul core untuk membuat objek aset (jangan membuat sendiri per jenis di sini).
 */
@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    /**
     * TODO minggu 12: buat aset dari permintaan lalu simpan.
     * Minggu 13: kode yang sudah ada melempar AsetSudahAdaException.
     */
    public AsetResponse buat(AsetRequest permintaan) {

        if (permintaan == null) {
            throw new IllegalArgumentException(
                    "Permintaan aset tidak boleh null");
        }

        String kode = wajib(permintaan.kode(), "Kode aset");
        String nama = wajib(permintaan.nama(), "Nama aset");

        JenisAset jenis = permintaan.jenis();

        if (jenis == null) {
            throw new IllegalArgumentException(
                    "Jenis aset tidak boleh null");
        }

        if (repository.cariByKode(kode).isPresent()) {
            throw new AsetSudahAdaException(kode);
        }

        Aset aset;

        switch (jenis) {

            case RUANG:
                if (permintaan.kapasitas() == null) {
                    throw new IllegalArgumentException(
                            "Kapasitas ruang tidak boleh null");
                }

                aset = AsetFactory.buat(
                        jenis,
                        kode,
                        nama,
                        String.valueOf(permintaan.kapasitas()));
                break;

            case LAPTOP:
                aset = AsetFactory.buat(
                        jenis,
                        kode,
                        nama,
                        wajib(permintaan.spesifikasi(), "Spesifikasi"),
                        wajib(permintaan.nomorInventaris(), "Nomor inventaris"));
                break;

            case ALAT_LAB:
                aset = AsetFactory.buat(
                        jenis,
                        kode,
                        nama,
                        wajib(permintaan.laboratorium(), "Laboratorium"),
                        wajib(permintaan.tingkatRisiko(), "Tingkat risiko"));
                break;

            default:
                throw new IllegalArgumentException(
                        "Jenis aset tidak dikenal");
        }

        repository.simpan(aset);

        return AsetResponse.dari(aset);
    }

    public AsetResponse cari(String kode) {

        Aset aset = repository.cariByKode(kode)
                .orElseThrow(() -> new AsetTidakDitemukanException(kode));

        return AsetResponse.dari(aset);
    }

    public List<AsetResponse> semua() {

        return repository.semua()
                .stream()
                .map(AsetResponse::dari)
                .toList();
    }

    public void hapus(String kode) {

        boolean berhasil = repository.hapus(kode);

        if (!berhasil) {
            throw new AsetTidakDitemukanException(kode);
        }
    }

    private String wajib(String nilai, String namaAtribut) {

        if (nilai == null || nilai.isBlank()) {
            throw new IllegalArgumentException(
                    namaAtribut + " tidak boleh kosong");
        }

        return nilai.trim();
    }
}