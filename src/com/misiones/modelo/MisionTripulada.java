package com.misiones.modelo;

public class MisionTripulada extends Mision {

    private static final long serialVersionUID = 1L;

    private int cantidadAstronautas;

    public MisionTripulada(int idMision, String nombre, String destino, double presupuesto, int duracionDias,
                           Agencia agencia, int cantidadAstronautas) {
        super(idMision, nombre, destino, presupuesto, duracionDias, agencia);
        this.cantidadAstronautas = cantidadAstronautas;
    }

    public int getCantidadAstronautas() {
        return cantidadAstronautas;
    }

    public void setCantidadAstronautas(int cantidadAstronautas) {
        this.cantidadAstronautas = cantidadAstronautas;
    }

    @Override
    public String getTipo() {
        return "Tripulada";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Astronautas: " + cantidadAstronautas;
    }
}
