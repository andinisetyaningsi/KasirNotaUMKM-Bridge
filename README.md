# Implementasi Bridge Pattern pada Sistem Kasir dan Nota UMKM

Repositori ini berisi prototype **Sistem Kasir dan Nota UMKM** untuk tugas mata kuliah Pemrograman Berorientasi Objek. Prototype menerapkan **Bridge Pattern** untuk memisahkan jenis dokumen transaksi dari media yang digunakan untuk menampilkan dokumen. Dengan pemisahan tersebut, jenis dokumen dan media keluaran dapat dikembangkan secara terpisah tanpa membuat kelas untuk setiap kombinasi dokumen dan media.

> **Catatan:** Seluruh keluaran pada prototype masih berupa simulasi melalui konsol. Program belum terhubung dengan printer thermal, pembuat berkas PDF, layanan WhatsApp, layanan Email, maupun basis data sungguhan.

Link Video Demo (Google Drive): https://drive.google.com/file/d/1rIN4E6wIE3DhaMxbl3McmnCEwRydMZok/view?usp=drive_link
 
## Fitur Prototype

- Membuat **struk penjualan** yang berisi nomor transaksi, nama pelanggan, daftar barang, dan total belanja.
- Membuat **laporan harian** yang berisi tanggal, jumlah transaksi, dan total penjualan.
- Membuat **nota utang pelanggan** yang berisi nomor nota, pelanggan, total belanja, jumlah pembayaran, dan sisa utang.
- Menampilkan dokumen melalui tiga media awal: **Printer Thermal 58 mm**, **Berkas PDF (simulasi)**, dan **WhatsApp (simulasi)**.
- Memilih media utama dan media cadangan melalui `config.properties` menggunakan `MediaKeluaranFactory`.
- Mengganti media keluaran saat program berjalan melalui `setMediaKeluaran()`.
- Mengalihkan keluaran ke media cadangan (*fallback*) ketika media utama tidak aktif atau mengalami `RuntimeException`.
- Menunjukkan perluasan Bridge Pattern melalui penambahan `Email` sebagai Concrete Implementor dan `RingkasanPenjualanBulanan` sebagai Refined Abstraction.
- Menyediakan porting sebagian implementasi ke Python menggunakan `abc.ABC`.

## Teknologi

| Teknologi | Penggunaan |
|---|---|
| Java 21 | Implementasi utama sistem |
| JUnit 5 | Pengujian unit Java |
| Python 3.13.7 | Porting sebagian Bridge Pattern |
| `abc.ABC` | Abstraksi pada implementasi Python |
| PowerShell | Contoh perintah kompilasi dan eksekusi pada Windows |

## Struktur Repositori

```text
KasirNotaUMKM-Bridge/
├── lib/                                  # JAR JUnit Platform Console Standalone
├── python/
│   └── main.py                           # Porting sebagian Bridge Pattern
├── src/
│   ├── main/
│   │   ├── java/id/unamin/kasir/
│   │   │   ├── abstraksi/
│   │   │   │   ├── Dokumen.java
│   │   │   │   ├── StrukPenjualan.java
│   │   │   │   ├── LaporanHarian.java
│   │   │   │   ├── NotaUtangPelanggan.java
│   │   │   │   └── RingkasanPenjualanBulanan.java
│   │   │   ├── factory/
│   │   │   │   └── MediaKeluaranFactory.java
│   │   │   ├── implementasi/
│   │   │   │   ├── MediaKeluaran.java
│   │   │   │   ├── PrinterThermal58mm.java
│   │   │   │   ├── BerkasPdf.java
│   │   │   │   ├── WhatsApp.java
│   │   │   │   └── Email.java
│   │   │   ├── Main.java
│   │   │   └── DemoPerluasan.java
│   │   └── resources/
│   │       └── config.properties
│   └── test/java/id/unamin/kasir/
│       └── DokumenBridgeTest.java
├── pom.xml
└── README.md
```

## Gambaran Penerapan Bridge Pattern

Sistem memiliki dua hierarki yang dihubungkan melalui antarmuka `MediaKeluaran`:

