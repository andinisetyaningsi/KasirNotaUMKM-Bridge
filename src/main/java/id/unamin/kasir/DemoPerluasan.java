
package id.unamin.kasir;

import id.unamin.kasir.abstraksi.RingkasanPenjualanBulanan;
import id.unamin.kasir.implementasi.Email;
import id.unamin.kasir.implementasi.WhatsApp;
import id.unamin.kasir.implementasi.MediaKeluaran;

public class DemoPerluasan {

    public static void main(String[] args) {

        MediaKeluaran email =
                new Email("admin@umkm.id");

        MediaKeluaran cadangan =
                new WhatsApp();

        RingkasanPenjualanBulanan ringkasan =
                new RingkasanPenjualanBulanan(
                        "November",
                        2026,
                        30,
                        4500000,
                        email,
                        cadangan
                );

        System.out.println(
                "========== DEMO PERLUASAN BRIDGE =========="
        );

        ringkasan.cetak();
    }
}
