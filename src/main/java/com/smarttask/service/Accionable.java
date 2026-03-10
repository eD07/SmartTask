package com.smarttask.service;

import com.smarttask.model.Tarea;
import java.util.List;

/**
 * Define las operaciones principales de gestión de tareas.
 */
public interface Accionable {

    /**
     * Agrega una tarea al sistema.
     *
     * @param tarea tarea a registrar.
     */
    void agregarTarea(Tarea tarea);

    /**
     * Obtiene todas las tareas registradas.
     *
     * @return lista inmodificable de tareas.
     */
    List<Tarea> listarTodas();

    /**
     * Obtiene solo las tareas activas.
     *
     * @return lista de tareas no completadas.
     */
    List<Tarea> listarActivas();

    /**
     * Obtiene solo las tareas completadas.
     *
     * @return lista de tareas completadas.
     */
    List<Tarea> listarCompletadas();

    /**
     * Marca una tarea como completada.
     *
     * @param id identificador de la tarea.
     */
    void marcarComoCompletada(int id);

    /**
     * Elimina una tarea según su identificador.
     *
     * @param id identificador de la tarea a eliminar.
     */
    void eliminarTarea(int id);
}
