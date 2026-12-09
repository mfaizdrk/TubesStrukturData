package view;

import java.util.ArrayList;
import model.entity.NodeBST;
import model.entity.StokGudang;

public interface IGudangView {
    
    int menuGudang();
    void tampilkanStok(StokGudang stok);
    // menampilkan informasi rinci satu item stok barang di gudang.
    
    void tampilkanDaftarStok(ArrayList<StokGudang> daftarStok);
    // menampilkan seluruh daftar stok barang yang ada di gudang dalam bentuk daftar/tabel teks.
    
    void tampilkanPrioritasBantuan(NodeBST node);
    // menampilkan detail satu NodeBST (misalnya hasil lihatPermintaanPrioritasTinggi()), 
    // termasuk informasi bantuan dan posko yang memintanya.
    
    void tampilkanDaftarPrioritasBantuan(ArrayList<NodeBST> daftarNode);
    // menampilkan kumpulan NodeBST (misalnya hasil pencarian berdasarkan level prioritas tertentu) 
    // secara berurutan.
    
    void tampilkanPesan(String pesan);

}
