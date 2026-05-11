package model;

public class Aeronave {
    public String modelo;
    public double custoBaseManutencaoDia;
    public double quantidadeDias;

    public Aeronave(String modelo, double custoBaseManutencaoDia, double quantidadeDias) {
        this.setModelo(modelo);
        this.setCustoBaseManutencaoDia(custoBaseManutencaoDia);
        this.setQuantidadeDias(quantidadeDias);
    }

    public double calcularManutencao(){
        double valorBase = this.getCustoBaseManutencaoDia() * this.getQuantidadeDias();
        return valorBase;
    }

    public void alterarQuantidadeDias(double novaQuantidadeDias){
        this.setQuantidadeDias(novaQuantidadeDias);
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    private double getCustoBaseManutencaoDia() {
        return custoBaseManutencaoDia;
    }

    public void setCustoBaseManutencaoDia(double custoBaseManutencaoDia) {
        this.custoBaseManutencaoDia = custoBaseManutencaoDia;
    }

    public double getQuantidadeDias() {
        return quantidadeDias;
    }

    public void setQuantidadeDias(double quantidadeDias) {
        this.quantidadeDias = quantidadeDias;
    }
}
