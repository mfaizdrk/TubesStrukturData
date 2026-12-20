package model.datastructure;

import java.util.ArrayList;

import model.entity.JenisBantuan;
import model.entity.NodeBST;
import model.entity.Posko;

public class BSTPrioritas implements IBSTPrioritas{
    private NodeBST root;

    public BSTPrioritas() {
        this.root = null;
    }

    @Override
    public void insert(JenisBantuan bantuan, Posko posko){
        if(bantuan != null && posko != null){
            this.root = insertRec(root, bantuan, posko);
        }
    }
    private NodeBST insertRec(NodeBST current, JenisBantuan bantuan, Posko posko){
        if(current == null){
            return new NodeBST(bantuan, posko);
        } else {
            int prioritasBaru = bantuan.getPrioritas();
            int prioritasSekarang = getPrioritasNode(current);
            if(prioritasBaru < prioritasSekarang){
                current.setLeft(insertRec(current.getLeft(), bantuan, posko));
            } else {
                current.setRight(insertRec(current.getRight(), bantuan, posko));
            }
        }
        return current;
    }


    @Override
    public boolean delete(JenisBantuan bantuan, Posko posko){
        boolean terhapus = false;
        if(bantuan != null && posko != null && this.root != null){
            int[] status = new int[1];
            this.root = deleteRec(this.root, bantuan, posko, status);
            terhapus = status[0] == 1;
        }
        return terhapus;
    }
    private NodeBST deleteRec(NodeBST current, JenisBantuan bantuan, Posko posko, int[] status){
        if(current != null){
            if(isNodeCocok(current, bantuan, posko)){
                status[0] = 1;
                if(current.getLeft() == null && current.getRight() == null){
                    current = null;
                } else if (current.getLeft() == null){
                    current = current.getRight();
                } else if (current.getRight() == null){
                    current = current.getLeft();
                } else {
                    NodeBST suksesor = cariMinNode(current.getRight());
                    current.setBantuan(suksesor.getBantuan());
                    current.setPosko(suksesor.getPosko());
                    current.setRight(hapusNodeTertentu(current.getRight(), suksesor));
                }
            } else {
                int prioritasTarget = bantuan.getPrioritas();
                int priotitasSekarang = getPrioritasNode(current);
                if (prioritasTarget < priotitasSekarang) {
                    current.setLeft(deleteRec(current.getLeft(), bantuan, posko, status));
                } else {
                    current.setRight(deleteRec(current.getRight(), bantuan, posko, status));
                }
            }
        }
        return current;
    }
    private NodeBST hapusNodeTertentu(NodeBST current, NodeBST target){
        if(current != null && target != null){
            if(current == target){
                if(current.getLeft() == null && current.getRight() == null){
                    current = null;
                } else if (current.getLeft() == null){
                    current = current.getRight();
                } else if (current.getRight() == null){
                    current = current.getLeft();
                } else {
                    NodeBST suksesor = cariMinNode(current.getRight());
                    current.setBantuan(suksesor.getBantuan());
                    current.setPosko(suksesor.getPosko());
                    current.setRight(hapusNodeTertentu(current.getRight(), suksesor));
                }
            }  else if (getPrioritasNode(target) < getPrioritasNode(current)){
                current.setLeft(hapusNodeTertentu(current.getLeft(), target));
            } else {
                current.setLeft(hapusNodeTertentu(current.getLeft(), target));
                if(current.getLeft() != null || current.getRight() != null){
                    current.setRight(hapusNodeTertentu(current.getRight(), target));
                }
            }
        }
        return current;
    }


    @Override
    public ArrayList<NodeBST> cariByPrioritas(int prioritas){
        ArrayList<NodeBST> hasil = new ArrayList<>();
        cariByPrioritasRec(this.root, prioritas, hasil);
        return hasil;
    }
    private void cariByPrioritasRec(NodeBST current, int prioritas, ArrayList<NodeBST> temp){
        if(current != null){
            int prioritasSekarang = getPrioritasNode(current);
            if(prioritas < prioritasSekarang){
                cariByPrioritasRec(current.getLeft(), prioritas, temp);
            } else if (prioritas > prioritasSekarang){
                cariByPrioritasRec(current.getRight(), prioritas, temp);
            } else {
                cariByPrioritasRec(current.getLeft(), prioritas, temp);
                temp.add(current);
                cariByPrioritasRec(current.getRight(), prioritas, temp);
            }
        }
    }


