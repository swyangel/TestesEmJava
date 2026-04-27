public class ContaBancaria {

    private double saldo;

    // Construtor
    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Consultar saldo
    public double getSaldo() {
        return saldo;
    }

    // Depositar
    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de depósito inválido");
        }
        saldo += valor;
    }

    // Sacar
    public void sacar(double valor) {
        if (valor > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque inválido");
        }
        saldo -= valor;
    }
}