package model.service;

import model.datastructure.IBSTPrioritas;
import model.datastructure.IGudangStok;
import model.datastructure.IListPosko;
import model.entity.NodeBST;
import model.entity.NodeBantuan;
import model.entity.NodePosko;
import model.entity.Posko;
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
}
