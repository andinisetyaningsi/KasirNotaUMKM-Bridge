package id.unamin.kasir.abstraksi;

import id.unamin.kasir.implementasi.MediaKeluaran;
import java.util.Objects;

/**
 * Abstraction pada Bridge Pattern.
 * Dokumen menerima implementor dari luar dan dapat menggantinya saat runtime.
 */
public abstract class Dokumen {
    private MediaKeluaran mediaUtama;
    private final MediaKeluaran mediaCadangan;

    protected Dokumen(MediaKeluaran mediaUtama, MediaKeluaran mediaCadangan) {
        this.mediaUtama = Objects.requireNonNull(mediaUtama, "Media utama tidak boleh null");
        this.mediaCadangan = Objects.requireNonNull(mediaCadangan, "Media cadangan tidak boleh null");
    }

    public final void setMediaKeluaran(MediaKeluaran mediaBaru) {
        this.mediaUtama = Objects.requireNonNull(mediaBaru, "Media baru tidak boleh null");
    }

    public final void cetak() {
        String judul = susunJudul();
        String isi = susunIsi();

        try {
            if (!mediaUtama.aktif()) {
                throw new IllegalStateException("Media utama tidak aktif.");
            }
            mediaUtama.tampilkan(judul, isi);
        } catch (RuntimeException kesalahan) {
            if (!mediaCadangan.aktif()) {
                throw new IllegalStateException(
                        "Media utama gagal dan media cadangan juga tidak aktif.", kesalahan);
            }

            System.out.println("\n[FALLBACK] " + mediaUtama.nama()
                    + " gagal. Beralih ke " + mediaCadangan.nama() + ".");
            mediaCadangan.tampilkan(judul, isi);
        }
    }

    protected abstract String susunJudul();

    protected abstract String susunIsi();
}
