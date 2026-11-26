import java.util.Scanner;

import cliente.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GUI gui = new GUI ();

        gui.executar();

        scanner.close();
    }
}
