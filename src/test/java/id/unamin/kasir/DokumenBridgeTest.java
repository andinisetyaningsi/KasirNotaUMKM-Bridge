package id.unamin.kasir;

import id.unamin.kasir.abstraksi.LaporanHarian;
import id.unamin.kasir.abstraksi.NotaUtangPelanggan;
import id.unamin.kasir.abstraksi.StrukPenjualan;
import id.unamin.kasir.implementasi.MediaKeluaran;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DokumenBridgeTest {
    @Test
    void strukMemuatNomorTransaksi() {
        MediaTiruan media = new MediaTiruan(true);
        StrukPenjualan struk = new StrukPenjualan(
                "TRX-010", "Andi", "Kopi 2", 20000, media, new MediaTiruan(true));

        struk.cetak();

        assertTrue(media.hasil.contains("TRX-010"));
        assertTrue(media.hasil.contains("Rp20,000"));
    }

    @Test
    void laporanHarianMemuatJumlahTransaksi() {
        MediaTiruan media = new MediaTiruan(true);
        LaporanHarian laporan = new LaporanHarian(
                "25-11-2026", 8, 450000, media, new MediaTiruan(true));

        laporan.cetak();

        assertTrue(media.hasil.contains("Jumlah transaksi  : 8"));
    }

    @Test
    void notaUtangMenghitungSisaUtang() {
        MediaTiruan media = new MediaTiruan(true);
        NotaUtangPelanggan nota = new NotaUtangPelanggan(
                "UTG-002", "Siti", 300000, 125000, media, new MediaTiruan(true));

        nota.cetak();

        assertTrue(media.hasil.contains("Sisa utang    : Rp175,000"));
    }

    @Test
    void fallbackDigunakanSaatMediaUtamaTidakAktif() {
        MediaTiruan utama = new MediaTiruan(false);
        MediaTiruan cadangan = new MediaTiruan(true);
        StrukPenjualan struk = new StrukPenjualan(
                "TRX-011", "Rina", "Gula 1 kg", 18000, utama, cadangan);

        struk.cetak();

        assertNull(utama.hasil);
        assertNotNull(cadangan.hasil);
        assertTrue(cadangan.hasil.contains("TRX-011"));
    }

    @Test
    void implementorDapatDigantiSaatRuntime() {
        MediaTiruan pertama = new MediaTiruan(true);
        MediaTiruan kedua = new MediaTiruan(true);
        StrukPenjualan struk = new StrukPenjualan(
                "TRX-012", "Dina", "Teh 1", 5000, pertama, new MediaTiruan(true));

        struk.setMediaKeluaran(kedua);
        struk.cetak();

        assertNull(pertama.hasil);
        assertNotNull(kedua.hasil);
    }

    private static class MediaTiruan implements MediaKeluaran {
        private final boolean aktif;
        private String hasil;

        private MediaTiruan(boolean aktif) {
            this.aktif = aktif;
        }

        @Override
        public boolean aktif() {
            return aktif;
        }

        @Override
        public void tampilkan(String judul, String isi) {
            hasil = judul + "\n" + isi;
        }

        @Override
        public String nama() {
            return "Media Tiruan";
        }
    }
}
