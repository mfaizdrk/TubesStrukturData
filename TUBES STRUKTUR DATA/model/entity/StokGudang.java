package model.entity;

public class StokGudang {
    private String idBantuan;
    private String namaBantuan;
    private int jumlahStok;

    public StokGudang(String idBantuan, String namaBantuan, int jumlahStok) {
        this.idBantuan = idBantuan;
        this.namaBantuan = namaBantuan;
        this.jumlahStok = jumlahStok;
    }
}
