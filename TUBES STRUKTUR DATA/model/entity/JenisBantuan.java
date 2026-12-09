package model.entity;

public class JenisBantuan {
    private String idBantuan;
    private String namaBantuan;
    private int jumlahDiminta;
    private int jumlahTersalur;
    private int prioritas;
    
    public JenisBantuan(String idBantuan, String namaBantuan, int jumlahDiminta, int jumlahTersalur, int prioritas) {
        this.idBantuan = idBantuan;
        this.namaBantuan = namaBantuan;
        this.jumlahDiminta = jumlahDiminta;
        this.jumlahTersalur = jumlahTersalur;
        this.prioritas = prioritas;
    }

}
