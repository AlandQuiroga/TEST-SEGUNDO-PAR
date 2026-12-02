package com.misiones.persistencia;

import com.misiones.excepciones.PersistenciaException;
import com.misiones.modelo.Agencia;

import java.util.List;

public interface CargadorAgencias {

    List<Agencia> cargar() throws PersistenciaException;
}
