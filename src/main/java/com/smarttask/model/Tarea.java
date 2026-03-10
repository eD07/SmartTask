package com.smarttask.model;

import java.util.Objects;

/**
 * Clase abstracta base para modelar una tarea dentro de SmartTask.
 *
 * <p>Contiene los datos comunes a cualquier tipo de tarea y el comportamiento
 * básico asociado a su gestión.</p>
 */
public abstract class Tarea {

    private final int id;
    private String nombre;
    private Prioridad prioridad;
    private boolean completada;

    /**
     * Construye una tarea con sus datos iniciales.
     *
     * @param id identificador único de la tarea.
     * @param nombre nombre o descripción breve de la tarea.
     * @param prioridad nivel de prioridad de la tarea.
     */
    protected Tarea(int id, String nombre, Prioridad prioridad) {
        validarNombre(nombre);
        this.id = id;
        this.nombre = nombre.trim();
        this.prioridad = Objects.requireNonNull(prioridad, "La prioridad no puede ser nula.");
        this.completada = false;
    }

    /**
     * Devuelve el tipo concreto de la tarea.
     *
     * @return nombre del tipo de tarea.
     */
    public abstract String getTipo();

    /**
     * Marca la tarea como completada.
     */
    public void marcarComoCompletada() {
        this.completada = true;
    }

    /**
     * Indica si la tarea se encuentra completada.
     *
     * @return {@code true} si está completada.
     */
    public boolean estaCompletada() {
        return completada;
    }

    /**
     * Devuelve el identificador de la tarea.
     *
     * @return id único.
     */
    public int getId() {
        return id;
    }

    /**
     * Devuelve el nombre de la tarea.
     *
     * @return nombre actual.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza el nombre de la tarea.
     *
     * @param nombre nuevo nombre.
     */
    public void setNombre(String nombre) {
        validarNombre(nombre);
        this.nombre = nombre.trim();
    }

    /**
     * Devuelve la prioridad de la tarea.
     *
     * @return prioridad actual.
     */
    public Prioridad getPrioridad() {
        return prioridad;
    }

    /**
     * Actualiza la prioridad de la tarea.
     *
     * @param prioridad nueva prioridad.
     */
    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = Objects.requireNonNull(prioridad, "La prioridad no puede ser nula.");
    }

    /**
     * Genera una representación legible para consola.
     *
     * @return cadena con los datos de la tarea.
     */
    public String toDisplayString() {
        String estado = completada ? "COMPLETADA" : "ACTIVA";
        return String.format("ID: %d | Tipo: %s | Nombre: %s | Prioridad: %s | Estado: %s",
                id, getTipo(), nombre, prioridad, estado);
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la tarea no puede estar vacío.");
        }
    }
}
