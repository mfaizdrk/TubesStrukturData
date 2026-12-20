package model.datastructure;

import model.entity.JenisBantuan;
import model.entity.NodeBantuan;
import model.entity.NodePosko;
import model.entity.Posko;

public class ListPosko implements IListPosko {
    private NodePosko head;

    public ListPosko() {
        this.head = null;
    } 
    @Override
    public NodePosko getHead() {
        return this.head;
    }   
    @Override
    public void insertFirstPosko(Posko posko) {
        if (posko != null && posko.getId() != null && !posko.getId().trim().isEmpty()) {
            if (cariByIdPosko(posko.getId()) == null) {
                NodePosko nodeBaru = new NodePosko(posko);
                nodeBaru.setNext(this.head);
                this.head = nodeBaru;
            }
        }
    }
    @Override
    public NodePosko cariByIdPosko(String idPosko) {
        NodePosko hasil = null;
        if (idPosko != null && !idPosko.trim().isEmpty()) {
            String targetId = idPosko.trim();
            NodePosko curr = this.head;
            while (curr != null && hasil == null) {
                if (isPoskoCocok(curr, targetId)) {
                    hasil = curr;
                } else {
                    curr = curr.getNext();
                }
            }
        }
        return hasil;
    }
    @Override
    public boolean hapusByIdPosko(String idPosko) {
        boolean terhapus = false;
        if (this.head != null && idPosko != null && !idPosko.trim().isEmpty()) {
            String targetId = idPosko.trim();
            if (isPoskoCocok(this.head, targetId)) {
                this.head = this.head.getNext();
                terhapus = true;
            } else {
                NodePosko prev = this.head;
                NodePosko curr = this.head.getNext();
                while (curr != null && !terhapus) {
                    if (isPoskoCocok(curr, targetId)) {
                        prev.setNext(curr.getNext());
                        terhapus = true;
                    } else {
                        prev = curr;
                        curr = curr.getNext();
                    }
                }
            }
        }
        return terhapus;
    }

    @Override
    public boolean tambahBantuanKePosko(String idPosko, JenisBantuan bantuan) {
        boolean berhasil = false;
        if (bantuan != null && bantuan.getIdBantuan() != null && !bantuan.getIdBantuan().trim().isEmpty()) {
            NodePosko poskoNode = cariByIdPosko(idPosko);
            if (poskoNode != null && poskoNode.getBantuan() != null) {
                String namaBaru = bantuan.getNamaBantuan().trim();
                int prioritasBaru = bantuan.getPrioritas();

                NodeBantuan existingNode = null;
                NodeBantuan curr = poskoNode.getBantuan().getHead();
                while (curr != null && existingNode == null) {
                    JenisBantuan data = curr.getData();
                    if (data != null && data.getNamaBantuan() != null) {
                        String namaLama = data.getNamaBantuan().trim();
                        if (namaLama.equalsIgnoreCase(namaBaru) && data.getPrioritas() == prioritasBaru) {
                            existingNode = curr;
                        }
                    }
                    curr = curr.getNext();
                }

                if (existingNode == null) {
                    poskoNode.getBantuan().insertLastBantuan(bantuan);
                    berhasil = true;
                } else {
                    JenisBantuan existing = existingNode.getData();
                    existing.setJumlahDiminta(existing.getJumlahDiminta() + bantuan.getJumlahDiminta());
                    berhasil = true;
                }
            }
        }
        return berhasil;
    }

    @Override
    public NodeBantuan cariBantuanDiPosko(String idPosko, String idBantuan) {
        NodeBantuan hasil = null;
        if (idBantuan != null && !idBantuan.trim().isEmpty()) {
            NodePosko poskoNode = cariByIdPosko(idPosko);
            if (poskoNode != null && poskoNode.getBantuan() != null) {
                hasil = poskoNode.getBantuan().cariByIdBantuan(idBantuan.trim());
            }
        }
        return hasil;
    }
    @Override
    public boolean hapusBantuanDiPosko(String idPosko, String idBantuan) {
        boolean terhapus = false;
        if (idBantuan != null && !idBantuan.trim().isEmpty()) {
            NodePosko poskoNode = cariByIdPosko(idPosko);
            if (poskoNode != null && poskoNode.getBantuan() != null) {
                terhapus = poskoNode.getBantuan().hapusByIdBantuan(idBantuan.trim());
            }
        }
        return terhapus;
    }
    @Override
    public boolean cekBantuanDiPosko(String idPosko, String idBantuan) {
        return cariBantuanDiPosko(idPosko, idBantuan) != null;
    }
    @Override
    public int hitungJumlahPosko() {
        int jumlah = 0;
        NodePosko curr = this.head;
        while (curr != null) {
            jumlah++;
            curr = curr.getNext();
        }
        return jumlah;
    }
    @Override
    public int hitungPoskoByBantuan(String idBantuan) {
        int jumlah = 0;
        if (idBantuan != null && !idBantuan.trim().isEmpty()) {
            String targetId = idBantuan.trim();
            NodePosko curr = this.head;
            while (curr != null) {
                if (curr.getBantuan() != null && curr.getBantuan().cariByIdBantuan(targetId) != null) {
                    jumlah++;
                }
                curr = curr.getNext();
            }
        }
        return jumlah;
    }

    private boolean isPoskoCocok(NodePosko node, String targetIdTrimmed) {
        return node != null && node.getData() != null && node.getData().getId() != null && node.getData().getId().trim().equalsIgnoreCase(targetIdTrimmed);
    }
}
