package model.datastructure;

import model.entity.StokGudang;
import java.util.ArrayList;

public class Gudang implements IGudangStok{
    private ArrayList<StokGudang> stokGudang;

    public Gudang() {
        this.stokGudang = new ArrayList<>();
    }

}
