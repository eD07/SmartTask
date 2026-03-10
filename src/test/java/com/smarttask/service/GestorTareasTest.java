package com.smarttask.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.smarttask.exception.TareaNoEncontradaException;
import com.smarttask.model.Prioridad;
import com.smarttask.model.Tarea;
import com.smarttask.model.TareaNormal;
import com.smarttask.model.TareaUrgente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GestorTareasTest {

    private GestorTareas gestorTareas;

    @BeforeEach
    void setUp() {
        gestorTareas = new GestorTareas();
    }

    @Test
    @DisplayName("Debe generar IDs consecutivos")
    void debeGenerarIdsConsecutivos() {
        assertEquals(1, gestorTareas.generarSiguienteId());
        assertEquals(2, gestorTareas.generarSiguienteId());
        assertEquals(3, gestorTareas.generarSiguienteId());
    }

    @Test
    @DisplayName("Debe agregar tareas y listarlas")
    void debeAgregarTareasYListarlas() {
        gestorTareas.agregarTarea(new TareaNormal(gestorTareas.generarSiguienteId(), "Estudiar Java", Prioridad.ALTA));
        gestorTareas.agregarTarea(new TareaUrgente(gestorTareas.generarSiguienteId(), "Entregar proyecto", Prioridad.ALTA));

        assertEquals(2, gestorTareas.listarTodas().size());
        assertFalse(gestorTareas.estaVacio());
    }

    @Test
    @DisplayName("No debe permitir agregar una tarea nula")
    void noDebePermitirAgregarTareaNula() {
        assertThrows(IllegalArgumentException.class, () -> gestorTareas.agregarTarea(null));
    }

    @Test
    @DisplayName("Debe marcar una tarea como completada")
    void debeMarcarTareaComoCompletada() {
        Tarea tarea = new TareaNormal(gestorTareas.generarSiguienteId(), "Practicar JUnit", Prioridad.MEDIA);
        gestorTareas.agregarTarea(tarea);

        gestorTareas.marcarComoCompletada(tarea.getId());

        assertTrue(tarea.estaCompletada());
        assertEquals(1, gestorTareas.listarCompletadas().size());
        assertEquals(0, gestorTareas.listarActivas().size());
    }

    @Test
    @DisplayName("Debe lanzar excepción al completar una tarea inexistente")
    void debeLanzarExcepcionAlCompletarTareaInexistente() {
        assertThrows(TareaNoEncontradaException.class, () -> gestorTareas.marcarComoCompletada(999));
    }

    @Test
    @DisplayName("Debe eliminar una tarea por ID")
    void debeEliminarTareaPorId() {
        Tarea tarea = new TareaUrgente(gestorTareas.generarSiguienteId(), "Corregir errores", Prioridad.ALTA);
        gestorTareas.agregarTarea(tarea);

        gestorTareas.eliminarTarea(tarea.getId());

        assertTrue(gestorTareas.listarTodas().isEmpty());
    }

    @Test
    @DisplayName("Debe lanzar excepción al eliminar una tarea inexistente")
    void debeLanzarExcepcionAlEliminarTareaInexistente() {
        assertThrows(TareaNoEncontradaException.class, () -> gestorTareas.eliminarTarea(777));
    }

    @Test
    @DisplayName("Debe buscar una tarea por ID")
    void debeBuscarUnaTareaPorId() {
        Tarea tarea = new TareaNormal(gestorTareas.generarSiguienteId(), "Leer documentación", Prioridad.BAJA);
        gestorTareas.agregarTarea(tarea);

        assertTrue(gestorTareas.buscarPorId(tarea.getId()).isPresent());
        assertEquals("Leer documentación", gestorTareas.buscarPorId(tarea.getId()).orElseThrow().getNombre());
    }

    @Test
    @DisplayName("Listar activas y completadas debe separar correctamente las tareas")
    void listarActivasYCompletadasDebeSepararCorrectamente() {
        Tarea activa = new TareaNormal(gestorTareas.generarSiguienteId(), "Pendiente", Prioridad.BAJA);
        Tarea completada = new TareaUrgente(gestorTareas.generarSiguienteId(), "Finalizada", Prioridad.ALTA);
        completada.marcarComoCompletada();

        gestorTareas.agregarTarea(activa);
        gestorTareas.agregarTarea(completada);

        assertEquals(1, gestorTareas.listarActivas().size());
        assertEquals(1, gestorTareas.listarCompletadas().size());
    }

    @Test
    @DisplayName("No debe fallar al listar cuando no hay tareas")
    void noDebeFallarAlListarCuandoNoHayTareas() {
        assertDoesNotThrow(() -> gestorTareas.listarTodas());
        assertTrue(gestorTareas.listarTodas().isEmpty());
    }
}
