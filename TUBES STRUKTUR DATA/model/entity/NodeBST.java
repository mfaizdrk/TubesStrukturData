package model.entity;

public class NodeBST {
    NodeBST left;
    NodeBST right;
    JenisBantuan data;
    Posko posko;
    public NodeBST(JenisBantuan data, Posko posko) {
        this.data = data;
        this.posko = posko;
        this.left = null;
        this.right = null;
    }
}
