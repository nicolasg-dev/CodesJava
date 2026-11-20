public class Conta {
    ValidaSaldo valida = new ValidaSaldo();
    String extrato = "";
    double saldo;

    public Conta(double saldo){
        this.saldo = saldo;
    }

    double depositar(double valor) {
        try {
            if (valor < 0){
                throw new IllegalArgumentException("Valor não pode ser negativo");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println("Erro na validação: " + 
                                e.getMessage());
            return -1;
        }        
        this.saldo += valor;
        extrato += "Depositado: " + valor + "\n";
        return 0.0;
    }

    double sacar(double valor) {
        if (valor < 0) return -1;

        try {
            valida.validarSaldo(this.saldo, valor);
            
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro na validação: " + 
                                e.getMessage());
            return -1;                                
        }    
            this.saldo -= valor;
        extrato += "Retirado: " + valor + "\n";
        return 0;
    }

    int transferirValor(double valor, Conta outra) {
        if (valor <= this.saldo){
            outra.saldo += valor;
            this.saldo -= valor;
        } else {
            System.out.println("Essa operação viola as condições!");
            return -1;
        }
        extrato += "Transferido da conta atual para " + outra + ": " +"R$ " + valor + "\n";
        return 0;
    }

}

