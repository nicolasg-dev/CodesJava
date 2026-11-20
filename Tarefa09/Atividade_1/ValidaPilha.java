public class ValidaPilha {

    public void validar(No topo) throws PilhaVaziaException {

        if (topo == null) {

            throw new PilhaVaziaException("Pilha vazia.");

        }

        // lógica de validação omitida​

    }

}
