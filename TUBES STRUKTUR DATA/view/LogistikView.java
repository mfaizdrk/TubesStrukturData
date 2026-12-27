package view;

import java.util.*;
import model.entity.*;

public class LogistikView implements IPoskoView, IGudangView {
    private final Scanner scanner;

    public LogistikView() {
        scanner = new Scanner(System.in);
    }

    public int menuUtama() {
        System.out.println("==== Menu Utama ====");
        System.out.println("1. Menu Gudang");
        System.out.println("2. Menu Posko");
        System.out.println("3. Keluar");
        return inputInt("Pilih menu: ");
    }

    @Override
    public int menuGudang(){
        System.out.println("\n==== Menu Gudang & Prioritas ====");
        System.out.println("1. Terima / Tambah Stok");
        System.out.println("2. Kurangi Stok");
        System.out.println("3. Lihat Detail Stok by ID");
        System.out.println("4. Lihat Semua Stok");
        System.out.println("5. Salurkan Bantuan ke Posko");
        System.out.println("6. Lihat Permintaan Prioritas Tertinggi");
        System.out.println("7. Lihat Permintaan by Prioritas");
        System.out.println("8. Tampilkan Traversal In-Order");
        System.out.println("9. Tampilkan Traversal Pre-Order");
        System.out.println("10. Tampilkan Traversal Post-Order");
        System.out.println("0. Kembali ke Menu Utama");
        return inputInt("Pilih menu: ");
    }

    @Override
    public void tampilkanStok(StokGudang stok){
        if (stok == null) {
            System.out.println("Data stok tidak ditemukan.");
        } else {
            System.out.println("ID Bantuan  : " + stok.getIdBantuan());
            System.out.println("Nama        : " + stok.getNamaBantuan());
            System.out.println("Jumlah Stok : " + stok.getJumlahStok());
        }
    }

    @Override
    public void tampilkanDaftarStok(ArrayList<StokGudang> daftarStok){
        if (daftarStok == null || daftarStok.isEmpty()) {
            System.out.println("Stok gudang masih kosong.");
        } else {
            System.out.println("\n==== Daftar Stok Gudang ====");
            for(int i = 0; i < daftarStok.size(); i++){
                StokGudang item = daftarStok.get(i);
                System.out.println((i + 1) + ". ");
                tampilkanStok(item);
                System.out.println("---------------------------");
            }
        }
    }

    @Override
    public void tampilkanPrioritasBantuan(NodeBST node){
        if (node == null || node.getBantuan() == null || node.getPosko() == null) {
            System.out.println("Data prioritas bantuan tidak tersedia.");
        } else {
            JenisBantuan bantuan = node.getBantuan();
            Posko posko = node.getPosko();
            System.out.println("Prioritas: " + formatPrioritas(bantuan.getPrioritas()));
            System.out.println("ID Bantuan : " + bantuan.getIdBantuan());
            System.out.println("Nama       : " + bantuan.getNamaBantuan());
            System.out.println("Diminta    : " + bantuan.getJumlahDiminta());
            System.out.println("Tersalur   : " + bantuan.getJumlahTersalur());
            System.out.println("Posko      : " + posko.getNama() + " [" + posko.getId() + "]");
        }
    }

    @Override
    public void tampilkanDaftarPrioritasBantuan(ArrayList<NodeBST> daftarNode) {
        if (daftarNode == null || daftarNode.isEmpty()) {
            System.out.println("Tidak ada permintaan bantuan pada prioritas tersebut.");
        } else {
            System.out.println("\n==== Daftar Permintaan Prioritas ====");
            for(int i = 0; i < daftarNode.size(); i++){
                System.out.print((i + 1) + ". ");
                tampilkanPrioritasBantuan(daftarNode.get(i));
                System.out.println("---------------------------");
            }
        }
    }

    @Override
    public int menuPosko() {
        System.out.println("\n==== Menu Posko ====");
        System.out.println("1. Tambah Posko");
        System.out.println("2. Cari Posko by ID");
        System.out.println("3. Hapus Posko by ID");
        System.out.println("4. Lihat Semua Posko & Kebutuhan");
        System.out.println("5. Minta Bantuan");
        System.out.println("6. Cari Kebutuhan Bantuan");
        System.out.println("7. Hapus Kebutuhan Bantuan");
        System.out.println("8. Cek Kebutuhan Bantuan");
        System.out.println("9. Lihat Daftar Bantuan by ID Posko");
        System.out.println("10. Hitung Total Posko");
        System.out.println("11. Hitung Posko by ID Bantuan");
        System.out.println("0. Kembali ke Menu Utama");
        return inputInt("Pilih menu: ");
    }

    @Override
    public void tampilkanPosko(NodePosko node) {
        if (node == null || node.getData() == null) {
            System.out.println("Data posko tidak ditemukan.");
        } else {
            Posko posko = node.getData();
            System.out.println("ID Posko         : " + posko.getId());
            System.out.println("Nama Posko       : " + posko.getNama());
            System.out.println("Alamat           : " + posko.getAlamat());
            System.out.println("Jumlah Pengungsi : " + posko.getJumlahPengungsi());
            tampilkanDaftarBantuan(node);
        }
    }

    @Override
    public void tampilkanDaftarPosko(ArrayList<NodePosko> daftarNode) {
        if (daftarNode == null || daftarNode.isEmpty()) {
            System.out.println("Belum ada posko terdaftar.");
        } else {
            System.out.println("\n==== Daftar Posko & Kebutuhan Bantuan ====");
            for(int i = 0; i < daftarNode.size(); i++) {
                System.out.println("--- Posko #" + (i + 1) + " ---");
                tampilkanPosko(daftarNode.get(i));
            }
        }
    }

    @Override
    public void tampilkanBantuan(NodeBantuan node) {
        if (node == null || node.getData() == null) {
            System.out.println("Data bantuan tidak ditemukan.");
        } else {
            JenisBantuan bantuan = node.getData();
            System.out.println("   - [" + bantuan.getIdBantuan() + "] "
                    + bantuan.getNamaBantuan()
                    + " | Diminta: " + bantuan.getJumlahDiminta()
                    + " | Tersalur: " + bantuan.getJumlahTersalur()
                    + " | Prioritas: " + formatPrioritas(bantuan.getPrioritas()));
        }
    }

    @Override
    public void tampilkanDaftarBantuan(NodePosko nodePosko) {
        if (nodePosko == null || nodePosko.getData() == null) {
            System.out.println("Posko tidak ditemukan.");
        } else if (nodePosko.getBantuan() == null || nodePosko.getBantuan().getHead() == null) {
            System.out.println("  (Belum ada permintaan bantuan)");
        } else {
            System.out.println("  Daftar Kebutuhan Bantuan:");
            NodeBantuan curr = nodePosko.getBantuan().getHead();
            while (curr != null) {
                tampilkanBantuan(curr);
                curr = curr.getNext();
            }
        }
    }

    public String inputString(String input) {
        System.out.print(input);
        return scanner.nextLine().trim();
    }

    public int inputInt(String input) {
        System.out.print(input);
        int pilih = -1;
        try {
            pilih = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            pilih = -1;
        }
        return pilih;
    }

    private String formatPrioritas(int prioritas) {
        String label = String.valueOf(prioritas);
        if (prioritas == 1) {
            label = "1 (Mendesak)";
        } else if (prioritas == 2) {
            label = "2 (Sedang)";
        } else if (prioritas == 3) {
            label = "3 (Rendah)";
        }
        return label;
    }
}
