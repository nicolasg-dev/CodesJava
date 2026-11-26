package cliente;

import java.util.Scanner;
import pilhaSemGenerics.*;

public class GUI{
    PilhaSemGenerics     pilha = new PilhaSemGenerics();
    Scanner scanner = new Scanner(System.in);
    public void executar() {
        int opcao;
        do {
            System.out.println("\nA sua pilha está assim:\n");
            pilha.printpilha();
            System.out.println("\nO que deseja fazer:");
            System.out.println("1. Empilhar número");
            System.out.println("2. Empilhar string");
            System.out.println("3. Desempilhar");
            System.out.println("4. Sair");
            System.out.print("Opção: ");
            opcao = //Integer.parseInt(scanner.nextLine());
                    scanner.nextInt();

            switch (opcao) {
                case 1 -> empilharMenu(1);
                case 2 -> empilharMenu(2);
                case 3 -> pilha.pop();
                case 4 -> System.out.println("\nSaindo. ");
                default -> System.out.println("\nOpção inválida. ");

            }
        } while (opcao != 4);



    }
    private void empilharMenu(int type){
        System.out.print("\nQual objeto deseja empilhar: ");
        scanner.nextLine();
        Object obj = "";
        switch (type) {
            case 1 -> obj = scanner.nextDouble();
            case 2 -> obj = scanner.nextLine();
            default -> System.out.println("\nOpção inválida. ");
        }        
        pilha.push(obj);
    }

}


