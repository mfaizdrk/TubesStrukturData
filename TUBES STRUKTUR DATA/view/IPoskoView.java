package view;

import java.util.ArrayList;
import model.entity.NodeBantuan;
import model.entity.NodePosko;

public interface IPoskoView {
    
    int menuPosko();
    void tampilkanPosko(NodePosko node);
    void tampilkanDaftarPosko(ArrayList<NodePosko> daftarNode);
    void tampilkanBantuan(NodeBantuan node);
    void tampilkanDaftarBantuan(NodePosko nodePosko);
}
