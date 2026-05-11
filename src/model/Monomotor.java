package model;

public class Monomotor  extends Aeronave{

    public Monomotor(String modelo, double custoBaseManutencaoDia, double quantidadeDias) {
        super(modelo, custoBaseManutencaoDia, quantidadeDias);
    }

    @Override
    public double calcularManutencao(){

        double valorBase = super.calcularManutencao();

        double total = valorBase + (valorBase * 0.15);
        return total;
    }
}
