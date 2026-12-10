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

    
    public void setLeft(NodeBST left) {
        this.left = left;
    }


    public void setRight(NodeBST right) {
        this.right = right;
    }

    
    public void setData(JenisBantuan data) {
        this.data = data;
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

    public JenisBantuan getData() {
        return data;
    }

    public Posko getPosko() {
        return posko;
    }

    
}
