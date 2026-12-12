package model.entity;

public class NodeBantuan {
    NodeBantuan next;
    JenisBantuan data;
    public NodeBantuan(JenisBantuan data) {
        this.data = data;
        this.next = null;
    }

    public NodeBantuan getNext(){
        return next;
    }

    public void setNext(NodeBantuan next){
        this.next = next;
    }

    public JenisBantuan getData(){
        return data;
    }

    public void setData(JenisBantuan data){
        this.data = data;
    }
}
