package com.misiones.modelo;

import java.io.Serializable;
import java.util.Locale;

public abstract class Mision implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int idMision;
    private String nombre;
    private String destino;
    private double presupuesto;
    private int duracionDias;
    private Agencia agencia;

    protected Mision(int idMision, String nombre, String destino, double presupuesto, int duracionDias, Agencia agencia) {
        this.idMision = idMision;
        this.nombre = nombre;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.duracionDias = duracionDias;
        this.agencia = agencia;
    }

    public abstract String getTipo();

    public abstract String getDetalleEspecifico();

    public int getIdMision() {
        return idMision;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }

    public String describir() {
        return String.format(Locale.US,
                "ID: %d | Tipo: %s | Nombre: %s | Destino: %s | Presupuesto: USD %,.2f | Duración: %d días | Agencia: %s | %s",
                idMision, getTipo(), nombre, destino, presupuesto, duracionDias,
                agencia == null ? "-" : agencia.getNombre(), getDetalleEspecifico());
    }

    @Override
    public String toString() {
        return describir();
    }
}
