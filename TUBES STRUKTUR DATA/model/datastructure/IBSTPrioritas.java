package model.datastructure;

import model.entity.JenisBantuan;
import model.entity.Posko;
import model.entity.NodeBST;
import java.util.ArrayList;

public interface IBSTPrioritas {
    
    void insert(JenisBantuan bantuan, Posko posko);
    boolean delete(JenisBantuan bantuan, Posko posko);
    ArrayList<NodeBST> cariByPrioritas(int prioritas);
    NodeBST getMin();
    NodeBST getMax();
    int getHeight();
    int getJumlahNode();
    void printInOrder();
    void printPreOrder();
    void printPostOrder();

}
