package id.unamin.kasir.implementasi;

public class PrinterThermal58mm implements MediaKeluaran {
    private final boolean aktif;

    public PrinterThermal58mm(boolean aktif) {
        this.aktif = aktif;
    }

    @Override
    public boolean aktif() {
        return aktif;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        if (!aktif) {
            throw new IllegalStateException("Printer thermal sedang tidak aktif.");
        }

        System.out.println("\n[PRINTER THERMAL 58 MM - SIMULASI]");
        System.out.println("================================");
        System.out.println(potong(judul, 32));
        System.out.println("--------------------------------");
        System.out.println(isi);
        System.out.println("================================");
    }

    private String potong(String teks, int batas) {
        return teks.length() <= batas ? teks : teks.substring(0, batas);
    }

    @Override
    public String nama() {
        return "Printer Thermal 58 mm";
    }
}
