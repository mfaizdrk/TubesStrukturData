package model.datastructure;

import model.entity.JenisBantuan;
import model.entity.NodeBantuan;

public class ListBantuan implements IListBantuan{
    private NodeBantuan head;

    public ListBantuan() {
        this.head = null;
    }

    @Override
    public NodeBantuan getHead(){
        return this.head;
    }

    @Override
    public void insertLastBantuan(JenisBantuan bantuanBaru){
        if (bantuanBaru != null){
            NodeBantuan nodeBaru = new NodeBantuan(bantuanBaru);
            if(this.head == null){
                this.head = nodeBaru;
            }else{
                NodeBantuan current = this.head;
                while (current.getNext() != null){
                    current = current.getNext();
                }
                current.setNext(nodeBaru);
            }
        }
    }

    @Override
    public NodeBantuan cariByIdBantuan(String idBantuan){
        NodeBantuan hasil = null;
        if(idBantuan != null && !idBantuan.isBlank()){
            String idDicari = idBantuan.trim();
            NodeBantuan current = this.head;
            while (current != null && hasil == null){
                if(isIdCocok(current, idDicari)){
                    hasil = current;
                }
                current = current.getNext();
            }
        }
        return hasil;
    }

    @Override
    public boolean hapusByIdBantuan(String idBantuan){
        boolean terhapus = false;
        if(idBantuan != null && !idBantuan.isBlank() && this.head != head){
            String idDicari = idBantuan.trim();
            if(isIdCocok(this.head, idDicari)){
                this.head = this.head.getNext();
                terhapus = true;
            }else{
                NodeBantuan previous = this.head;
                NodeBantuan current = this.head.getNext();
                while (current != null && !terhapus) {
                    if (isIdCocok(current, idDicari)) {
                        previous.setNext(current.getNext());
                        terhapus = true;
                    } else {
                        previous = current;
                        current = current.getNext();
                    }
                }
            }
            
        }
        return terhapus;
    }
    
    @Override
    public int hitungJumlahBantuan(){
        int jumlah = 0;
        NodeBantuan current = this.head;
        while(current != null){
            jumlah++;
            current = current.getNext();
        }
        return jumlah;
    }
    private boolean isIdCocok(NodeBantuan node, String idDicari) {
        boolean cocok = false;
        if (node != null && node.getData() != null && node.getData().getIdBantuan() != null) {
            cocok = node.getData().getIdBantuan().trim().equalsIgnoreCase(idDicari);
        }
        return cocok;
    }

}