- **Abstraction (`Dokumen`)** menyusun judul dan isi berdasarkan jenis dokumen serta mengatur proses keluaran dan fallback.
- **Refined Abstraction** berisi variasi dokumen, yaitu `StrukPenjualan`, `LaporanHarian`, `NotaUtangPelanggan`, dan kelas perluasan `RingkasanPenjualanBulanan`.
- **Implementor (`MediaKeluaran`)** menetapkan operasi umum `aktif()`, `tampilkan(judul, isi)`, dan `nama()`.
- **Concrete Implementor** menyediakan perilaku media keluaran, yaitu `PrinterThermal58mm`, `BerkasPdf`, `WhatsApp`, dan kelas perluasan `Email`.

### Diagram Kelas

```mermaid
classDiagram
    class Dokumen {
        <<abstract>>
        -MediaKeluaran mediaUtama
        -MediaKeluaran mediaCadangan
        +cetak() void
        +setMediaKeluaran(mediaBaru) void
        #susunJudul() String
        #susunIsi() String
    }

    class StrukPenjualan
    class LaporanHarian
    class NotaUtangPelanggan
    class RingkasanPenjualanBulanan

    class MediaKeluaran {
        <<interface>>
        +aktif() boolean
        +tampilkan(judul, isi) void
        +nama() String
    }

    class PrinterThermal58mm
    class BerkasPdf
    class WhatsApp
    class Email
    class MediaKeluaranFactory {
        +buat(konfigurasi, kunciMedia) MediaKeluaran
    }

    Dokumen <|-- StrukPenjualan
    Dokumen <|-- LaporanHarian
    Dokumen <|-- NotaUtangPelanggan
    Dokumen <|-- RingkasanPenjualanBulanan

    MediaKeluaran <|.. PrinterThermal58mm
    MediaKeluaran <|.. BerkasPdf
    MediaKeluaran <|.. WhatsApp
    MediaKeluaran <|.. Email

    Dokumen --> MediaKeluaran : media utama dan cadangan
    MediaKeluaranFactory ..> MediaKeluaran : membuat media awal
```

`MediaKeluaranFactory` pada implementasi awal membuat tiga media yang dipilih melalui konfigurasi: Printer Thermal, PDF, dan WhatsApp. `Email` ditambahkan sebagai Concrete Implementor pada tahap perluasan dan digunakan langsung oleh `DemoPerluasan`, bukan sebagai pilihan pada factory awal.

### Diagram Alur Fallback

Diagram berikut menunjukkan alur ketika printer thermal sebagai media utama tidak aktif. Sistem memeriksa media cadangan dan meneruskan dokumen melalui WhatsApp jika media cadangan tersedia.

```mermaid
sequenceDiagram
    actor Pengguna
    participant Main
    participant Factory as MediaKeluaranFactory
    participant Dokumen
    participant Printer as PrinterThermal58mm
    participant WA as WhatsApp

    Pengguna->>Main: Menjalankan program
    Main->>Factory: Membuat media berdasarkan konfigurasi
    Factory-->>Main: Objek media utama dan cadangan
    Main->>Dokumen: Membuat objek dokumen
    Main->>Dokumen: cetak()
    Dokumen->>Printer: aktif()
    Printer-->>Dokumen: false / tidak aktif
    Dokumen->>WA: aktif()
    WA-->>Dokumen: true / aktif
    Dokumen->>WA: tampilkan(judul, isi)
    WA-->>Dokumen: Menampilkan keluaran simulasi
    Dokumen-->>Main: Proses selesai
```

## Konfigurasi Media

Pengaturan media berada pada `src/main/resources/config.properties`. Nilai konfigurasi awal yang digunakan dalam laporan adalah:

```properties
media.struk=PRINTER
media.laporan=PDF
media.utang=WHATSAPP
media.cadangan=WHATSAPP
printer.aktif=true
```

| Kunci | Fungsi |
|---|---|
| `media.struk` | Menentukan media utama struk penjualan. |
| `media.laporan` | Menentukan media utama laporan harian. |
| `media.utang` | Menentukan media utama nota utang pelanggan. |
| `media.cadangan` | Menentukan media cadangan ketika media utama gagal. |
| `printer.aktif` | Mengatur status printer thermal untuk simulasi. Ubah menjadi `false` untuk menyimulasikan printer tidak aktif. |

Nilai media yang dikenali oleh factory awal adalah `PRINTER`, `PDF`, dan `WHATSAPP`. Jika nilai konfigurasi tidak dikenali, factory menghasilkan `IllegalArgumentException`.

