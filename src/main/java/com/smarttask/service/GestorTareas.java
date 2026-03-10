package com.smarttask.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import com.smarttask.exception.TareaNoEncontradaException;
import com.smarttask.model.Tarea;

/**
 * Implementa la lógica de negocio para la gestión de tareas.
 *
 * <p>
 * Aplica responsabilidad única al concentrar las operaciones sobre las tareas,
 * dejando la interacción por consola fuera de esta clase.
 * </p>
 */
public class GestorTareas implements Accionable {

    private final List<Tarea> tareas;
    private final AtomicInteger secuenciaIds;

    /**
     * Crea un gestor vacío con contador de identificadores iniciando en 1.
     */
    public GestorTareas() {
        this.tareas = new ArrayList<>();
        this.secuenciaIds = new AtomicInteger(1);
    }

    /**
     * Genera el siguiente identificador disponible.
     *
     * @return id consecutivo.
     */
    public int generarSiguienteId() {
        return secuenciaIds.getAndIncrement();
    }

    @Override
    public void agregarTarea(Tarea tarea) {
        if (tarea == null) {
            throw new IllegalArgumentException("La tarea no puede ser nula.");
        }

        boolean duplicada = tareas.stream()
                .anyMatch(t -> t.getNombre().equalsIgnoreCase(tarea.getNombre()));

        if (duplicada) {
            throw new IllegalArgumentException("Ya existe una tarea con ese nombre.");
        }

        tareas.add(tarea);
    }

    @Override
    public List<Tarea> listarTodas() {
        return tareas.stream()
                .sorted(Comparator.comparing(Tarea::estaCompletada)
                        .thenComparing(Tarea::getPrioridad).reversed()
                        .thenComparing(Tarea::getId))
                .toList();
    }

    @Override
    public List<Tarea> listarActivas() {
        return tareas.stream()
                .filter(tarea -> !tarea.estaCompletada())
                .sorted(Comparator.comparing(Tarea::getPrioridad).reversed()
                        .thenComparing(Tarea::getId))
                .collect(Collectors.toUnmodifiableList());
    }

    @Override
    public List<Tarea> listarCompletadas() {
        return tareas.stream()
                .filter(Tarea::estaCompletada)
                .sorted(Comparator.comparing(Tarea::getId))
                .collect(Collectors.toUnmodifiableList());
    }

    @Override
    public void marcarComoCompletada(int id) {
        Tarea tarea = buscarPorId(id)
                .orElseThrow(() -> new TareaNoEncontradaException("No existe una tarea con ID " + id + "."));

        tarea.marcarComoCompletada();
    }

    @Override
    public void eliminarTarea(int id) {
        Tarea tarea = buscarPorId(id)
                .orElseThrow(() -> new TareaNoEncontradaException("No existe una tarea con ID " + id + "."));

        tareas.remove(tarea);
    }

    /**
     * Busca una tarea por identificador.
     *
     * @param id identificador buscado.
     * @return tarea encontrada envuelta en Optional.
     */
    public Optional<Tarea> buscarPorId(int id) {
        return tareas.stream()
                .filter(tarea -> tarea.getId() == id)
                .findFirst();
    }

    /**
     * Indica si no existen tareas registradas.
     *
     * @return {@code true} si la colección está vacía.
     */
    public boolean estaVacio() {
        return tareas.isEmpty();
    }
}
