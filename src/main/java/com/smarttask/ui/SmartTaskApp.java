package com.smarttask.ui;

import java.util.List;
import java.util.Scanner;

import com.smarttask.exception.TareaNoEncontradaException;
import com.smarttask.model.Prioridad;
import com.smarttask.model.Tarea;
import com.smarttask.model.TareaNormal;
import com.smarttask.model.TareaUrgente;
import com.smarttask.service.GestorTareas;

/**
 * Punto de entrada de la aplicación SmartTask.
 *
 * <p>
 * Gestiona la interacción por consola y delega la lógica de negocio en
 * {@link GestorTareas}.
 * </p>
 *
 * @author OpenAI
 * @version 1.0.0
 */
public final class SmartTaskApp {

    private SmartTaskApp() {
        // Evita instanciación.
    }

    /**
     * Método principal de ejecución.
     *
     * @param args argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        GestorTareas gestorTareas = new GestorTareas();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean salir = false;

            while (!salir) {
                mostrarMenuPrincipal();
                int opcion = leerEntero(scanner, "Seleccione una opción: ");

                switch (opcion) {
                    case 1 -> agregarTarea(scanner, gestorTareas);
                    case 2 -> mostrarListado("TAREAS ACTIVAS", gestorTareas.listarActivas());
                    case 3 -> mostrarListado("TAREAS COMPLETADAS", gestorTareas.listarCompletadas());
                    case 4 -> marcarTarea(scanner, gestorTareas);
                    case 5 -> eliminarTarea(scanner, gestorTareas);
                    case 6 -> mostrarListado("TODAS LAS TAREAS", gestorTareas.listarTodas());
                    case 0 -> {
                        System.out.println("Saliendo de SmartTask. Hasta luego.");
                        salir = true;
                    }
                    default -> System.out.println("Opción inválida. Intente nuevamente.");
                }
            }
        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n========== SMARTTASK ==========");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Listar tareas activas");
        System.out.println("3. Listar tareas completadas");
        System.out.println("4. Marcar tarea como completada");
        System.out.println("5. Eliminar tarea por ID");
        System.out.println("6. Listar todas las tareas");
        System.out.println("0. Salir");
        System.out.println("===============================");
    }

    private static void agregarTarea(Scanner scanner, GestorTareas gestorTareas) {
        System.out.println("\n--- Agregar tarea ---");

        String nombre = leerTexto(scanner, "Ingrese el nombre de la tarea: ");

        // Validación de nombre duplicado antes de solicitar tipo y prioridad
        boolean duplicada = gestorTareas.listarTodas().stream()
                .anyMatch(t -> t.getNombre().equalsIgnoreCase(nombre));

        if (duplicada) {
            System.out.println("Ya existe una tarea con ese nombre.");
            return;
        }
    

        System.out.println("Seleccione el tipo de tarea:");
        System.out.println("1. Normal");
        System.out.println("2. Urgente");
        int tipo = leerEntero(scanner, "Opción: ");

        System.out.println("Seleccione la prioridad:");
        System.out.println("1. Baja");
        System.out.println("2. Media");
        System.out.println("3. Alta");
        int opcionPrioridad = leerEntero(scanner, "Opción: ");

        try {
            Prioridad prioridad = Prioridad.fromMenuOption(opcionPrioridad);
            int id = gestorTareas.generarSiguienteId();
            Tarea tarea = crearTareaSegunTipo(tipo, id, nombre, prioridad);
            gestorTareas.agregarTarea(tarea);
            System.out.println("Tarea agregada correctamente con ID " + tarea.getId() + ".");
        } catch (IllegalArgumentException e) {
            System.out.println("No fue posible agregar la tarea: " + e.getMessage());
        }
    }

    private static Tarea crearTareaSegunTipo(int tipo, int id, String nombre, Prioridad prioridad) {
        return switch (tipo) {
            case 1 -> new TareaNormal(id, nombre, prioridad);
            case 2 -> new TareaUrgente(id, nombre, prioridad);
            default -> throw new IllegalArgumentException("Tipo de tarea inválido.");
        };
    }

    private static void marcarTarea(Scanner scanner, GestorTareas gestorTareas) {
        System.out.println("\n--- Marcar tarea como completada ---");
        int id = leerEntero(scanner, "Ingrese el ID de la tarea: ");

        try {
            gestorTareas.marcarComoCompletada(id);
            System.out.println("Tarea marcada como completada.");
        } catch (TareaNoEncontradaException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void eliminarTarea(Scanner scanner, GestorTareas gestorTareas) {
        int id = leerEntero(scanner, "Ingrese el ID de la tarea a eliminar: ");

        gestorTareas.buscarPorId(id).ifPresentOrElse(tarea -> {
            System.out.println("Tarea encontrada:");
            System.out.println(tarea.toDisplayString());

            System.out.print("¿Está seguro que desea eliminarla? (s/n): ");
            String confirmacion = scanner.nextLine().trim().toLowerCase();

            if (confirmacion.equals("s")) {
                gestorTareas.eliminarTarea(id);
                System.out.println("Tarea eliminada correctamente.");
            } else {
                System.out.println("Operación cancelada.");
            }
        }, () -> System.out.println("No existe una tarea con ese ID."));
    }

    private static void mostrarListado(String titulo, List<Tarea> tareas) {
        System.out.println("\n--- " + titulo + " ---");
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas para mostrar.");
            return;
        }

        tareas.forEach(tarea -> System.out.println(tarea.toDisplayString()));
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor <= 0) {
                    System.out.println("El número debe ser mayor que 0.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero válido.");
            }
        }
    }

    private static String leerTexto(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El texto no puede estar vacío.");
        }
    }
}
