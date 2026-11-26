package id.unamin.kasir.abstraksi;

import id.unamin.kasir.implementasi.MediaKeluaran;

import java.util.Locale;

public class StrukPenjualan extends Dokumen {
    private final String nomorTransaksi;
    private final String namaPelanggan;
    private final String daftarBarang;
    private final double totalBelanja;

    public StrukPenjualan(String nomorTransaksi, String namaPelanggan,
                          String daftarBarang, double totalBelanja,
                          MediaKeluaran mediaUtama, MediaKeluaran mediaCadangan) {
        super(mediaUtama, mediaCadangan);
        this.nomorTransaksi = nomorTransaksi;
        this.namaPelanggan = namaPelanggan;
        this.daftarBarang = daftarBarang;
        this.totalBelanja = totalBelanja;
    }

    @Override
    protected String susunJudul() {
        return "Struk Penjualan - " + nomorTransaksi;
    }

    @Override
    protected String susunIsi() {
        return "No. Transaksi : " + nomorTransaksi
                + "\nPelanggan     : " + namaPelanggan
                + "\nBarang        : " + daftarBarang
                + "\nTotal         : Rp" + String.format(Locale.US, "%,.0f", totalBelanja);
    }
}
