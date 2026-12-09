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

    public String getIdBantuan() {
        return idBantuan;
    }

    public String getNamaBantuan() {
        return namaBantuan;
    }

    public void setNamaBantuan(String namaBantuan) {
        this.namaBantuan = namaBantuan;
    }

    public int getJumlahStok() {
        return jumlahStok;
    }

    public void setJumlahStok(int jumlahStok) {
        this.jumlahStok = jumlahStok;
    }

    
}
