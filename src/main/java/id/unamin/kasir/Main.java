package id.unamin.kasir;

import id.unamin.kasir.abstraksi.LaporanHarian;
import id.unamin.kasir.abstraksi.NotaUtangPelanggan;
import id.unamin.kasir.abstraksi.StrukPenjualan;
import id.unamin.kasir.factory.MediaKeluaranFactory;
import id.unamin.kasir.implementasi.MediaKeluaran;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        Properties konfigurasi = bacaKonfigurasi();

        MediaKeluaran mediaCadangan = MediaKeluaranFactory.buat(konfigurasi, "media.cadangan");

        StrukPenjualan struk = new StrukPenjualan(
                "TRX-001", "Ibu Sari", "Beras 5 kg, Minyak 2 L", 92000,
                MediaKeluaranFactory.buat(konfigurasi, "media.struk"), mediaCadangan);

        LaporanHarian laporan = new LaporanHarian(
                "25-11-2026", 12, 1850000,
                MediaKeluaranFactory.buat(konfigurasi, "media.laporan"), mediaCadangan);

        NotaUtangPelanggan notaUtang = new NotaUtangPelanggan(
                "UTG-001", "Pak Budi", 250000, 100000,
                MediaKeluaranFactory.buat(konfigurasi, "media.utang"), mediaCadangan);

        System.out.println("========== DEMO PROTOTYPE KASIR UMKM ==========");
        struk.cetak();
        laporan.cetak();
        notaUtang.cetak();

        // Demo pergantian implementor saat program berjalan.
        System.out.println("\n========== DEMO GANTI MEDIA SAAT RUNTIME ==========");
        struk.setMediaKeluaran(MediaKeluaranFactory.buat(konfigurasi, "media.laporan"));
        struk.cetak();

        // Demo fallback: printer dibuat tidak aktif melalui konfigurasi simulasi.
        System.out.println("\n========== DEMO FALLBACK ==========");
        Properties konfigurasiPrinterPadam = new Properties();
        konfigurasiPrinterPadam.putAll(konfigurasi);
        konfigurasiPrinterPadam.setProperty("printer.aktif", "false");
        struk.setMediaKeluaran(
                MediaKeluaranFactory.buat(konfigurasiPrinterPadam, "media.struk"));
        struk.cetak();
    }

    private static Properties bacaKonfigurasi() {
        Properties konfigurasi = new Properties();
        try (InputStream input = Main.class.getResourceAsStream("/config.properties")) {
            if (input == null) {
                throw new IllegalStateException("File config.properties tidak ditemukan.");
            }
            konfigurasi.load(input);
            return konfigurasi;
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membaca config.properties.", e);
        }
    }
}
