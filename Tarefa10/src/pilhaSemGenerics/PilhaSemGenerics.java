package pilhaSemGenerics;
import java.util.ArrayList;

public class PilhaSemGenerics {
    ValidaPilha valida = new ValidaPilha();
    private ArrayList<Object> pilha = new ArrayList<>();
    private Object topo = "";

    public int push(Object obj){
        pilha.add(0, obj);
        topo = pilha.get(0);
        return 0;
    }

    public int pop(){
        if (isEmpty()){
            return -1;
        } else{
            pilha.remove(0);
            if (pilha.size() > 0) topo = pilha.get(0);
            else topo = null;
            return 0;            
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
