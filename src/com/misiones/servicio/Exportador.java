package com.misiones.servicio;

import com.misiones.excepciones.PersistenciaException;

import java.nio.file.Path;
import java.util.List;

public interface Exportador<T> {

    void exportar(List<T> elementos, Path destino) throws PersistenciaException;

    String leer(Path origen) throws PersistenciaException;
}
