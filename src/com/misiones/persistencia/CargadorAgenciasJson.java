package com.misiones.persistencia;

import com.misiones.excepciones.PersistenciaException;
import com.misiones.modelo.Agencia;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CargadorAgenciasJson implements CargadorAgencias {

    private final String recurso;

    public CargadorAgenciasJson(String recurso) {
        this.recurso = recurso;
    }

    @Override
    public List<Agencia> cargar() throws PersistenciaException {
        try (InputStream entrada = CargadorAgenciasJson.class.getResourceAsStream(recurso)) {
            if (entrada == null) {
                throw new PersistenciaException("No se encontró el archivo de agencias: " + recurso);
            }
            String contenido = leerTodo(entrada);
            Object raiz = JsonSimple.parsear(contenido);
            if (!(raiz instanceof List)) {
                throw new PersistenciaException("El archivo de agencias debe contener un arreglo JSON");
            }
            List<Agencia> agencias = new ArrayList<>();
            for (Object item : (List<?>) raiz) {
                agencias.add(convertir(item));
            }
            return agencias;
        } catch (IOException | IllegalArgumentException | ClassCastException | NullPointerException e) {
            throw new PersistenciaException("No se pudo leer el archivo de agencias: " + e.getMessage(), e);
        }
    }

    private String leerTodo(InputStream entrada) throws IOException {
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int leidos;
        while ((leidos = entrada.read(buffer)) != -1) {
            salida.write(buffer, 0, leidos);
        }
        return new String(salida.toByteArray(), StandardCharsets.UTF_8);
    }

    private Agencia convertir(Object item) {
        Map<?, ?> mapa = (Map<?, ?>) item;
        return new Agencia(
                ((Number) mapa.get("id")).intValue(),
                (String) mapa.get("nombre"),
                (String) mapa.get("pais"),
                ((Number) mapa.get("anioFundacion")).intValue(),
                (String) mapa.get("email"));
    }
}
