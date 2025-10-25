public class Main {
    public static void main(String[] args) {
        Conta minhaConta = new Conta("1232-6", "Bruno", 100.00);

        System.out.println("--- NOVO OBJETO CRIADO ---");
        System.out.println("Titular: " + minhaConta.getNomeTitular());
        System.out.println("Numero: " + " 1232-6");
        System.out.println("Saldo: " + minhaConta.getSaldo());

        double valorDeposito = 300.00;
        System.out.println("\n--- AÇÃO: DEPOSITAR R$" + valorDeposito + " ---");
        minhaConta.depositar(valorDeposito);

        double valorSaque = 200.00;
        System.out.println("\n--- AÇÃO: SACAR R$" + valorSaque + " ---");
        minhaConta.sacar(valorSaque);

        double saldo = minhaConta.getSaldo();
        System.out.println("Saldo total: R$" + minhaConta.getSaldo());
    }
}