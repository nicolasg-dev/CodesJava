public class ValidaSaldo {

    public void validarSaldo(double saldo, double valor) throws SaldoInsuficienteException {

        if (valor > saldo) {

            throw new SaldoInsuficienteException("Saldo insuficiente.");

        }

        // lógica de validação omitida​

    }

}
