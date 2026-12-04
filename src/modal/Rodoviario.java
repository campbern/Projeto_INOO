package logitech.modal;

public class Rodoviario extends ModalPadrao {
    @Override protected double custoPorKm() { return 1.50; }
    @Override protected double custoPorKg() { return 0.40; }
    @Override protected double velocidadeMediaKmH() { return 60; }
    @Override protected double tempoManuseioH() { return 2; }
    @Override protected double fatorEmissao() { return 0.062; }
    @Override public double getCapacidadeKg() { return 20000; }
}
