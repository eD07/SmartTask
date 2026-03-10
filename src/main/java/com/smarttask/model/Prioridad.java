package com.smarttask.model;

/**
 * Representa los niveles de prioridad disponibles para una tarea.
 */
public enum Prioridad {
    BAJA,
    MEDIA,
    ALTA;

    /**
     * Convierte una opción numérica del menú en una prioridad.
     *
     * @param opcion número ingresado por el usuario.
     * @return prioridad correspondiente.
     * @throws IllegalArgumentException si la opción no es válida.
     */
    public static Prioridad fromMenuOption(int opcion) {
        return switch (opcion) {
            case 1 -> BAJA;
            case 2 -> MEDIA;
            case 3 -> ALTA;
            default -> throw new IllegalArgumentException("Opción de prioridad inválida: " + opcion);
        };
    }
}
