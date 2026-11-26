package id.unamin.kasir.factory;

import id.unamin.kasir.implementasi.BerkasPdf;
import id.unamin.kasir.implementasi.MediaKeluaran;
import id.unamin.kasir.implementasi.PrinterThermal58mm;
import id.unamin.kasir.implementasi.WhatsApp;
import java.util.Locale;
import java.util.Properties;

/** Factory membaca pilihan media dari config.properties. */
public final class MediaKeluaranFactory {
    private MediaKeluaranFactory() {
    }

    public static MediaKeluaran buat(Properties konfigurasi, String kunciMedia) {
        String pilihan = konfigurasi.getProperty(kunciMedia, "PRINTER")
                .trim()
                .toUpperCase(Locale.ROOT);

        return switch (pilihan) {
            case "PRINTER" -> new PrinterThermal58mm(
                    Boolean.parseBoolean(konfigurasi.getProperty("printer.aktif", "true")));
            case "PDF" -> new BerkasPdf();
            case "WHATSAPP" -> new WhatsApp();
            default -> throw new IllegalArgumentException(
                    "Media keluaran tidak dikenal pada " + kunciMedia + ": " + pilihan);
        };
    }
}
