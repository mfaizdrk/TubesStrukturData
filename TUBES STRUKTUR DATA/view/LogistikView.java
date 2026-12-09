package view;

import java.util.Scanner;

public class LogistikView implements IPoskoView, IGudangView {
    private Scanner scanner;

    public LogistikView() {
        scanner = new Scanner(System.in);
    }

    public int menuUtama() {
        System.out.println("=== Menu Utama ===");
        System.out.println("1. Menu Gudang");
        System.out.println("2. Menu Posko");
        System.out.println("3. Keluar");
        System.out.print("Pilih menu: ");
        return scanner.nextInt();
    }
}
