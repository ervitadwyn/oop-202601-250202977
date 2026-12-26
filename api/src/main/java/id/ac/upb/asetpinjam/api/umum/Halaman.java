
package id.ac.upb.asetpinjam.api.umum;

import java.util.List;

/**
 * Representasi data halaman menggunakan Generics.
 *
 * @param <T> tipe data yang disimpan dalam halaman.
 */
public record Halaman<T>(
        List<T> isi,
        int halaman,
        int ukuran,
        long total) {

    public Halaman {
        isi = List.copyOf(isi);

        if (halaman < 0) {
            throw new IllegalArgumentException(
                    "Nomor halaman tidak boleh negatif");
        }

        if (ukuran <= 0) {
            throw new IllegalArgumentException(
                    "Ukuran halaman harus lebih dari 0");
        }

        if (total < 0) {
            throw new IllegalArgumentException(
                    "Total data tidak boleh negatif");
        }
    }
}
