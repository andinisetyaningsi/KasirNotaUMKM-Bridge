package id.unamin.kasir.implementasi;

/**
 * Implementor pada Bridge Pattern.
 * Antarmuka ini hanya berisi operasi umum dan tidak mengenal jenis dokumen.
 */
public interface MediaKeluaran {
    boolean aktif();

    void tampilkan(String judul, String isi);

    String nama();
}
