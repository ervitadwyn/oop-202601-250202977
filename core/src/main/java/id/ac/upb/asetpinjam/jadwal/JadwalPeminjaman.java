package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.model.Peminjaman;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Objects;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;


/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /**
     * TODO minggu 7: true jika {@code baru} bentrok dengan peminjaman yang sudah ada untuk ASET YANG SAMA.
     * Definisi "bentrok" di batas waktu (selesai sama dengan mulai) adalah KEPUTUSAN ANDA (docs/asumsi.md).
     */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman lama : daftar) {

            boolean samaAset = lama.getAset().getKode().equals(baru.getAset().getKode());

            boolean waktuBentrok = (baru.getMulai().isBefore(lama.getSelesai())
                    && baru.getSelesai().isAfter(lama.getMulai()));
            if (samaAset && waktuBentrok) {
                return true;
            }
        }

        return false;
    }

    /** TODO minggu 7: semua peminjaman, diurutkan menurut waktu mulai (gunakan Comparator). */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> hasil = new ArrayList<>(daftar);

        hasil.sort(Comparator.comparing(Peminjaman::getMulai));

        return hasil;
    }

    /** TODO minggu 7: peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil = new LinkedHashMap<>();
        for (Peminjaman p : daftar) {
            String kodeAset = p.getAset().getKode();
            hasil.computeIfAbsent(kodeAset, k -> new ArrayList<>()).add(p);
        }
        return hasil;
    }

    /** TODO minggu 7: hapus peminjaman berdasarkan id. True jika ada yang terhapus. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * TODO minggu 9: periksa lalu tambahkan.
     * Bentrok: PeminjamanBentrokException. Peminjam sudah memegang {@link #kuotaLaptop()} laptop yang
     * aktif (status DISETUJUI atau DIPINJAM) dan mengajukan laptop lagi: KuotaHabisException.
     */
    public void ajukan(Peminjaman baru) {

    // 1. Periksa bentrok jadwal pada aset yang sama.
    for (Peminjaman lama : daftar) {

        boolean statusAktif =
                lama.getStatus() == StatusPeminjaman.DIAJUKAN
                || lama.getStatus() == StatusPeminjaman.DISETUJUI
                || lama.getStatus() == StatusPeminjaman.DIPINJAM
                || lama.getStatus() == StatusPeminjaman.TERLAMBAT;

        boolean asetSama = lama.getAset().getKode()
                .equals(baru.getAset().getKode());

        boolean waktuBentrok =
                baru.getMulai().isBefore(lama.getSelesai())
                && baru.getSelesai().isAfter(lama.getMulai());

        if (statusAktif && asetSama && waktuBentrok) {
            throw new PeminjamanBentrokException(
                    baru.getAset().getKode());
        }
    }

    // 2. Periksa kuota jika aset yang diajukan adalah laptop.
    if (baru.getAset().getJenis() == JenisAset.LAPTOP) {

        int jumlahLaptopAktif = 0;

        for (Peminjaman p : daftar) {

            boolean peminjamSama = p.getPeminjam().id()
                    .equals(baru.getPeminjam().id());

            boolean laptop = p.getAset().getJenis()
                    == JenisAset.LAPTOP;

            boolean statusKuotaAktif =
                    p.getStatus() == StatusPeminjaman.DISETUJUI
                    || p.getStatus() == StatusPeminjaman.DIPINJAM;

            if (peminjamSama && laptop && statusKuotaAktif) {
                jumlahLaptopAktif++;
            }
        }

        if (jumlahLaptopAktif >= kuotaLaptop) {
            throw new KuotaHabisException(
                    baru.getPeminjam().id(), kuotaLaptop);
        }
    }

    // 3. Jika semua pemeriksaan lolos, tambahkan peminjaman.
    daftar.add(baru);
}
}
