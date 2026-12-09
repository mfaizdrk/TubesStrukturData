package model.datastructure;

import model.entity.StokGudang;
import java.util.ArrayList;

public interface IGudangStok {
    
    boolean tambahAtauUpdateStok(StokGudang itemBaru);
    // menambahkan jenis bantuan baru ke gudang atau menambah (akumulasi) stok jika jenis 
    // bantuan dengan ID yang sama sudah ada di gudang, lalu mengembalikan true jika berhasil atau false jika input tidak valid.

    boolean kurangiStok(String idBantuan, int jumlah);
    // mengurangi jumlah stok suatu jenis bantuan di gudang (dipakai saat penyaluran bantuan 
    // ke posko maupun pengurangan stok gudang), mengembalikan true jika berhasil atau false jika gagal.

    StokGudang cariStok(String idBantuan);
    // mencari dan mengembalikan objek StokGudang berdasarkan idBantuan, atau mengembalikan null jika tidak ditemukan.

    ArrayList<StokGudang> getAllStok();
    // mengembalikan seluruh daftar StokGudang yang ada di gudang dalam bentuk ArrayList<StokGudang> untuk diteruskan ke service lalu ke view.

}
