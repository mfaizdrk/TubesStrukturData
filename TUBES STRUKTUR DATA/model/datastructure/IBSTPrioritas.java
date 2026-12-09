package model.datastructure;

import model.entity.JenisBantuan;
import model.entity.Posko;
import model.entity.NodeBST;
import java.util.ArrayList;

public interface IBSTPrioritas {
    
    void insert(JenisBantuan bantuan, Posko posko);
    //menyisipkan pasangan data bantuan dan posko ke dalam pohon BST sesuai urutan prioritas dan tie-breaker (memenuhi F-06).

    boolean delete(JenisBantuan bantuan, Posko posko);
    // menghapus NodeBST yang cocok dengan pasangan bantuan dan posko tertentu, lalu mengembalikan true jika berhasil 
    // dihapus atau false jika tidak ditemukan (memenuhi F-08 dan sinkronisasi F-14).

    ArrayList<NodeBST> cariByPrioritas(int prioritas);
    // mencari seluruh NodeBST yang memiliki tingkat prioritas tertentu (misalnya semua permintaan prioritas 1) dan 
    // mengembalikannya dalam bentuk ArrayList<NodeBST> (memenuhi F-07).

    NodeBST getMin();
    // mengembalikan NodeBST dengan nilai kunci terkecil di pohon (memenuhi F-10).

    NodeBST getMax();
    // mengembalikan NodeBST dengan nilai kunci terbesar di pohon (memenuhi F-10).
    
    int getHeight();
    // menghitung tinggi (height) pohon BST (memenuhi F-10).
    
    int getJumlahNode();
    // menghitung total seluruh NodeBST yang tersimpan di dalam pohon (memenuhi F-10).
    
    void printInOrder();
    void printPreOrder();
    void printPostOrder();

}
