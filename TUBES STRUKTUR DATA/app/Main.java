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
