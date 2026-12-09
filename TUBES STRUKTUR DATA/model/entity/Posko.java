package model.entity;

public class Posko {
    private String id;
    private String nama;
    private String alamat;
    private int jumlahPengungsi;

    public Posko(String id, String nama, String alamat, int jumlahPengungsi) {
        this.id = id;
        this.nama = nama;
        this.alamat = alamat;
        this.jumlahPengungsi = jumlahPengungsi;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public int getJumlahPengungsi() {
        return jumlahPengungsi;
    }

    public void setJumlahPengungsi(int jumlahPengungsi) {
        this.jumlahPengungsi = jumlahPengungsi;
    }
    
    

}
