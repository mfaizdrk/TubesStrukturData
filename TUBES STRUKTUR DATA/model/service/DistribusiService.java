package model.service;

import model.datastructure.IBSTPrioritas;
import model.datastructure.IGudangStok;
import model.datastructure.IListPosko;
import model.entity.NodeBST;
import model.entity.NodeBantuan;
import model.entity.NodePosko;
import model.entity.Posko;
import model.entity.JenisBantuan;
import model.entity.StokGudang;
import java.util.*;

public class DistribusiService implements IPoskoService, IGudangService {
    private IListPosko listPosko;
    private IGudangStok gudangStok;
    private IBSTPrioritas bstPrioritas;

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
    public NodeBST lihatPermintaanPrioritasTinggi(){
        return this.bstPrioritas.getMin();
    }

    @Override
    public ArrayList<NodeBST> lihatPermintaanByPrioritas(int prioritas){
        ArrayList<NodeBST> hasil = new ArrayList<>();
        if (prioritas >= 1 && prioritas <= 3){
            hasil = this.bstPrioritas.cariByPrioritas(prioritas);
        }
        return hasil;
    }

    @Override
    public void tampilkanInOrder(){
        this.bstPrioritas.printInOrder();
    }

    @Override
    public void tampilkanPreOrder(){
        this.bstPrioritas.printPreOrder();
    }

    @Override
    public void tampilkanPostOrder(){
        this.bstPrioritas.printPostOrder();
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
                || idPosko == null || idPosko.isEmpty()
                || idBantuan == null || idBantuan.isEmpty()
                || jumlah <= 0) {
            return false;
        }

        NodePosko posko = listPosko.cariByIdPosko(idPosko);
        NodeBantuan nodeBantuan = listPosko.cariBantuanDiPosko(idPosko, idBantuan);
        StokGudang stok = gudangStok.cariStok(idBantuan);

        if (posko == null || posko.getData() == null
                || nodeBantuan == null || nodeBantuan.getData() == null
                || stok == null) {
            return false;
        }

        JenisBantuan kebutuhan = nodeBantuan.getData();
        int sisaKebutuhan = kebutuhan.getJumlahDiminta() - kebutuhan.getJumlahTersalur();

        if (sisaKebutuhan <= 0
                || jumlah > sisaKebutuhan
                || stok.getJumlahStok() < jumlah) {
            return false;
        }

        if (!gudangStok.kurangiStok(idBantuan, jumlah)) {
            return false;
        }

        kebutuhan.setJumlahTersalur(kebutuhan.getJumlahTersalur() + jumlah);

        if (kebutuhan.getJumlahTersalur() >= kebutuhan.getJumlahDiminta()) {
            if (bstPrioritas != null) {
                bstPrioritas.delete(kebutuhan, posko.getData());
            }
            listPosko.hapusBantuanDiPosko(idPosko, idBantuan);
        }
        return true;
    }
}
