package model.datastructure;

import model.entity.Posko;
import model.entity.NodePosko;

public class ListPosko implements IListPosko{
    private NodePosko head;

    public ListPosko() {
        this.head = null;
    }

}
