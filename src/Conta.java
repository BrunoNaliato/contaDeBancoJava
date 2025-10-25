public class Conta {
    private String numero;
    private String nomeTitular;
    private double saldo;

    public Conta(String numero, String nomeTitular, double saldo) {
        this.numero = numero;
        this.nomeTitular = nomeTitular;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void depositar(double valor) {
        if (saldo > valor) {
            this.saldo = this.saldo - valor;
            System.out.println("Saque de R$" + valor + " realizado.");
        } else if (valor > this.saldo) {
            System.out.println("Saldo insuficiente.");
        } else {
            System.out.println("Tem que ser positivo bro.");
        }
    }

    public void sacar(double valor) {
        if (saldo > valor) {
            this.saldo = this.saldo - valor;
            System.out.println("Saque de R$" + valor + " realizado.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
        }
    }
}
