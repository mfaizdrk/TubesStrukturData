package view;

import java.util.ArrayList;
import model.entity.NodeBantuan;
import model.entity.NodePosko;

public interface IPoskoView {
    
    int menuPosko();
    void tampilkanPosko(NodePosko node);
    // menampilkan informasi rinci satu posko bencana beserta ringkasan/daftar kebutuhan 
    // bantuan yang melekat pada posko tersebut.

    void tampilkanDaftarPosko(ArrayList<NodePosko> daftarNode);
    // menampilkan seluruh posko bencana beserta rincian jenis bantuan yang dimintanya (F-04).
    
    void tampilkanBantuan(NodeBantuan node);
    // menampilkan detail satu jenis kebutuhan bantuan pada suatu posko.
    
    void tampilkanDaftarBantuan(NodePosko nodePosko);
    // menampilkan seluruh daftar kebutuhan bantuan (child) yang diminta oleh satu posko tertentu (nodePosko).

    void tampilkanPesan(String pesan);

}
