public abstract class Conta {

    private int agencia;
    private int numero;
    protected double saldo; // 'protected' para acesso pelas classes filhas

    public Conta(int agencia, int numero, double saldoInicial) {
        if (agencia <= 0 || numero <= 0) {
            throw new IllegalArgumentException("Agência e número da conta devem ser positivos.");
        }
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldoInicial;
        System.out.println("Conta " + this.numero + " criada com sucesso. Saldo inicial: " + this.saldo);
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de " + valor + " realizado. Saldo atual: " + this.saldo);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public boolean sacar(double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de " + valor + " realizado. Saldo atual: " + this.saldo);
            return true;
        } else {
            System.out.println("Saque de " + valor + " falhou. Saldo insuficiente. Saldo atual: " + this.saldo);
            return false;
        }
    }

    public boolean transferir(double valor, Conta destino) {
        if (this.sacar(valor)) { // Reutiliza a lógica de saque (com taxa, se for CC)
            destino.depositar(valor);
            System.out.println("Transferência de " + valor + " para conta " + destino.getNumero() + " realizada com sucesso.");
            return true;
        }
        System.out.println("Transferência falhou por saldo insuficiente.");
        return false;
    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }
}
