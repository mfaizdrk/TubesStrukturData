package model.service;

import model.entity.NodeBantuan;
import model.entity.NodePosko;

public interface IPoskoService {
    
    boolean tambahPosko(String idPosko, String namaPosko, String alamat, int jumlahPengungsi);
    // mendaftarkan posko bencana baru ke listPosko menggunakan insert first, mengembalikan true jika berhasil atau false 
    // jika input tidak valid atau ID sudah terdaftar (F-01).
    
    NodePosko cariPoskoById(String idPosko);
    // mencari dan mengembalikan NodePosko berdasarkan idPosko, atau mengembalikan null jika tidak ditemukan (F-03).
    
    boolean hapusPoskoById(String idPosko);
    // menghapus posko beserta seluruh daftar kebutuhan bantuannya dari listPosko sekaligus menghapus node-node bantuan 
    // milik posko tersebut dari bstPrioritas (F-02, F-14).
    
    boolean mintaBantuan(String idPosko, String idBantuan, String namaBantuan, int jumlah, int prioritas);
    // menambahkan permintaan jenis bantuan baru ke posko tertentu (insert last di daftar bantuan posko) sekaligus 
    // mengindeksnya ke bstPrioritas (F-01, F-06).
    
    NodeBantuan cariKebutuhanBantuanById(String idPosko, String idBantuan);
    // mencari data kebutuhan bantuan (NodeBantuan) dengan idBantuan pada posko ber-ID idPosko, atau mengembalikan null 
    // jika tidak ditemukan (F-03).
    
    boolean hapusKebutuhanBantuanById(String idPosko, String idBantuan);
    // menghapus satu jenis kebutuhan bantuan dari posko tertentu dan menghapus node pasangannya dari bstPrioritas (F-02, F-14).
    
    boolean cekKebutuhanBantuan(String idPosko, String idBantuan);
    // memeriksa apakah posko dengan idPosko memiliki permintaan bantuan dengan idBantuan tertentu (F-03).
    
    NodePosko getHeadPosko();
    // mengambil referensi NodePosko pertama (head) dari listPosko untuk keperluan penelusuran daftar posko beserta relasi bantuannya (F-04).
    
    int hitungTotalPosko();
    // menghitung jumlah total seluruh posko yang terdaftar di sistem.
    
    int hitungJumlahPoskoByBantuan(String idBantuan);
    // menghitung berapa banyak posko yang membutuhkan jenis bantuan dengan idBantuan tertentu (F-05).

}
