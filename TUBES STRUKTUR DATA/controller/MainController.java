package controller;

import view.LogistikView;

public class MainController {
    private GudangController gudangController;
    private PoskoController poskoController;
    private LogistikView view;

    public MainController(GudangController gudangController, PoskoController poskoController, LogistikView view) {
        this.gudangController = gudangController;
        this.poskoController = poskoController;
        this.view = view;
    }

    public void jalankan(){
        boolean run = true;
        while(run){
            int pilihan = view.menuUtama();
            switch (pilihan){
                case 1:
                    gudangController.jalankanMenuGudang();
                    break;
                case 2:
                    poskoController.jalankanMenuPosko();
                    break;
                case 3:
                    run = false;
                    System.out.println("Program selesai. Terima kasih.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

}
