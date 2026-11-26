package id.unamin.kasir.implementasi;

public class BerkasPdf implements MediaKeluaran {
    @Override
    public boolean aktif() {
        return true;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("\n[BERKAS PDF - SIMULASI]");
        System.out.println("Simulasi membuat dokumen: " + judul);
        System.out.println(isi);
        System.out.println("[Selesai simulasi PDF]");
    }

    @Override
    public String nama() {
        return "Berkas PDF";
    }
}
