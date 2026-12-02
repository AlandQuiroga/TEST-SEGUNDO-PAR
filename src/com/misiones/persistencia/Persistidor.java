package com.misiones.persistencia;

import com.misiones.excepciones.PersistenciaException;

import java.util.List;

public interface Persistidor<T> {

    void guardar(List<T> elementos) throws PersistenciaException;

    List<T> cargar() throws PersistenciaException;
}
