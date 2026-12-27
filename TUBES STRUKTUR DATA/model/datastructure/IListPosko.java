package model.datastructure;

import model.entity.Posko;
import model.entity.NodePosko;
import model.entity.JenisBantuan;
import model.entity.NodeBantuan;

public interface IListPosko {
    
    NodePosko getHead();
    void insertFirstPosko(Posko posko);
    NodePosko cariByIdPosko(String idPosko);
    boolean hapusByIdPosko(String idPosko);
    boolean tambahBantuanKePosko(String idPosko, JenisBantuan bantuan);
    NodeBantuan cariBantuanDiPosko(String idPosko, String idBantuan);
    boolean hapusBantuanDiPosko(String idPosko, String idBantuan);
    boolean cekBantuanDiPosko(String idPosko, String idBantuan);
    int hitungJumlahPosko();
    int hitungPoskoByBantuan(String idBantuan);
}
