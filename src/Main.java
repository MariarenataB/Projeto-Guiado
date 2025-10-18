public class Main {

    public static void main(String[] args) {

        System.out.println("======== Simulação Bancária POO ========");


        ContaCorrente cc1 = new ContaCorrente(1001, 12345, 1000.00);
        ContaPoupanca cp1 = new ContaPoupanca(1001, 54321, 500.00);

        Cliente joao = new Cliente("João da Silva", "123.456.789-00");
        joao.adicionarConta(cc1);
        joao.adicionarConta(cp1);

        System.out.println("\n========================================");


        System.out.println("\n--- Operações de Saque (Polimorfismo) ---");

        cc1.sacar(100.00);

        cp1.sacar(100.00);

        System.out.println("\n--- Operação de Transferência ---");

        cc1.transferir(200.00, cp1);

        System.out.println("\n--- Saldos Finais ---");
        System.out.println("CC Saldo Final: " + cc1.getSaldo()); // 1000 - 100.50 - 200.50 = 699.00
        System.out.println("CP Saldo Final: " + cp1.getSaldo()); // 500 - 100.00 + 200.00 = 600.00

        System.out.println("\n========================================");


        System.out.println("--- Uso da Interface Tributavel ---");

        CalculadorDeImpostos calculadora = new CalculadorDeImpostos();

        calculadora.calculaImposto(cc1);


        System.out.println("\n(Nota: A ContaPoupanca não pode ser passada, pois não é Tributavel).");
        System.out.println("========================================");
    }
}