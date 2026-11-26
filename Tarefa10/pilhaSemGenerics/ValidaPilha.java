package pilhaSemGenerics;
public class ValidaPilha {

    public void validar(Object topo) throws PilhaVaziaException {

        if (topo == null) {

            throw new PilhaVaziaException("Pilha vazia.");

        }

        // lógica de validação omitida​

    }

}
