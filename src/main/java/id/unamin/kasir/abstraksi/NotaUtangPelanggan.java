package id.unamin.kasir.abstraksi;

import id.unamin.kasir.implementasi.MediaKeluaran;

import java.util.Locale;

public class NotaUtangPelanggan extends Dokumen {
    private final String nomorNota;
    private final String namaPelanggan;
    private final double totalBelanja;
    private final double jumlahDibayar;

    public NotaUtangPelanggan(String nomorNota, String namaPelanggan,
                              double totalBelanja, double jumlahDibayar,
                              MediaKeluaran mediaUtama, MediaKeluaran mediaCadangan) {
        super(mediaUtama, mediaCadangan);
        this.nomorNota = nomorNota;
        this.namaPelanggan = namaPelanggan;
        this.totalBelanja = totalBelanja;
        this.jumlahDibayar = jumlahDibayar;
    }

    @Override
    protected String susunJudul() {
        return "Nota Utang Pelanggan - " + nomorNota;
    }

    @Override
    protected String susunIsi() {
        double sisaUtang = Math.max(0, totalBelanja - jumlahDibayar);
        return "No. Nota      : " + nomorNota
                + "\nPelanggan     : " + namaPelanggan
                + "\nTotal belanja : Rp" + String.format(Locale.US, "%,.0f", totalBelanja)
                + "\nDibayar       : Rp" + String.format(Locale.US, "%,.0f", jumlahDibayar)
                + "\nSisa utang    : Rp" + String.format(Locale.US, "%,.0f", sisaUtang);
    }
}
