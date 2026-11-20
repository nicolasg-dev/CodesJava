import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int num;
        int valor;
        Scanner scanner = new Scanner(System.in);

        Pilha pilha = new Pilha();

        System.out.print("Digite o valor para ser inserido na pilha: ");
        valor = scanner.nextInt();
        pilha.push(valor);

        num = pilha.top();
        System.out.printf("Topo: %d\n", num);

        System.out.print("Digite o valor para ser inserido na pilha: ");
        valor = scanner.nextInt();
        pilha.push(valor);


        num = pilha.pop();
        System.out.printf("Removeu-se: %d\n", num);

        num = pilha.pop();
        System.out.printf("Removeu-se: %d\n", num);

        num = pilha.pop();
        scanner.close();
    }
}
