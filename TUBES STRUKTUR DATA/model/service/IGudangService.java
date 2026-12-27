package model.service;

import model.entity.StokGudang;
import model.entity.NodeBST;
import java.util.ArrayList;

public interface IGudangService {
    
    boolean terimaStok(String idBantuan, String namaBantuan, int jumlah);
    boolean kurangiStok(String idBantuan, int jumlah);
    StokGudang lihatDetailByIdStok(String idBantuan);
    ArrayList<StokGudang> lihatSemuaStok();
    boolean salurkanBantuan(String idPosko, String idBantuan, int jumlah);
    NodeBST lihatPermintaanPrioritasTinggi();
    ArrayList<NodeBST> lihatPermintaanByPrioritas(int prioritas);
    void tampilkanInOrder();
    void tampilkanPreOrder();
    void tampilkanPostOrder();

}
