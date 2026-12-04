package logitech.modal;

import logitech.calculo.ResultadoBase;

/** Strategy: o que varia entre modais (parametros e capacidade). */
public interface Modal {

    /** Capacidade maxima por encomenda, em kg. */
    double getCapacidadeKg();

    /** Calcula frete, tempo e CO2 base (secao 3.2), sem conhecer o perfil. */
    ResultadoBase calcularBase(double pesoKg, double distanciaKm);
}
