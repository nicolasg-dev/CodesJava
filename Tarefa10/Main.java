import java.util.Scanner;

import cliente.GUI_generics;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GUI_generics gui = new GUI_generics ();

        gui.executar();

        scanner.close();
    }
}