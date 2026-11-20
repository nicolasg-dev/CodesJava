import java.util.Scanner;


public class Pilha {
    ValidaPilha valida = new ValidaPilha();
    No topo = null;

    public void push(int x){
        No novo = new No(x);
        novo.proximo = topo;
        topo = novo;

    }

    public int pop(){
        if (empty()) return -1;
        else {
            int saida;
            saida = topo.valor;
            topo = topo.proximo;
            return saida;
        }

    }

    public boolean empty(){
        try {
            valida.validar(topo);
            System.out.println("A pilha não está vazia.");
            return false;

        } catch (PilhaVaziaException e) {

            System.out.println("Erro na validação: " + 
                                e.getMessage());
            return true;
        }
    }

    public int top(){
        if (empty()) return -1;
        else return topo.valor;

    }

}
