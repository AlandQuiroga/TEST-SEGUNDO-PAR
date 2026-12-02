package com.misiones.modelo;

public enum TipoDispositivo {
    SATELITE("Satélite"),
    SONDA_ESPACIAL("Sonda espacial"),
    ROVER("Rover");

    private final String descripcion;

    TipoDispositivo(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
