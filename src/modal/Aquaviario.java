package logitech.modal;

public class Aquaviario extends ModalPadrao {
    @Override protected double custoPorKm() { return 0.60; }
    @Override protected double custoPorKg() { return 0.15; }
    @Override protected double velocidadeMediaKmH() { return 30; }
    @Override protected double tempoManuseioH() { return 24; }
    @Override protected double fatorEmissao() { return 0.016; }
    @Override public double getCapacidadeKg() { return 100000; }
}
