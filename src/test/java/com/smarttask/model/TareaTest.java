package com.smarttask.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TareaTest {

    @Test
    @DisplayName("Debe crear una tarea normal con estado inicial activo")
    void debeCrearUnaTareaNormalConEstadoInicialActivo() {
        Tarea tarea = new TareaNormal(1, "Estudiar", Prioridad.MEDIA);

        assertEquals(1, tarea.getId());
        assertEquals("Estudiar", tarea.getNombre());
        assertEquals(Prioridad.MEDIA, tarea.getPrioridad());
        assertFalse(tarea.estaCompletada());
        assertEquals("Normal", tarea.getTipo());
    }

    @Test
    @DisplayName("Debe marcar la tarea como completada")
    void debeMarcarLaTareaComoCompletada() {
        Tarea tarea = new TareaUrgente(2, "Entregar", Prioridad.ALTA);

        tarea.marcarComoCompletada();

        assertTrue(tarea.estaCompletada());
    }

    @Test
    @DisplayName("Debe permitir actualizar nombre y prioridad")
    void debePermitirActualizarNombreYPrioridad() {
        Tarea tarea = new TareaNormal(3, "Inicial", Prioridad.BAJA);

        tarea.setNombre("Actualizada");
        tarea.setPrioridad(Prioridad.ALTA);

        assertEquals("Actualizada", tarea.getNombre());
        assertEquals(Prioridad.ALTA, tarea.getPrioridad());
    }

    @Test
    @DisplayName("No debe permitir nombres vacíos")
    void noDebePermitirNombresVacios() {
        assertThrows(IllegalArgumentException.class, () -> new TareaNormal(4, "   ", Prioridad.BAJA));
    }

    @Test
    @DisplayName("No debe permitir prioridad nula")
    void noDebePermitirPrioridadNula() {
        assertThrows(NullPointerException.class, () -> new TareaUrgente(5, "Urgente", null));
    }

    @Test
    @DisplayName("Debe generar texto de visualización legible")
    void debeGenerarTextoDeVisualizacionLegible() {
        Tarea tarea = new TareaUrgente(6, "Resolver incidencia", Prioridad.ALTA);

        String salida = tarea.toDisplayString();

        assertTrue(salida.contains("ID: 6"));
        assertTrue(salida.contains("Urgente"));
        assertTrue(salida.contains("Resolver incidencia"));
        assertTrue(salida.contains("ALTA"));
        assertTrue(salida.contains("ACTIVA"));
    }
}
