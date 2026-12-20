package controller;

import java.util.ArrayList;

import model.entity.NodeBST;
import model.entity.StokGudang;
import model.service.IGudangService;
import view.LogistikView;

public class GudangController {
    private final IGudangService gudangService;
    private final LogistikView view;

    public GudangController(IGudangService gudangService, LogistikView view) {
        this.gudangService = gudangService;
        this.view = view;
    }

    public void jalankanMenuGudang() {
        boolean jalan = true;
        while (jalan) {
            int pilihan = view.menuGudang();
            switch (pilihan) {
                case 1:
                    prosesTerimaStok();
                    break;
                case 2:
                    prosesKurangiStok();
                    break;
                case 3:
                    prosesLihatDetailStok();
                    break;
                case 4:
                    prosesLihatSemuaStok();
                    break;
                case 5:
                    prosesSalurkanBantuan();
                    break;
                case 6:
                    prosesLihatPrioritasTertinggi();
                    break;
                case 7:
                    prosesLihatByPrioritas();
                    break;
                case 8:
                    System.out.println("\n==== Traversal In-Order ====");
                    gudangService.tampilkanInOrder();
                    break;
                case 9:
                    System.out.println("\n==== Traversal Pre-Order ====");
                    gudangService.tampilkanPreOrder();
                    break;
                case 10:
                    System.out.println("\n==== Traversal Post-Order ====");
                    gudangService.tampilkanPostOrder();
                    break;
                case 0:
                    jalan = false;
                    break;
                default:
                    System.out.println("Pilihan menu gudang tidak valid.");
                    break;
            }
        }
    }

    public void prosesTerimaStok() {
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        String namaBantuan = view.inputString("Masukkan Nama Bantuan: ");
        int jumlah = view.inputInt("Masukkan Jumlah Stok Masuk: ");

        boolean berhasil = gudangService.terimaStok(idBantuan, namaBantuan, jumlah);
        if (berhasil) {
            System.out.println("Stok gudang berhasil diterima/diperbarui.");
        } else {
            System.out.println("Gagal menerima stok. Periksa kembali input dan jumlah.");
        }
    }

    public void prosesKurangiStok() {
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        int jumlah = view.inputInt("Masukkan Jumlah Stok yang Dikurangi: ");

        boolean berhasil = gudangService.kurangiStok(idBantuan, jumlah);
        if (berhasil) {
            System.out.println("Stok gudang berhasil dikurangi.");
        } else {
            System.out.println("Gagal mengurangi stok. Pastikan ID valid dan stok mencukupi.");
        }
    }

    public void prosesLihatDetailStok() {
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        StokGudang stok = gudangService.lihatDetailByIdStok(idBantuan);
        view.tampilkanStok(stok);
    }

    public void prosesLihatSemuaStok() {
        ArrayList<StokGudang> daftarStok = gudangService.lihatSemuaStok();
        view.tampilkanDaftarStok(daftarStok);
    }

    public void prosesSalurkanBantuan() {
        String idPosko = view.inputString("Masukkan ID Posko Tujuan: ");
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        int jumlah = view.inputInt("Masukkan Jumlah yang Disalurkan: ");

        boolean berhasil = gudangService.salurkanBantuan(idPosko, idBantuan, jumlah);
        if (berhasil) {
            System.out.println("Bantuan berhasil disalurkan ke posko.");
        } else {
            System.out.println("Gagal menyalurkan bantuan. Cek posko, kebutuhan, dan stok gudang.");
        }
    }

    public void prosesLihatPrioritasTertinggi() {
        NodeBST node = gudangService.lihatPermintaanPrioritasTinggi();
        System.out.println("\n==== Permintaan Prioritas Tertinggi ====");
        view.tampilkanPrioritasBantuan(node);
    }

    public void prosesLihatByPrioritas() {
        int prioritas = view.inputInt("Masukkan Level Prioritas (1-3): ");
        ArrayList<NodeBST> hasil = gudangService.lihatPermintaanByPrioritas(prioritas);
        view.tampilkanDaftarPrioritasBantuan(hasil);
    }
}
