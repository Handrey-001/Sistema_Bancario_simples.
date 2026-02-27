
public class ContaBancaria {

    private String titular;
    private double saldo;

    public ContaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        if(valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso!");
            return;
        } else {
            System.out.println("Valor inválido para depósito");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para saque ");
            return;
        } 
        else if (valor > saldo) {
            System.out.println("Saldo insuficiente!");
        }
        else {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
        }

    }

    public void exibirSaldo() {
        System.out.println("Saldo atual R$ " + saldo);
    }

    public String getTitular() {
        return titular;
    }

     
}