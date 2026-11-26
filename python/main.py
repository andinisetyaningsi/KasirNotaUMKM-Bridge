from abc import ABC, abstractmethod


# Implementor: antarmuka umum untuk media keluaran.
class MediaKeluaran(ABC):
    @abstractmethod
    def aktif(self) -> bool:
        pass

    @abstractmethod
    def tampilkan(self, judul: str, isi: str) -> None:
        pass

    @abstractmethod
    def nama(self) -> str:
        pass


# Concrete Implementor 1.
class PrinterThermal(MediaKeluaran):
    def __init__(self, status_aktif: bool = True):
        self.status_aktif = status_aktif

    def aktif(self) -> bool:
        return self.status_aktif

    def tampilkan(self, judul: str, isi: str) -> None:
        if not self.status_aktif:
            raise RuntimeError("Printer tidak aktif")
        print("\n[PRINTER THERMAL - SIMULASI]")
        print("=" * 32)
        print(judul[:32])
        print(isi)
        print("=" * 32)

    def nama(self) -> str:
        return "Printer Thermal"


# Concrete Implementor 2.
class WhatsApp(MediaKeluaran):
    def aktif(self) -> bool:
        return True

    def tampilkan(self, judul: str, isi: str) -> None:
        print("\n[WHATSAPP - SIMULASI]")
        print(judul)
        print(isi)
        print("[Pesan tidak benar-benar dikirim]")

    def nama(self) -> str:
        return "WhatsApp"


# Abstraction.
class Dokumen(ABC):
    def __init__(self, media_utama: MediaKeluaran, media_cadangan: MediaKeluaran):
        self.media_utama = media_utama
        self.media_cadangan = media_cadangan

    def set_media_keluaran(self, media_baru: MediaKeluaran) -> None:
        self.media_utama = media_baru

    @abstractmethod
    def susun_judul(self) -> str:
        pass

    @abstractmethod
    def susun_isi(self) -> str:
        pass

    def cetak(self) -> None:
        judul = self.susun_judul()
        isi = self.susun_isi()
        try:
            if not self.media_utama.aktif():
                raise RuntimeError("Media utama tidak aktif")
            self.media_utama.tampilkan(judul, isi)
        except RuntimeError:
            if not self.media_cadangan.aktif():
                raise RuntimeError("Media utama dan cadangan tidak tersedia")
            print(f"[FALLBACK] Beralih ke {self.media_cadangan.nama()}")
            self.media_cadangan.tampilkan(judul, isi)


# Refined Abstraction.
class StrukPenjualan(Dokumen):
    def __init__(self, nomor: str, pelanggan: str, total: int,
                 media_utama: MediaKeluaran, media_cadangan: MediaKeluaran):
        super().__init__(media_utama, media_cadangan)
        self.nomor = nomor
        self.pelanggan = pelanggan
        self.total = total

    def susun_judul(self) -> str:
        return f"Struk Penjualan - {self.nomor}"

    def susun_isi(self) -> str:
        return f"Pelanggan: {self.pelanggan}\nTotal: Rp{self.total:,}".replace(",", ".")


def main() -> None:
    dokumen = StrukPenjualan(
        "TRX-PY-001", "Andini", 92000,
        PrinterThermal(status_aktif=False), WhatsApp()
    )
    dokumen.cetak()


if __name__ == "__main__":
    main()
