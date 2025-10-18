public class CalculadorDeImpostos {

    public double calculaImposto(Tributavel t) {
        double imposto = t.getValorImposto();
        System.out.println("--- Cálculo de Imposto ---");
        System.out.println("Valor do imposto a ser pago: R$ " + imposto);
        return imposto;
    }
}
