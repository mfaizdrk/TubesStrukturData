package model.service;

import java.util.*;
import model.datastructure.IBSTPrioritas;
import model.datastructure.IGudangStok;
import model.datastructure.IListPosko;
import model.entity.JenisBantuan;
import model.entity.NodeBST;
import model.entity.NodeBantuan;
import model.entity.NodePosko;
import model.entity.Posko;
import model.entity.StokGudang;

public class DistribusiService implements IPoskoService, IGudangService {
    private final IListPosko listPosko;
    private final IGudangStok gudangStok;
    private final IBSTPrioritas bstPrioritas;

    public DistribusiService(IListPosko listPosko, IGudangStok gudangStok, IBSTPrioritas bstPrioritas) {
        this.listPosko = listPosko;
        this.gudangStok = gudangStok;
        this.bstPrioritas = bstPrioritas;
    }

    @Override
    public boolean tambahPosko(String idPosko, String namaPosko, String alamat, int jumlahPengungsi) {
        boolean berhasil = false;
        if (listPosko != null
                && idPosko != null && !idPosko.trim().isEmpty()
                && namaPosko != null && !namaPosko.trim().isEmpty()
                && alamat != null && !alamat.trim().isEmpty()
                && jumlahPengungsi >= 0) {
            String idBersih = idPosko.trim();
            if (listPosko.cariByIdPosko(idBersih) == null) {
                Posko poskoBaru = new Posko(idBersih, namaPosko.trim(), alamat.trim(), jumlahPengungsi);
                listPosko.insertFirstPosko(poskoBaru);
                berhasil = true;
            }
        }
        return berhasil;
    }

    @Override
    public NodePosko cariPoskoById(String idPosko) {
        NodePosko hasil = null;
        if (listPosko != null && idPosko != null && !idPosko.trim().isEmpty()) {
            hasil = listPosko.cariByIdPosko(idPosko.trim());
        }
        return hasil;
    }

    @Override
    public boolean hapusPoskoById(String idPosko) {
        boolean terhapus = false;
        if (listPosko != null && idPosko != null && !idPosko.trim().isEmpty()) {
            String idBersih = idPosko.trim();
            NodePosko target = listPosko.cariByIdPosko(idBersih);
            if (target != null) {
                if (bstPrioritas != null && target.getBantuan() != null && target.getData() != null) {
                    NodeBantuan currBantuan = target.getBantuan().getHead();
                    while (currBantuan != null) {
                        if (currBantuan.getData() != null) {
                            bstPrioritas.delete(currBantuan.getData(), target.getData());
                        }
                        currBantuan = currBantuan.getNext();
                    }
                }
                terhapus = listPosko.hapusByIdPosko(idBersih);
            }
        }
        return terhapus;
    }

    @Override
    public NodePosko getHeadPosko() {
        NodePosko head = null;
        if (listPosko != null) {
            head = listPosko.getHead();
        }
        return head;
    }

    @Override
    public int hitungTotalPosko() {
        int total = 0;
        if (listPosko != null) {
            total = listPosko.hitungJumlahPosko();
        }
        return total;
    }

    @Override
    public int hitungJumlahPoskoByBantuan(String idBantuan) {
        int jumlah = 0;
        if (listPosko != null && idBantuan != null && !idBantuan.trim().isEmpty()) {
            jumlah = listPosko.hitungPoskoByBantuan(idBantuan.trim());
        }
        return jumlah;
    }

    @Override
    public NodeBST lihatPermintaanPrioritasTinggi() {
        NodeBST hasil = null;
        if (this.bstPrioritas != null) {
            hasil = this.bstPrioritas.getMin();
        }
        return hasil;
    }

    @Override
    public ArrayList<NodeBST> lihatPermintaanByPrioritas(int prioritas) {
        ArrayList<NodeBST> hasil = new ArrayList<>();
        if (this.bstPrioritas != null && prioritas >= 1 && prioritas <= 3) {
            hasil = this.bstPrioritas.cariByPrioritas(prioritas);
        }
        return hasil;
    }

