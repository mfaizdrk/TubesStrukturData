package model.datastructure;

import model.entity.JenisBantuan;
import model.entity.NodeBantuan;

public interface IListBantuan {
    
    NodeBantuan getHead();
    void insertLastBantuan(JenisBantuan bantuanBaru);
    NodeBantuan cariByIdBantuan(String idBantuan);
    boolean hapusByIdBantuan(String idBantuan);
    int hitungJumlahBantuan();
}