## Persyaratan Menjalankan

- **JDK 21** untuk mengompilasi dan menjalankan implementasi Java.
- **Python 3.13.7** untuk menjalankan porting Python sebagaimana lingkungan yang dicatat dalam laporan.
- **JUnit Platform Console Standalone** yang tersedia di folder `lib` untuk mengompilasi dan menjalankan pengujian JUnit 5 secara manual.
- PowerShell atau terminal lain yang mendukung perintah Java dan Python.

## Cara Menjalankan

Jalankan perintah dari direktori utama repositori (`KasirNotaUMKM-Bridge`). Contoh perintah berikut menggunakan PowerShell pada Windows.

### 1. Kompilasi dan Menjalankan Program Java

Kompilasi seluruh berkas sumber Java:

```powershell
$sourceFiles = Get-ChildItem .\src\main\java -Recurse -Filter *.java |
    ForEach-Object { $_.FullName }

New-Item -ItemType Directory -Force .\out | Out-Null
javac -d .\out $sourceFiles
```

Jalankan program utama. Folder `src/main/resources` disertakan pada classpath agar `Main` dapat membaca `config.properties`:

```powershell
java -cp ".\out;.\src\main\resources" id.unamin.kasir.Main
```

### 2. Menjalankan Demonstrasi Perluasan

Setelah kompilasi Java pada langkah sebelumnya, jalankan:

```powershell
java -cp ".\out;.\src\main\resources" id.unamin.kasir.DemoPerluasan
```

Demonstrasi ini menggunakan `Email` sebagai media utama dan WhatsApp sebagai media cadangan untuk menampilkan `RingkasanPenjualanBulanan`. Keduanya tetap berupa simulasi konsol.

### 3. Menjalankan Porting Python

Dari direktori utama repositori, jalankan:

```powershell
python .\python\main.py
```

Porting Python mencakup satu abstraksi dokumen (`Dokumen`), satu Refined Abstraction (`StrukPenjualan`), satu Implementor (`MediaKeluaran`), dan dua Concrete Implementor (`PrinterThermal` dan `WhatsApp`). Printer dibuat tidak aktif pada demonstrasi sehingga keluaran dialihkan ke WhatsApp. Pesan tidak benar-benar dikirim.

### 4. Menjalankan Pengujian JUnit 5

Pengujian yang dilaporkan dilakukan secara manual menggunakan `javac` dan JUnit Platform Console Standalone dari folder `lib`. Maven tidak digunakan pada lingkungan pengembangan yang dicatat dalam laporan karena perintah `mvn` belum tersedia, meskipun `pom.xml` tetap disertakan pada repositori.

Temukan JAR JUnit, lalu kompilasi kelas pengujian:

```powershell
$junitJar = Get-ChildItem .\lib -Filter "junit-platform-console-standalone-*.jar" |
    Select-Object -First 1

if ($null -eq $junitJar) {
    throw "JAR junit-platform-console-standalone tidak ditemukan di folder lib."
}

$testFiles = Get-ChildItem .\src\test\java -Recurse -Filter *.java |
    ForEach-Object { $_.FullName }

New-Item -ItemType Directory -Force .\out-test | Out-Null
javac -cp ".\out;$($junitJar.FullName)" -d .\out-test $testFiles
```

Jalankan seluruh pengujian yang ditemukan pada classpath:

```powershell
java -jar $junitJar.FullName execute --class-path ".\out;.\out-test" --scan-class-path
```

> Jika nama JAR di folder `lib` berbeda, periksa nama berkasnya dan pastikan berkas tersebut merupakan JUnit Platform Console Standalone. Perintah di atas ditujukan untuk JAR Console Standalone yang mendukung subperintah `execute`.

## Contoh Data Demonstrasi

Data contoh berikut sesuai dengan demonstrasi yang dijelaskan dalam laporan:

| Dokumen | Data contoh | Media keluaran |
|---|---|---|
| Struk penjualan | TRX-001, pelanggan Ibu Sari, barang Beras 5 kg dan Minyak 2 L, total Rp92.000 | Printer Thermal 58 mm |
| Laporan harian | 25-11-2026, 12 transaksi, total Rp1.850.000 | PDF (simulasi) |
| Nota utang | UTG-001, pelanggan Pak Budi, total Rp250.000, dibayar Rp100.000, sisa Rp150.000 | WhatsApp (simulasi) |
| Ringkasan penjualan bulanan | November 2026, 30 transaksi, total Rp4.500.000, rata-rata Rp150.000 | Email (simulasi) |

