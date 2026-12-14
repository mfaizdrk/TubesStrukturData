package model.service;

import model.entity.StokGudang;
import model.entity.NodeBST;
import java.util.ArrayList;

public interface IGudangService {
    
    boolean terimaStok(String idBantuan, String namaBantuan, int jumlah); // abdan
    // menerima stok bantuan baru atau menambahkan stok masuk untuk jenis bantuan yang sudah ada di gudang, 
    // mengembalikan true jika berhasil atau false jika input tidak valid (F-11).
    
    boolean kurangiStok(String idBantuan, int jumlah); // abdan
    // mengurangi jumlah stok suatu bantuan di gudang secara langsung (misalnya koreksi/pengeluaran stok gudang), 
    // mengembalikan true jika berhasil atau false jika gagal (F-11).
    
    StokGudang lihatDetailByIdStok(String idBantuan); // abdan
    // mengambil detail data StokGudang berdasarkan idBantuan, atau mengembalikan null jika tidak ditemukan (F-11).
    
    ArrayList<StokGudang> lihatSemuaStok(); // abdan
    // mengambil seluruh daftar stok barang yang tersedia di gudang untuk ditampilkan oleh view (F-11).
    
    boolean salurkanBantuan(String idPosko, String idBantuan, int jumlah); // abdan
    // menyalurkan bantuan dari gudang ke posko tujuan dengan memvalidasi posko, kebutuhan bantuan di posko, dan 
    // ketersediaan stok gudang, lalu memperbarui jumlah tersalur dan stok gudang (F-12, serta sinkronisasi F-14 jika kebutuhan terpenuhi penuh dan dihapus).
    
    NodeBST lihatPermintaanPrioritasTinggi(); // faiz
    // mengambil data permintaan bantuan dengan tingkat prioritas paling mendesak di dalam BSTPrioritas (F-10, F-13).
    
    ArrayList<NodeBST> lihatPermintaanByPrioritas(int prioritas); // faiz
    // mencari seluruh permintaan bantuan di BSTPrioritas yang memiliki level prioritas tertentu (misalnya 1, 2, atau 3) (F-07).
    
    void tampilkanInOrder(); // faiz
    void tampilkanPreOrder(); // faiz
    void tampilkanPostOrder(); // faiz


}
