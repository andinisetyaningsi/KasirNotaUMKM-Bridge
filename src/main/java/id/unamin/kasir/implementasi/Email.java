
package id.unamin.kasir.implementasi;

public class Email implements MediaKeluaran {

    private final String alamatTujuan;

    public Email(String alamatTujuan) {
        if (alamatTujuan == null || alamatTujuan.isBlank()) {
            throw new IllegalArgumentException(
                "Alamat email tujuan tidak boleh kosong."
            );
        }

        this.alamatTujuan = alamatTujuan;
    }

    @Override
    public boolean aktif() {
        return true;
    }

    @Override
    public void tampilkan(String judul, String isi) {
        System.out.println("\n[EMAIL - SIMULASI]");
        System.out.println("Kepada : " + alamatTujuan);
        System.out.println("Subjek : " + judul);
        System.out.println(isi);
        System.out.println("[Email tidak benar-benar dikirim]");
    }

    @Override
    public String nama() {
        return "Email";
    }
}