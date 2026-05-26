public class ContaBancaria {

    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void exibirExtrato(){
        System.out.println("Titular: " + titular + " | Saldo: R$ "+ saldo);
    }

public void sacar(double valor) {
    if (valor <=0) {
        System.out.println("Valor invalido!");
        return;
    }

    if (valor <= this.saldo) {
        this.saldo -= valor;
        System.out.println("saque realizado com sucesso!");
    } else {
        System.out.println("Saldo insuficiente");
    }
}
}