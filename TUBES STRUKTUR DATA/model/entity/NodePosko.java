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
}
