package model.datastructure;

import model.entity.StokGudang;

import java.util.ArrayList;

public class Gudang implements IGudangStok {
    private final ArrayList<StokGudang> stokGudang;

    public Gudang() {
        this.stokGudang = new ArrayList<>();
    }

    @Override
    public boolean tambahAtauUpdateStok(StokGudang item) {
        if (item == null
                || item.getIdBantuan() == null
                || item.getIdBantuan().isBlank()
                || item.getJumlahStok() <= 0) {
            return false;
        }

        StokGudang old = cariStok(item.getIdBantuan());
        if (old == null) {
            stokGudang.add(item);
        } else if (old.getIdBantuan().equalsIgnoreCase(item.getIdBantuan())){
            return false;
        } else {
            if (item.getNamaBantuan() != null && !item.getNamaBantuan().isBlank()) {
                old.setNamaBantuan(item.getNamaBantuan());
            }
            old.setJumlahStok(old.getJumlahStok() + item.getJumlahStok());
        }
        return true;
    }

    @Override
    public boolean kurangiStok(String id, int jumlah) {
        StokGudang stok = cariStok(id);
        if (stok == null || jumlah <= 0 || stok.getJumlahStok() < jumlah) {
            return false;
        }

        stok.setJumlahStok(stok.getJumlahStok() - jumlah);
        return true;
    }

    @Override
    public StokGudang cariStok(String id) {
        if (id == null || id.isBlank()) {
            return null;
        }

        String idDicari = id.trim();
        for (StokGudang stok : stokGudang) {
            if (stok.getIdBantuan() != null
                    && stok.getIdBantuan().trim().equalsIgnoreCase(idDicari)) {
                return stok;
            }
        }
        return null;
    }

    @Override
    public ArrayList<StokGudang> getAllStok() {
        return new ArrayList<>(stokGudang);
    }
}
