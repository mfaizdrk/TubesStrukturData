package model.datastructure;

import model.entity.StokGudang;
import java.util.ArrayList;

public interface IGudangStok {
    
    boolean tambahAtauUpdateStok(StokGudang itemBaru);
    boolean kurangiStok(String idBantuan, int jumlah);
    StokGudang cariStok(String idBantuan);
    ArrayList<StokGudang> getAllStok();
}