Program utama juga memperlihatkan pergantian media utama struk dari Printer Thermal menjadi PDF saat runtime. Pada demonstrasi fallback, printer thermal dibuat tidak aktif dan keluaran struk dialihkan ke WhatsApp.

## Hasil Pengujian

Lima pengujian unit JUnit 5 yang dicatat pada laporan final berhasil dijalankan dengan hasil **5 pengujian berhasil dan 0 pengujian gagal**.

| No. | Nama pengujian | Hal yang diperiksa | Hasil |
|---:|---|---|---|
| 1 | `strukMemuatNomorTransaksi()` | Struk memuat nomor transaksi TRX-010 dan total Rp20.000. | Lulus |
| 2 | `laporanHarianMemuatJumlahTransaksi()` | Laporan harian memuat 8 transaksi. | Lulus |
| 3 | `notaUtangMenghitungSisaUtang()` | Sisa utang Rp175.000 dari total Rp300.000 dan pembayaran Rp125.000. | Lulus |
| 4 | `fallbackDigunakanSaatMediaUtamaTidakAktif()` | Media cadangan menerima dokumen ketika media utama tidak aktif. | Lulus |
| 5 | `implementorDapatDigantiSaatRuntime()` | Keluaran diterima media kedua setelah `setMediaKeluaran()`. | Lulus |

## Perluasan Sistem

Perluasan dilakukan dengan menambahkan dua kelas baru:

1. **`Email`** sebagai Concrete Implementor yang mengimplementasikan `MediaKeluaran`. Kelas ini menampilkan alamat tujuan, subjek, dan isi dokumen melalui simulasi konsol; email sungguhan tidak dikirim.
2. **`RingkasanPenjualanBulanan`** sebagai Refined Abstraction yang mewarisi `Dokumen`. Kelas ini menyimpan periode, jumlah transaksi, dan total penjualan, kemudian menampilkan rata-rata transaksi.

Kedua kelas ditambahkan melalui dua commit terpisah. Pemeriksaan `git diff --stat` pada masing-masing commit digunakan sebagai bukti bahwa perluasan dilakukan dengan menambahkan kelas baru tanpa mengubah kelas lama.

## Pembagian Peran Kelompok

Pembagian berikut mengikuti nama anggota dan catatan kontribusi pada laporan final.

| Anggota | Kontribusi yang tercatat |
|---|---|
| **Andini Setyaningsi** | Kontributor teknis utama: analisis kebutuhan, rancangan Bridge Pattern, implementasi prototype Java, porting Python, konfigurasi factory, pergantian media dan fallback, perluasan kelas, pengujian, serta penyusunan dokumentasi dan laporan. |
| **Mutiara Saniyyah** | Anggota kelompok yang tercantum pada laporan final. Laporan final tidak merinci kontribusi teknis individual. |
| **Dionisius Jermy** | Anggota kelompok yang tercantum pada laporan final. Laporan final tidak merinci kontribusi teknis individual. |

Catatan kontribusi pada laporan final menyebutkan bahwa sebagian besar proses pengerjaan dilakukan secara mandiri oleh Andini setelah ajakan diskusi dan pembagian pekerjaan kepada anggota lain tidak memperoleh respons selama proses pengerjaan.

## Batasan Prototype

- Data transaksi yang digunakan merupakan data contoh.
- Keluaran Printer Thermal 58 mm, PDF, WhatsApp, dan Email masih berupa simulasi konsol.
- Program belum terhubung dengan perangkat printer, layanan PDF, WhatsApp, Email, atau basis data sungguhan.
- Porting Python hanya mencakup sebagian rancangan untuk menunjukkan penerapan Bridge Pattern menggunakan `abc.ABC`.

## Identitas Proyek

- **Mata kuliah:** Pemrograman Berorientasi Objek
- **Tema:** Tema 4 – Kasir dan Nota UMKM (PKM)
- **Program studi:** Teknik Informatika
- **Fakultas:** Teknik
- **Institusi:** Universitas Muhammadiyah Sorong
- **Dosen pengampu:** Ermin, S.Kom., M.Kom.
- **Tahun:** 2026
