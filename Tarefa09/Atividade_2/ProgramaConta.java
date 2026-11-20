//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class ProgramaConta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();
        System.out.print("Endereço do cliente: ");
        String ender = scanner.nextLine();
        System.out.print("Especial (true/false): ");
        boolean especial = scanner.nextBoolean();
        System.out.print("Saldo: ");
        double saldo = scanner.nextDouble();
        System.out.println("Cliente criado com sucesso.");
        Cliente cliente1 = new Cliente(nome, ender, especial, saldo);
        
        scanner.nextLine();

        cliente1.print();

        double quanto;

        System.out.println("- Depósito -");
        System.out.print("Quanto vai depositar (conta 1): ");
        quanto = (scanner.nextDouble());
        
        cliente1.conta.depositar(quanto);
        cliente1.print();

        System.out.println("- Sacar -");
        System.out.print("Quanto vai sacar (conta 1): ");
        quanto = (scanner.nextDouble());
        
        cliente1.conta.sacar(quanto);
        cliente1.print();

        scanner.close();
    }
}