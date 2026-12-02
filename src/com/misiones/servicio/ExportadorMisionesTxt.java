package com.misiones.servicio;

import com.misiones.excepciones.PersistenciaException;
import com.misiones.modelo.Mision;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class ExportadorMisionesTxt implements Exportador<Mision> {

    @Override
    public void exportar(List<Mision> misiones, Path destino) throws PersistenciaException {
        try {
            Path padre = destino.toAbsolutePath().getParent();
            if (padre != null) {
                Files.createDirectories(padre);
            }
            String contenido = misiones.stream().map(Mision::describir).collect(Collectors.joining(System.lineSeparator()));
            Files.write(destino, contenido.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo exportar el archivo " + destino, e);
        }
    }

    @Override
    public String leer(Path origen) throws PersistenciaException {
        if (!Files.exists(origen)) {
            throw new PersistenciaException("Todavía no se exportaron misiones de alto presupuesto");
        }
        try {
            return new String(Files.readAllBytes(origen), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo leer el archivo " + origen, e);
        }
    }
}
