package com.misiones.persistencia;

import com.misiones.excepciones.PersistenciaException;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PersistidorBinario<T extends Serializable> implements Persistidor<T> {

    private final Path archivo;

    public PersistidorBinario(Path archivo) {
        this.archivo = archivo;
    }

    @Override
    public void guardar(List<T> elementos) throws PersistenciaException {
        try {
            Path padre = archivo.toAbsolutePath().getParent();
            if (padre != null) {
                Files.createDirectories(padre);
            }
            try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(archivo))) {
                salida.writeObject(new ArrayList<>(elementos));
            }
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo guardar el archivo " + archivo, e);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<T> cargar() throws PersistenciaException {
        if (!Files.exists(archivo)) {
            return new ArrayList<>();
        }
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(archivo))) {
            return (List<T>) entrada.readObject();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new PersistenciaException("No se pudo leer el archivo " + archivo, e);
        }
    }
}
