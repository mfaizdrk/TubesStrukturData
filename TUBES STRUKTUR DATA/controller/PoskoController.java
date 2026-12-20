package controller;

import java.util.ArrayList;

import model.entity.NodeBantuan;
import model.entity.NodePosko;
import model.service.IPoskoService;
import view.LogistikView;

public class PoskoController {
    private final IPoskoService poskoService;
    private final LogistikView view;

    public PoskoController(IPoskoService poskoService, LogistikView view) {
        this.poskoService = poskoService;
        this.view = view;
    }

    public void jalankanMenuPosko() {
        boolean jalan = true;
        while (jalan) {
            int pilihan = view.menuPosko();
            switch (pilihan) {
                case 1:
                    prosesTambahPosko();
                    break;
                case 2:
                    prosesCariPosko();
                    break;
                case 3:
                    prosesHapusPosko();
                    break;
                case 4:
                    prosesLihatSemuaPosko();
                    break;
                case 5:
                    prosesMintaBantuan();
                    break;
                case 6:
                    prosesCariBantuan();
                    break;
                case 7:
                    prosesHapusBantuan();
                    break;
                case 8:
                    prosesCekBantuan();
                    break;
                case 9:
                    prosesLihatDaftarBantuanByIdPosko();
                    break;
                case 10:
                    prosesHitungTotalPosko();
                    break;
                case 11:
                    prosesHitungPoskoByIdBantuan();
                    break;
                case 0:
                    jalan = false;
                    break;
                default:
                    System.out.println("Pilihan menu posko tidak valid.");
                    break;
            }
        }
    }

    public void prosesTambahPosko() {
        String idPosko = view.inputString("Masukkan ID Posko: ");
        String namaPosko = view.inputString("Masukkan Nama Posko: ");
        String alamat = view.inputString("Masukkan Alamat Posko: ");
        int jumlahPengungsi = view.inputInt("Masukkan Jumlah Pengungsi: ");

        boolean berhasil = poskoService.tambahPosko(idPosko, namaPosko, alamat, jumlahPengungsi);
        if (berhasil) {
            System.out.println("Posko berhasil ditambahkan.");
        } else {
            System.out.println("Gagal menambahkan posko. Cek input atau duplikasi ID.");
        }
    }

    public void prosesCariPosko() {
        String idPosko = view.inputString("Masukkan ID Posko yang Dicari: ");
        NodePosko posko = poskoService.cariPoskoById(idPosko);
        view.tampilkanPosko(posko);
    }

    public void prosesHapusPosko() {
        String idPosko = view.inputString("Masukkan ID Posko yang Akan Dihapus: ");
        boolean berhasil = poskoService.hapusPoskoById(idPosko);
        if (berhasil) {
            System.out.println("Posko beserta kebutuhan bantuannya berhasil dihapus.");
        } else {
            System.out.println("Gagal menghapus posko. ID tidak ditemukan.");
        }
    }

    public void prosesLihatSemuaPosko() {
        ArrayList<NodePosko> daftarPosko = new ArrayList<>();
        NodePosko curr = poskoService.getHeadPosko();
        while (curr != null) {
            daftarPosko.add(curr);
            curr = curr.getNext();
        }
        view.tampilkanDaftarPosko(daftarPosko);
    }

    public void prosesMintaBantuan() {
        String idPosko = view.inputString("Masukkan ID Posko: ");
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        String namaBantuan = view.inputString("Masukkan Nama Bantuan: ");
        int jumlah = view.inputInt("Masukkan Jumlah Diminta: ");
        int prioritas = view.inputInt("Masukkan Prioritas (1 = Mendesak, 2 = Sedang, 3 = Rendah): ");

        boolean berhasil = poskoService.mintaBantuan(idPosko, idBantuan, namaBantuan, jumlah, prioritas);
        if (berhasil) {
            System.out.println("Permintaan bantuan berhasil dicatat.");
        } else {
            System.out.println("Gagal mencatat permintaan bantuan. Periksa data posko dan input.");
        }
    }

    public void prosesCariBantuan() {
        String idPosko = view.inputString("Masukkan ID Posko: ");
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        NodeBantuan bantuan = poskoService.cariKebutuhanBantuanById(idPosko, idBantuan);
        view.tampilkanBantuan(bantuan);
    }

    public void prosesHapusBantuan() {
        String idPosko = view.inputString("Masukkan ID Posko: ");
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        boolean berhasil = poskoService.hapusKebutuhanBantuanById(idPosko, idBantuan);
        if (berhasil) {
            System.out.println("Kebutuhan bantuan berhasil dihapus.");
        } else {
            System.out.println("Gagal menghapus kebutuhan bantuan.");
        }
    }

    public void prosesCekBantuan() {
        String idPosko = view.inputString("Masukkan ID Posko: ");
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        boolean ada = poskoService.cekKebutuhanBantuan(idPosko, idBantuan);
        if (ada) {
            System.out.println("Posko memiliki permintaan bantuan dengan ID tersebut.");
        } else {
            System.out.println("Posko tidak memiliki permintaan bantuan dengan ID tersebut.");
        }
    }

    public void prosesLihatDaftarBantuanByIdPosko() {
        String idPosko = view.inputString("Masukkan ID Posko: ");
        NodePosko posko = poskoService.cariPoskoById(idPosko);
        view.tampilkanDaftarBantuan(posko);
    }

    public void prosesHitungTotalPosko() {
        int total = poskoService.hitungTotalPosko();
        System.out.println("Total posko terdaftar: " + total);
    }

    public void prosesHitungPoskoByIdBantuan() {
        String idBantuan = view.inputString("Masukkan ID Bantuan: ");
        int jumlah = poskoService.hitungJumlahPoskoByBantuan(idBantuan);
        System.out.println("Jumlah posko yang membutuhkan bantuan [" + idBantuan + "]: " + jumlah);
    }

}
