import model.Helicoptero;
public class Main {
    public static void main(String[] args) {
        Helicoptero helio = new Helicoptero("model1", 10000.00, 2);
        System.out.println(helio.calcularManutencao());

        helio.alterarQuantidadeDias(4);
        System.out.println(helio.calcularManutencao());
    }
}