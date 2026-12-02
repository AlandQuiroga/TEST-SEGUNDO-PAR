package com.misiones.repositorio;

import com.misiones.modelo.Mision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MisionRepositorio implements Repositorio<Mision, Integer> {

    private final Map<Integer, Mision> misiones = new LinkedHashMap<>();

    @Override
    public void agregar(Mision mision) {
        misiones.put(mision.getIdMision(), mision);
    }

    @Override
    public void modificar(Mision mision) {
        misiones.put(mision.getIdMision(), mision);
    }

    @Override
    public Mision eliminar(Integer id) {
        return misiones.remove(id);
    }

    @Override
    public Optional<Mision> buscarPorId(Integer id) {
        return Optional.ofNullable(misiones.get(id));
    }

    @Override
    public boolean existe(Integer id) {
        return misiones.containsKey(id);
    }

    @Override
    public List<Mision> listar() {
        return new ArrayList<>(misiones.values());
    }

    @Override
    public void reemplazarTodo(Collection<Mision> elementos) {
        misiones.clear();
        for (Mision mision : elementos) {
            misiones.put(mision.getIdMision(), mision);
        }
    }
}
