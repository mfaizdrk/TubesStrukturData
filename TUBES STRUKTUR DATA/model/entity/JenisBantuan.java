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

    public String getIdBantuan() {
        return idBantuan;
    }

    public String getNamaBantuan() {
        return namaBantuan;
    }

    public void setNamaBantuan(String namaBantuan) {
        this.namaBantuan = namaBantuan;
    }

    public int getJumlahDiminta() {
        return jumlahDiminta;
    }

    public void setJumlahDiminta(int jumlahDiminta) {
        this.jumlahDiminta = jumlahDiminta;
    }

    public int getJumlahTersalur() {
        return jumlahTersalur;
    }

    public void setJumlahTersalur(int jumlahTersalur) {
        this.jumlahTersalur = jumlahTersalur;
    }

    public int getPrioritas() {
        return prioritas;
    }

    public void setPrioritas(int prioritas) {
        this.prioritas = prioritas;
    }

    

}
