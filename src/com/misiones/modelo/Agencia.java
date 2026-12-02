package com.misiones.modelo;

import java.io.Serializable;
import java.util.Objects;

public class Agencia implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int id;
    private final String nombre;
    private final String pais;
    private final int anioFundacion;
    private final String email;

    public Agencia(int id, String nombre, String pais, int anioFundacion, String email) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.anioFundacion = anioFundacion;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public int getAnioFundacion() {
        return anioFundacion;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Agencia)) {
            return false;
        }
        return id == ((Agencia) o).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return nombre + " (" + pais + ")";
    }
}
