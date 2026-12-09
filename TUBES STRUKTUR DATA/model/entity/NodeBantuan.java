package model.entity;

public class NodeBantuan {
    NodeBantuan next;
    JenisBantuan data;
    public NodeBantuan(JenisBantuan data) {
        this.data = data;
        this.next = null;
    }
}
