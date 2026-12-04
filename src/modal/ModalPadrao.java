package logitech.modal;

import logitech.calculo.ResultadoBase;

/**
 * Template Method: a formula da secao 3.2 fica escrita uma unica vez aqui.
 * Cada modal so informa seus parametros (secao 3.1).
 */
public abstract class ModalPadrao implements Modal {

    protected abstract double custoPorKm();

    protected abstract double custoPorKg();

    protected abstract double velocidadeMediaKmH();

    protected abstract double tempoManuseioH();

    protected abstract double fatorEmissao();

    @Override
    public final ResultadoBase calcularBase(double pesoKg, double distanciaKm) {
        double frete = (distanciaKm * custoPorKm() + pesoKg * custoPorKg())
                * RegraCargaPesada.fator(pesoKg);
        double tempo = distanciaKm / velocidadeMediaKmH() + tempoManuseioH();
        double co2 = (pesoKg / 1000.0) * distanciaKm * fatorEmissao();
        return new ResultadoBase(frete, tempo, co2);
    }
}
