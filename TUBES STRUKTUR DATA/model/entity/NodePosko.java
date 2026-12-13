package model.entity;

import model.datastructure.ListBantuan;

public class NodePosko {
    NodePosko next;
    Posko data;
    ListBantuan bantuan;
    public NodePosko(Posko data) {
        this.data = data;
        this.next = null;
        this.bantuan = new ListBantuan();
    }

    public NodePosko getNext() {
        return next;
    }

    public void setNext(NodePosko next) {
        this.next = next;
    }

    public Posko getData() {
        return data;
    }

    public void setData(Posko data) {
        this.data = data;
    }

    public ListBantuan getBantuan() {
        return bantuan;
    }

    public void setBantuan(ListBantuan bantuan) {
        this.bantuan = bantuan;
    }
}
