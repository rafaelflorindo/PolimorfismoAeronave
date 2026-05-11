package model;

public class Helicoptero extends Aeronave{

    public Helicoptero(String modelo, double custoBaseManutencaoDia, double quantidadeDias) {
        super(modelo, custoBaseManutencaoDia, quantidadeDias);
    }

    @Override
    public double calcularManutencao(){

        double valorBase = super.calcularManutencao();

        double total = valorBase + (valorBase * 0.15);
        return total;
    }
}
