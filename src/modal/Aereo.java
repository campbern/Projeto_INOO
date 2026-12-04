package logitech.modal;

public class Aereo extends ModalPadrao {
    @Override protected double custoPorKm() { return 4.00; }
    @Override protected double custoPorKg() { return 2.50; }
    @Override protected double velocidadeMediaKmH() { return 800; }
    @Override protected double tempoManuseioH() { return 6; }
    @Override protected double fatorEmissao() { return 0.602; }
    @Override public double getCapacidadeKg() { return 5000; }
}
