package com.smarttask.model;

/**
 * Representa una tarea de tipo urgente.
 */
public class TareaUrgente extends Tarea {

    /**
     * Crea una tarea urgente.
     *
     * @param id identificador único.
     * @param nombre nombre de la tarea.
     * @param prioridad prioridad de la tarea.
     */
    public TareaUrgente(int id, String nombre, Prioridad prioridad) {
        super(id, nombre, prioridad);
    }

    @Override
    public String getTipo() {
        return "Urgente";
    }
}
