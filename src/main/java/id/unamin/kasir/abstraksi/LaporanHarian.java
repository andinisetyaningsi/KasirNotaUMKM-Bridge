package id.unamin.kasir.abstraksi;

import id.unamin.kasir.implementasi.MediaKeluaran;

import java.util.Locale;

public class LaporanHarian extends Dokumen {
    private final String tanggal;
    private final int jumlahTransaksi;
    private final double totalPenjualan;

    public LaporanHarian(String tanggal, int jumlahTransaksi, double totalPenjualan,
                         MediaKeluaran mediaUtama, MediaKeluaran mediaCadangan) {
        super(mediaUtama, mediaCadangan);
        this.tanggal = tanggal;
        this.jumlahTransaksi = jumlahTransaksi;
        this.totalPenjualan = totalPenjualan;
    }

    @Override
    protected String susunJudul() {
        return "Laporan Penjualan Harian";
    }

    @Override
    protected String susunIsi() {
        return "Tanggal           : " + tanggal
                + "\nJumlah transaksi  : " + jumlahTransaksi
                + "\nTotal penjualan   : Rp" + String.format(Locale.US, "%,.0f", totalPenjualan);
    }
}
