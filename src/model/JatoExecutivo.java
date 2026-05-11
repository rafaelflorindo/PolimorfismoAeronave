package model;

public class JatoExecutivo  extends Aeronave{

    public JatoExecutivo(String modelo, double custoBaseManutencaoDia, double quantidadeDias) {
        super(modelo, custoBaseManutencaoDia, quantidadeDias);
    }

    @Override
    public double calcularManutencao(){

        double valorBase = super.calcularManutencao();

        double total = valorBase + (valorBase * 0.15);
        return total;
    }
}
