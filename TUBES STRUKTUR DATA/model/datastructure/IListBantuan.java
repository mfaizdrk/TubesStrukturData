package model.datastructure;

import model.entity.JenisBantuan;
import model.entity.NodeBantuan;

public interface IListBantuan {
    
    NodeBantuan getHead();
    // mengembalikan node pertama (head) dari daftar bantuan pada posko tersebut, atau null jika daftar bantuan masih kosong.

    void insertLastBantuan(JenisBantuan bantuanBaru);
    // menambahkan JenisBantuan baru sebagai NodeBantuan di bagian paling akhir (insert last) dari linked 
    // list bantuan pada posko terkait (mendukung F-01).
    
    NodeBantuan cariByIdBantuan(String idBantuan);
    // mencari NodeBantuan di dalam posko berdasarkan idBantuan dan mengembalikannya jika ditemukan, 
    // atau mengembalikan null jika tidak ada (mendukung F-03).
    
    boolean hapusByIdBantuan(String idBantuan);
    // menghapus NodeBantuan yang memiliki idBantuan sesuai dari linked list bantuan posko tersebut, 
    // mengembalikan true jika berhasil dihapus atau false jika tidak ditemukan (mendukung F-02).
    
    int hitungJumlahBantuan();
    // menghitung berapa banyak jenis bantuan (NodeBantuan) yang terdaftar pada posko ini.

}
