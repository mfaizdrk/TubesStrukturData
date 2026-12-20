package app;

import controller.*;
import model.datastructure.*;
import model.service.DistribusiService;
import view.LogistikView;


public class Main {
    public static void main(String[] args) {
        IListPosko listPosko = new ListPosko();
        IGudangStok listGudangStok = new Gudang();
        IBSTPrioritas bstPrioritas = new BSTPrioritas();

        DistribusiService distribusiService = new DistribusiService(listPosko, listGudangStok, bstPrioritas);
        LogistikView view = new LogistikView();

        GudangController gudangController = new GudangController(distribusiService, view);
        PoskoController poskoController = new PoskoController(distribusiService, view);
        MainController mainController = new MainController(gudangController, poskoController, view);

        mainController.jalankan();
        
    }
}

/*
Macam-macam bantuan dan id-nya
Makanan -> id: M1
Air Bersih -> id: A1
Obat -> id: O1
Tenda -> id: T1
Selimut -> id: S1
Genset listrik -> id: G1
Pakaian -> id: P1
Bahan Masak -> id: B1
*/