package pilhaComGenerics;
import java.util.ArrayList;

public class Pilha <T>{
    ValidaPilha <T> valida = new ValidaPilha <> ();
    private T topo;
    public void set(T v) {
        this.topo = v;
    }

    private ArrayList<T> pilha = new ArrayList<>();

    public void push(T item){
        set(item);
        pilha.add(0, topo);
        return;
    }

    public T pop(){
        if (isEmpty()){
            return null;
        } else{
            T saida = pilha.get(0);
            pilha.remove(0);
            if (pilha.size() > 0) topo = pilha.get(0);
            else topo = null;            
            return saida;            
        }
    }

    public boolean isEmpty(){
        try {
            valida.validar(topo);

        } catch (PilhaVaziaException e) {

            System.out.println("Erro na validação: " + 
                                e.getMessage());
            return true;
        }
        return false;
    }

    
    public void printpilha(){

        for (int i = 0; i < this.pilha.size(); i++){
            System.out.printf("%s -> ", this.pilha.get(i));
        }
        System.out.println("\n");
        System.out.printf("\nO topo eh:%s\n", topo);
    }
    
}