    @Override
    public void tampilkanInOrder() {
        if(this.bstPrioritas != null){
            this.bstPrioritas.printInOrder();
        }
    }

    @Override
    public void tampilkanPreOrder() {
        if(this.bstPrioritas != null){
            this.bstPrioritas.printPreOrder();
        }
    }

    @Override
    public void tampilkanPostOrder() {
        if(this.bstPrioritas != null){
            this.bstPrioritas.printPostOrder();
        }
    }

    @Override
    public boolean terimaStok(String idBantuan, String namaBantuan, int jumlah) {
        if (gudangStok == null
                || idBantuan == null || idBantuan.isEmpty()
                || namaBantuan == null || namaBantuan.isEmpty()
                || jumlah <= 0) {
            return false;
        }
        StokGudang stokBaru = new StokGudang(idBantuan, namaBantuan, jumlah);
        return gudangStok.tambahAtauUpdateStok(stokBaru);
    }

    @Override
    public boolean kurangiStok(String idBantuan, int jumlah) {
        if (gudangStok == null
                || idBantuan == null || idBantuan.isEmpty()
                || jumlah <= 0) {
            return false;
        }
        return gudangStok.kurangiStok(idBantuan, jumlah);
    }

    @Override
    public StokGudang lihatDetailByIdStok(String idBantuan) {
        if (gudangStok == null
                || idBantuan == null || idBantuan.isEmpty()) {
            return null;
        }
        return gudangStok.cariStok(idBantuan);
    }

    @Override
    public ArrayList<StokGudang> lihatSemuaStok() {
        if (gudangStok == null) {
            return new ArrayList<>();
        }
        return gudangStok.getAllStok();
    }

    @Override
    public boolean salurkanBantuan(String idPosko, String idBantuan, int jumlah) {
        if (listPosko == null || gudangStok == null
                || idPosko == null || idPosko.trim().isEmpty()
                || idBantuan == null || idBantuan.trim().isEmpty()
                || jumlah <= 0) {
            return false;
        }

        String idP = idPosko.trim();
        char hurufDepan = Character.toUpperCase(idBantuan.trim().charAt(0));

        NodePosko posko = listPosko.cariByIdPosko(idP);
        if (posko == null || posko.getData() == null || posko.getBantuan() == null) {
            return false;
        }

        NodeBantuan nodeBantuan = null;
        NodeBantuan curr = posko.getBantuan().getHead();
        while (curr != null && nodeBantuan == null) {
            if (curr.getData() != null
                    && curr.getData().getIdBantuan() != null
                    && !curr.getData().getIdBantuan().trim().isEmpty()
                    && Character.toUpperCase(curr.getData().getIdBantuan().trim().charAt(0)) == hurufDepan) {
                nodeBantuan = curr;
            }
            curr = curr.getNext();
        }

        StokGudang stok = null;
        ArrayList<StokGudang> daftarStok = gudangStok.getAllStok();
        int i = 0;
        while (daftarStok != null && i < daftarStok.size() && stok == null) {
            StokGudang item = daftarStok.get(i);
            if (item != null
                    && item.getIdBantuan() != null && idBantuan.trim().equalsIgnoreCase(item.getIdBantuan().trim())
                    && !item.getIdBantuan().trim().isEmpty() && item.getJumlahStok() > 0
                    && Character.toUpperCase(item.getIdBantuan().trim().charAt(0)) == hurufDepan) {
                stok = item;
            }
            i++;
        }

        if (nodeBantuan == null || nodeBantuan.getData() == null || stok == null) {
            return false;
        } else if (!nodeBantuan.getData().getNamaBantuan().trim().equalsIgnoreCase(stok.getNamaBantuan().trim())) {
            return false;
        }

        JenisBantuan kebutuhan = nodeBantuan.getData();
        int sisaKebutuhan = kebutuhan.getJumlahDiminta() - kebutuhan.getJumlahTersalur();
        
        if (sisaKebutuhan <= 0
                || jumlah > sisaKebutuhan
                || stok.getJumlahStok() < jumlah) {
            return false;
        }

        if (!gudangStok.kurangiStok(stok.getIdBantuan(), jumlah)) {
            return false;
        }

        kebutuhan.setJumlahTersalur(kebutuhan.getJumlahTersalur() + jumlah);

        if (kebutuhan.getJumlahTersalur() >= kebutuhan.getJumlahDiminta()) {
            if (bstPrioritas != null) {
                bstPrioritas.delete(kebutuhan, posko.getData());
            }
            listPosko.hapusBantuanDiPosko(idP, kebutuhan.getIdBantuan());
        }
        return true;
    }

