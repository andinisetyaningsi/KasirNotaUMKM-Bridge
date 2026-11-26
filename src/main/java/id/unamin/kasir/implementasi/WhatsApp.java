package id.unamin.kasir.implementasi;

public class WhatsApp implements MediaKeluaran {
    @Override
    public boolean aktif() {
        return true;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("\n[WHATSAPP - SIMULASI PENGIRIMAN]");
        System.out.println("Pesan: " + judul);
        System.out.println(isi);
        System.out.println("[Pesan tidak benar-benar dikirim]");
    }

    @Override
    public String nama() {
        return "WhatsApp";
    }
}
