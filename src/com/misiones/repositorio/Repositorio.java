package com.misiones.repositorio;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface Repositorio<T, K> {

    void agregar(T elemento);

    void modificar(T elemento);

    T eliminar(K id);

    Optional<T> buscarPorId(K id);

    boolean existe(K id);

    List<T> listar();

    void reemplazarTodo(Collection<T> elementos);
}
