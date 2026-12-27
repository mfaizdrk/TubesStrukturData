package model.service;

import model.entity.NodeBantuan;
import model.entity.NodePosko;

public interface IPoskoService {
    
    boolean tambahPosko(String idPosko, String namaPosko, String alamat, int jumlahPengungsi);
    NodePosko cariPoskoById(String idPosko);
    boolean hapusPoskoById(String idPosko);
    boolean mintaBantuan(String idPosko, String idBantuan, String namaBantuan, int jumlah, int prioritas);
    NodeBantuan cariKebutuhanBantuanById(String idPosko, String idBantuan);
    boolean hapusKebutuhanBantuanById(String idPosko, String idBantuan);
    boolean cekKebutuhanBantuan(String idPosko, String idBantuan);
    NodePosko getHeadPosko();
    int hitungTotalPosko();
    int hitungJumlahPoskoByBantuan(String idBantuan);
}