    @Override
    public boolean mintaBantuan(String idPosko, String idBantuan, String namaBantuan, int jumlah, int prioritas) {
        boolean berhasil = false;
        if (listPosko != null
                && idPosko != null && !idPosko.trim().isEmpty()
                && idBantuan != null && !idBantuan.trim().isEmpty()
                && namaBantuan != null && !namaBantuan.trim().isEmpty()
                && jumlah > 0
                && prioritas >= 1 && prioritas <= 3) {
            NodePosko poskoNode = listPosko.cariByIdPosko(idPosko.trim());
            if (poskoNode != null && poskoNode.getData() != null && poskoNode.getBantuan() != null) {
                boolean sudahAda = false;
                NodeBantuan curr = poskoNode.getBantuan().getHead();
                while (curr != null && !sudahAda) {
                    JenisBantuan data = curr.getData();
                    if (data != null && data.getNamaBantuan() != null
                            && data.getNamaBantuan().trim().equalsIgnoreCase(namaBantuan.trim())
                            && data.getPrioritas() == prioritas) {
                        sudahAda = true;
                    }
                    curr = curr.getNext();
                }
                JenisBantuan bantuanBaru = new JenisBantuan(idBantuan.trim(), namaBantuan.trim(), jumlah, 0, prioritas);
                berhasil = listPosko.tambahBantuanKePosko(idPosko.trim(), bantuanBaru);
                if (berhasil && !sudahAda && bstPrioritas != null) {
                    bstPrioritas.insert(bantuanBaru, poskoNode.getData());
                }
            }
        }
        return berhasil;
    }

    @Override
    public NodeBantuan cariKebutuhanBantuanById(String idPosko, String idBantuan) {
        NodeBantuan hasil = null;
        if (listPosko != null && idPosko != null && !idPosko.trim().isEmpty() && idBantuan != null
                && !idBantuan.trim().isEmpty()) {
            hasil = listPosko.cariBantuanDiPosko(idPosko.trim(), idBantuan.trim());
        }
        return hasil;
    }

    @Override
    public boolean hapusKebutuhanBantuanById(String idPosko, String idBantuan) {
        boolean terhapus = false;
        if (listPosko != null && idPosko != null && !idPosko.trim().isEmpty() && idBantuan != null
                && !idBantuan.trim().isEmpty()){
            NodePosko poskoNode = listPosko.cariByIdPosko(idPosko.trim());
            NodeBantuan bantuanNode = listPosko.cariBantuanDiPosko(idPosko.trim(), idBantuan.trim());
            if (poskoNode != null && bantuanNode != null && poskoNode.getData() != null && bantuanNode.getData() != null) {
                if (bstPrioritas != null) {
                    bstPrioritas.delete(bantuanNode.getData(), poskoNode.getData());
                }
                terhapus = listPosko.hapusBantuanDiPosko(idPosko.trim(), idBantuan.trim());
            }
        }
        return terhapus;
    }

    @Override
    public boolean cekKebutuhanBantuan(String idPosko, String idBantuan) {
        boolean ada = false;
        if (listPosko != null && idPosko != null && !idPosko.trim().isEmpty() && idBantuan != null
                && !idBantuan.trim().isEmpty()) {
            ada = listPosko.cekBantuanDiPosko(idPosko.trim(), idBantuan.trim());

        }
        return ada;
    }
}
