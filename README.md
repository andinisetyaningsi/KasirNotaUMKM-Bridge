# Prototype Kasir dan Nota UMKM — Bridge Pattern

Prototype ini merupakan simulasi untuk tugas PBO. Program memperlihatkan pemisahan jenis dokumen dengan media keluaran menggunakan Bridge Pattern. Tidak ada printer, layanan PDF, atau WhatsApp sungguhan yang dihubungkan; seluruh keluaran disimulasikan melalui `System.out`.

## Variasi Tema 4

**Refined Abstraction:**
- `StrukPenjualan`
- `LaporanHarian`
- `NotaUtangPelanggan`

**Concrete Implementor:**
- `PrinterThermal58mm`
- `BerkasPdf`
- `WhatsApp`

## Menjalankan Java

Gunakan Java 21 dan Maven.

```bash
mvn test
mvn package
java -cp target/classes id.unamin.kasir.Main
```

Konfigurasi media utama dan cadangan berada di `src/main/resources/config.properties`.

## Menjalankan port Python

Gunakan Python 3.10 atau lebih baru.

```bash
python python/main.py
```

## Pengujian

Lima pengujian JUnit 5 memeriksa isi struk, laporan harian, perhitungan sisa utang, fallback, dan pergantian implementor saat runtime.
