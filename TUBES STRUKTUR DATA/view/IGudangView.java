package view;

import java.util.ArrayList;
import model.entity.NodeBST;
import model.entity.StokGudang;

public interface IGudangView {
    
    int menuGudang();
    void tampilkanStok(StokGudang stok);
    void tampilkanDaftarStok(ArrayList<StokGudang> daftarStok);
    void tampilkanPrioritasBantuan(NodeBST node);
    void tampilkanDaftarPrioritasBantuan(ArrayList<NodeBST> daftarNode);
}