    @Override
    public NodeBST getMin(){
        return cariMinNode(this.root);
    }
    private NodeBST cariMinNode(NodeBST node){
        NodeBST hasil = null;
        if(node != null){
            NodeBST curr = node;
            while(curr.getLeft() != null){
                curr = curr.getLeft();
            }
            hasil = curr;
        }
        return hasil;
    }


    @Override
    public NodeBST getMax(){
        return cariGetMaxNode(this.root);
    }
    private NodeBST cariGetMaxNode(NodeBST node){
        NodeBST hasil = null;
        if(node != null){
            NodeBST curr = node;
            while(curr.getRight() != null){
                curr = curr.getRight();
            }
            hasil = curr;
        }
        return hasil;
    }


    @Override
    public int getHeight(){
        return hitungTinggiRec(this.root);
    }
    private int hitungTinggiRec(NodeBST current){
        int tinggi = 0;
        if(current != null){
            int tinggiKiri = hitungTinggiRec(current.getLeft());
            int tinggiKanan = hitungTinggiRec(current.getRight());
            if(tinggiKiri >= tinggiKanan){
                tinggi = 1 + tinggiKiri;
            } else {
                tinggi = 1 + tinggiKanan;
            }
        }
        return tinggi;
    }


    @Override
    public int getJumlahNode(){
        return hitungJumlahNodeRec(this.root);
    }
    private int hitungJumlahNodeRec (NodeBST current){
        int jumlah = 0;
        if(current != null){
            jumlah = 1 + hitungJumlahNodeRec(current.getLeft()) + hitungJumlahNodeRec(current.getRight());
        }
        return jumlah;
    }


    public void printInOrder(){
        inOrderRec(this.root);
    }
    private void inOrderRec(NodeBST current){
        if (current != null) {
            inOrderRec(current.getLeft());
            System.out.println(cetak(current));
            inOrderRec(current.getRight());
        }
    }

    public void printPreOrder(){
        preOrderRec(this.root);
    }
    private void preOrderRec(NodeBST current){
        if (current != null) {
            System.out.println(cetak(current));
            preOrderRec(current.getLeft());
            preOrderRec(current.getRight());
        }
    }

    public void printPostOrder(){
        postOrderRec(this.root);
    }
    private void postOrderRec(NodeBST current){
        if (current != null) {
            postOrderRec(current.getLeft());
            postOrderRec(current.getRight());
            System.out.println(cetak(current));
        }
    }

    private int getPrioritasNode(NodeBST node) {
        int prioritas = 0;
        if (node != null && node.getBantuan() != null) {
            prioritas = node.getBantuan().getPrioritas();
        }
        return prioritas;
    }

    private boolean isNodeCocok(NodeBST node, JenisBantuan bantuan, Posko posko){
        boolean cocok = false;
        if(node != null && node.getBantuan() != null && node.getPosko() != null){
            boolean bantuanSama = (node.getBantuan() == bantuan) || 
                            (node.getBantuan().getIdBantuan() != null &&
                            bantuan.getIdBantuan() != null &&
                            node.getBantuan().getIdBantuan().equalsIgnoreCase(bantuan.getIdBantuan()));

            boolean poskoSama = (node.getPosko() == posko) ||
                            (node.getPosko().getId() != null &&
                            posko.getId() != null &&
                            node.getPosko().getId().equalsIgnoreCase(posko.getId()));

            cocok = bantuanSama && poskoSama;
        }
        return cocok;
    }

    private String cetak(NodeBST node){
        String teks = "-";
        if (node != null && node.getBantuan() != null && node.getPosko() != null) {
            teks = node.getBantuan().getNamaBantuan()
                    + " (Kebutuhan Kurang: " + (node.getBantuan().getJumlahDiminta()-node.getBantuan().getJumlahTersalur()) 
                    + " - Prioritas: " + node.getBantuan().getPrioritas() + ")"
                    + " - Posko: " + node.getPosko().getNama()
                    + " [" + node.getPosko().getId() + "]";
        }
        return teks;
    }

}
