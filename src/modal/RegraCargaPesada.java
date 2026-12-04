package logitech.modal;

/**
 * Regra unica da sobretaxa de carga pesada, usada por todos os modais.
 * Mudar a regra (ex.: 8% acima de 2000 kg) e alterar somente este metodo.
 */
public final class RegraCargaPesada {

    private RegraCargaPesada() {
    }

    public static double fator(double pesoKg) {
        if (pesoKg > 1000) {
            return 1.05;
        }
        return 1.0;
    }
}
