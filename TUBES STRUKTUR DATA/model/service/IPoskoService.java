package model.service;

import model.entity.NodeBantuan;
import model.entity.NodePosko;

public interface IPoskoService {
    
    boolean tambahPosko(String idPosko, String namaPosko, String alamat, int jumlahPengungsi); // haditya
    // mendaftarkan posko bencana baru ke listPosko menggunakan insert first, mengembalikan true jika berhasil atau false 
    // jika input tidak valid atau ID sudah terdaftar (F-01).
    
    NodePosko cariPoskoById(String idPosko); // haditya
    // mencari dan mengembalikan NodePosko berdasarkan idPosko, atau mengembalikan null jika tidak ditemukan (F-03).
    
    boolean hapusPoskoById(String idPosko); // haditya (tambahan faiz: nanti sinkronkan dengan bst)
    // menghapus posko beserta seluruh daftar kebutuhan bantuannya dari listPosko sekaligus menghapus node-node bantuan 
    // milik posko tersebut dari bstPrioritas (F-02, F-14).
    
    boolean mintaBantuan(String idPosko, String idBantuan, String namaBantuan, int jumlah, int prioritas); // felix (tambahan faiz: nanti sinkronkan dengan bst)
    // menambahkan permintaan jenis bantuan baru ke posko tertentu (insert last di daftar bantuan posko) sekaligus 
    // mengindeksnya ke bstPrioritas (F-01, F-06).
    
    NodeBantuan cariKebutuhanBantuanById(String idPosko, String idBantuan); // felix
    // mencari data kebutuhan bantuan (NodeBantuan) dengan idBantuan pada posko ber-ID idPosko, atau mengembalikan null 
    // jika tidak ditemukan (F-03).
    
    boolean hapusKebutuhanBantuanById(String idPosko, String idBantuan); // felix (tambahan faiz: nanti sinkronkan dengan bst)
    // menghapus satu jenis kebutuhan bantuan dari posko tertentu dan menghapus node pasangannya dari bstPrioritas (F-02, F-14).
    
    boolean cekKebutuhanBantuan(String idPosko, String idBantuan); // felix
    // memeriksa apakah posko dengan idPosko memiliki permintaan bantuan dengan idBantuan tertentu (F-03).
    
    NodePosko getHeadPosko(); // haditya
    // mengambil referensi NodePosko pertama (head) dari listPosko untuk keperluan penelusuran daftar posko beserta relasi bantuannya (F-04).
    
    int hitungTotalPosko(); // haditya
    // menghitung jumlah total seluruh posko yang terdaftar di sistem.
    
    int hitungJumlahPoskoByBantuan(String idBantuan); // haditya
    // menghitung berapa banyak posko yang membutuhkan jenis bantuan dengan idBantuan tertentu (F-05).

}
