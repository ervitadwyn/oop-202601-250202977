package id.ac.upb.asetpinjam.factory;

import java.util.Locale;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */    /**
     * TODO minggu 10: buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
public final class AsetFactory {

    private AsetFactory() {
    }

    public static Aset buat(
            JenisAset jenis,
            String kode,
            String nama,
            String... atribut) {

        if (jenis == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null");
        }

        if (kode == null || kode.isBlank()) {
            throw new IllegalArgumentException("Kode aset tidak boleh kosong");
        }

        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama aset tidak boleh kosong");
        }

        if (atribut == null) {
            throw new IllegalArgumentException("Atribut tidak boleh null");
        }

        switch (jenis) {

            case RUANG:
                if (atribut.length != 1) {
                    throw new IllegalArgumentException(
                            "Ruang harus memiliki 1 atribut: kapasitas");
                }

                try {
                    int kapasitas = Integer.parseInt(atribut[0].trim());

                    if (kapasitas <= 0) {
                        throw new IllegalArgumentException(
                                "Kapasitas harus lebih dari 0");
                    }

                    return new Ruang(kode.trim(), nama.trim(), kapasitas);

                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                            "Kapasitas harus berupa angka", e);
                }

            case LAPTOP:
                if (atribut.length != 2) {
                    throw new IllegalArgumentException(
                            "Laptop harus memiliki 2 atribut: spesifikasi, nomorInventaris");
                }

                if (atribut[0] == null || atribut[0].isBlank()
                        || atribut[1] == null || atribut[1].isBlank()) {
                    throw new IllegalArgumentException(
                            "Spesifikasi dan nomor inventaris wajib diisi");
                }

                return new Laptop(
                        kode.trim(),
                        nama.trim(),
                        atribut[0].trim(),
                        atribut[1].trim());

            case ALAT_LAB:
                if (atribut.length != 2) {
                    throw new IllegalArgumentException(
                            "Alat Lab harus memiliki 2 atribut: laboratorium, tingkatRisiko");
                }

                if (atribut[0] == null || atribut[0].isBlank()
                        || atribut[1] == null || atribut[1].isBlank()) {
                    throw new IllegalArgumentException(
                            "Laboratorium dan tingkat risiko wajib diisi");
                }

                try {
                    TingkatRisiko risiko = TingkatRisiko.valueOf(
                            atribut[1].trim().toUpperCase(Locale.ROOT));

                    return new AlatLab(
                            kode.trim(),
                            nama.trim(),
                            atribut[0].trim(),
                            risiko);

                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException(
                            "Tingkat risiko tidak valid: " + atribut[1].trim(), e);
                }

            default:
                throw new IllegalArgumentException(
                        "Jenis aset tidak dikenal: " + jenis);
        }
    }
}
