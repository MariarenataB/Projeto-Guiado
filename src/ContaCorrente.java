public class ContaCorrente extends Conta implements Tributavel {

    private final double TAXA_SAQUE = 0.50; // Taxa fixa por saque
    private final double ALIQUOTA_IMPOSTO = 0.01; // 1%

    public ContaCorrente(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        double valorTotalSaque = valor + TAXA_SAQUE;

        if (this.saldo >= valorTotalSaque) {
            this.saldo -= valorTotalSaque;
            System.out.println("[CC] Saque com taxa de R$" + TAXA_SAQUE + " realizado. Saldo atual: " + this.saldo);
            return true;
        } else {
            System.out.println("[CC] Saque de " + valor + " (com taxa) falhou. Saldo insuficiente. Saldo atual: " + this.saldo);
            return false;
        }
    }

    @Override
    public double getValorImposto() {
        return this.saldo * ALIQUOTA_IMPOSTO;
    }
}
