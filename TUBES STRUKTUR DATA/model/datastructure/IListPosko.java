package model.datastructure;

import model.entity.Posko;
import model.entity.NodePosko;
import model.entity.JenisBantuan;
import model.entity.NodeBantuan;

public interface IListPosko {
    
    NodePosko getHead();
    // mengembalikan node posko pertama (head) dari daftar posko, atau null jika belum ada posko yang terdaftar.

    void insertFirstPosko(Posko posko);
    // menambahkan Posko baru sebagai NodePosko di bagian paling depan (insert first) pada linked list posko (mendukung F-01).

    NodePosko cariByIdPosko(String idPosko);
    // mencari NodePosko berdasarkan idPosko dan mengembalikannya jika ditemukan, atau mengembalikan null jika tidak ada (mendukung F-03).

    boolean hapusByIdPosko(String idPosko);
    // menghapus NodePosko dengan idPosko yang sesuai dari daftar posko (otomatis melepaskan daftar NodeBantuan yang melekat pada node tersebut), 
    // mengembalikan true jika berhasil atau false jika tidak ditemukan (mendukung F-02).
    
    boolean tambahBantuanKePosko(String idPosko, JenisBantuan bantuan);
    // menambahkan JenisBantuan sebagai child pada posko ber-ID idPosko menggunakan insert last di daftar bantuan posko tersebut, mengembalikan 
    // true jika berhasil atau false jika gagal (mendukung F-01).
    
    NodeBantuan cariBantuanDiPosko(String idPosko, String idBantuan);
    // mencari NodeBantuan ber-ID idBantuan pada posko ber-ID idPosko dan mengembalikannya jika ditemukan, atau mengembalikan null 
    // jika posko/bantuan tidak ada (mendukung F-03).
    
    boolean hapusBantuanDiPosko(String idPosko, String idBantuan);
    // menghapus NodeBantuan ber-ID idBantuan dari daftar bantuan milik posko ber-ID idPosko, mengembalikan true jika berhasil atau false jika 
    // gagal/tidak ditemukan (mendukung F-02).
    
    boolean cekBantuanDiPosko(String idPosko, String idBantuan);
    // memeriksa apakah posko ber-ID idPosko memiliki permintaan bantuan dengan idBantuan tertentu, mengembalikan true jika ada atau false jika 
    // tidak ada (mendukung F-03).
    
    int hitungJumlahPosko();
    // menghitung total seluruh NodePosko yang terdaftar di dalam linked list posko.
    
    int hitungPoskoByBantuan(String idBantuan);
    // menghitung ada berapa banyak posko yang membutuhkan jenis bantuan dengan idBantuan tertentu (mendukung F-05).

}
