package com.smarttask.model;

/**
 * Representa una tarea de tipo normal.
 */
public class TareaNormal extends Tarea {

    /**
     * Crea una tarea normal.
     *
     * @param id identificador único.
     * @param nombre nombre de la tarea.
     * @param prioridad prioridad de la tarea.
     */
    public TareaNormal(int id, String nombre, Prioridad prioridad) {
        super(id, nombre, prioridad);
    }

    @Override
    public String getTipo() {
        return "Normal";
    }
}
