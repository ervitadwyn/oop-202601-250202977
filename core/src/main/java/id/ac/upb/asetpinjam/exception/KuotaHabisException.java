package id.ac.upb.asetpinjam.exception;

/** Minggu 9: kuota peminjaman peminjam sudah habis. Pesan harus menyebut peminjam dan kuotanya. */
/** Exception ketika kuota laptop peminjam sudah habis. */
public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Kuota laptop peminjam " + idPeminjam
                + " sudah habis. Batas kuota: " + kuota);
    }
}