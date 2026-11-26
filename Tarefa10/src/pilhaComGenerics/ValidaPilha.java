package pilhaComGenerics;

public class ValidaPilha <T>{

    public void validar(T topo) throws PilhaVaziaException {

        if (topo == null) {

            throw new PilhaVaziaException("Pilha vazia.");

        }

        // lógica de validação omitida​

    }

}
