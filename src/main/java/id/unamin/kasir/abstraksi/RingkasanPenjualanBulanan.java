
package id.unamin.kasir.abstraksi;

import id.unamin.kasir.implementasi.MediaKeluaran;
import java.util.Locale;

public class RingkasanPenjualanBulanan extends Dokumen {

    private final String bulan;
    private final int tahun;
    private final int jumlahTransaksi;
    private final double totalPenjualan;

    public RingkasanPenjualanBulanan(
            String bulan,
            int tahun,
            int jumlahTransaksi,
            double totalPenjualan,
            MediaKeluaran mediaUtama,
            MediaKeluaran mediaCadangan) {

        super(mediaUtama, mediaCadangan);

        if (bulan == null || bulan.isBlank()) {
            throw new IllegalArgumentException(
                "Nama bulan tidak boleh kosong."
            );
        }

        if (tahun <= 0 || jumlahTransaksi < 0 || totalPenjualan < 0) {
            throw new IllegalArgumentException(
                "Data ringkasan penjualan tidak valid."
            );
        }

        this.bulan = bulan;
        this.tahun = tahun;
        this.jumlahTransaksi = jumlahTransaksi;
        this.totalPenjualan = totalPenjualan;
    }

    @Override
    protected String susunJudul() {
        return "Ringkasan Penjualan Bulanan - "
                + bulan + " " + tahun;
    }

    @Override
    protected String susunIsi() {
        double rataRata = jumlahTransaksi == 0
                ? 0
                : totalPenjualan / jumlahTransaksi;

        return "Periode           : " + bulan + " " + tahun
                + "\nJumlah transaksi  : " + jumlahTransaksi
                + "\nTotal penjualan   : Rp"
                + String.format(Locale.US, "%,.0f", totalPenjualan)
                + "\nRata-rata transaksi: Rp"
                + String.format(Locale.US, "%,.0f", rataRata);
    }
}
