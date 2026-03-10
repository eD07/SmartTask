package com.smarttask.exception;

/**
 * Excepción lanzada cuando no existe una tarea para el identificador solicitado.
 */
public class TareaNoEncontradaException extends RuntimeException {

    /**
     * Construye la excepción con el mensaje correspondiente.
     *
     * @param mensaje detalle del error.
     */
    public TareaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
