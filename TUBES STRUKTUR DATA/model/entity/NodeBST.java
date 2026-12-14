package model.entity;

public class NodeBST {
    NodeBST left;
    NodeBST right;
    JenisBantuan bantuan;
    Posko posko;

    public NodeBST(JenisBantuan bantuan, Posko posko) {
        this.bantuan = bantuan;
        this.posko = posko;
        this.left = null;
        this.right = null;
    }

    
    public void setLeft(NodeBST left) {
        this.left = left;
    }


    public void setRight(NodeBST right) {
        this.right = right;
    }

    
    public void setBantuan(JenisBantuan bantuan) {
        this.bantuan = bantuan;
    }


    public void setPosko(Posko posko) {
        this.posko = posko;
    }


    public NodeBST getLeft() {
        return left;
    }

    public NodeBST getRight() {
        return right;
    }

    public JenisBantuan getBantuan() {
        return bantuan;
    }

    public Posko getPosko() {
        return posko;
    }

    
}
