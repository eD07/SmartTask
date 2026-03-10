# 🧠 SmartTask — Gestor de tareas en Java

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-Build-red?logo=apachemaven)
![JUnit](https://img.shields.io/badge/JUnit-5-green?logo=junit5)
![Console](https://img.shields.io/badge/Platform-Console-blue)

**SmartTask** es una aplicación de consola desarrollada en **Java** que permite gestionar tareas utilizando principios de **Programación Orientada a Objetos (POO)**.

La aplicación permite **crear, listar, completar y eliminar tareas**, manejando distintos tipos de tareas y prioridades.

---

# 🚀 Funcionalidades

- ✅ Crear tareas
- ✅ Soporte para **tareas normales y urgentes**
- ✅ Manejo de **prioridades (Baja, Media, Alta)**
- ✅ Listado de tareas activas
- ✅ Listado de tareas completadas
- ✅ Listado completo de todas las tareas
- ✅ Marcar tareas como completadas
- ✅ Eliminar tareas por ID
- ✅ Validación de datos ingresados
- ✅ Prevención de tareas duplicadas
- ✅ Pruebas unitarias automatizadas con **JUnit**

---

# 📸 Ejemplo de ejecución

```
========== SMARTTASK ==========
1. Agregar tarea
2. Listar tareas activas
3. Listar tareas completadas
4. Marcar tarea como completada
5. Eliminar tarea por ID
6. Listar todas las tareas
0. Salir
===============================
Seleccione una opción:
```

---

# 🧩 Tecnologías

- **Java 21**
- **Maven**
- **JUnit 5**
- **JavaDoc**

---

# 🏗 Arquitectura del proyecto

El proyecto sigue una arquitectura modular separando responsabilidades.

```
src
 ├── main
 │   └── java
 │        └── com.smarttask
 │             ├── model
 │             │     ├── Tarea
 │             │     ├── TareaNormal
 │             │     ├── TareaUrgente
 │             │     └── Prioridad
 │             │
 │             ├── service
 │             │     └── GestorTareas
 │             │
 │             ├── exception
 │             │     └── TareaNoEncontradaException
 │             │
 │             └── ui
 │                   └── SmartTaskApp
 │
 └── test
      └── java
           └── com.smarttask.service
                └── GestorTareasTest
```

---

# 🧠 Programación Orientada a Objetos aplicada

### Encapsulamiento
Los atributos de las clases se mantienen privados y se accede a ellos mediante métodos públicos.

### Herencia
Las clases `TareaNormal` y `TareaUrgente` heredan de la clase abstracta `Tarea`.

```
        Tarea (abstract)
            │
    ┌───────┴────────┐
 TareaNormal     TareaUrgente
```

### Polimorfismo
El sistema utiliza colecciones de tipo `Tarea`, permitiendo trabajar con diferentes tipos de tareas de manera uniforme.

### Interfaces
La interfaz `Accionable` define comportamientos comunes de las tareas.

---

# ⚙️ Instalación / Ejecución

## 1️⃣ Clonar repositorio

```bash
git clone https://github.com/tu-usuario/smarttask.git
```

---

## 2️⃣ Compilar proyecto

```bash
mvn clean package
```

---

## 3️⃣ Ejecutar aplicación

```bash
java -jar target/smarttask-1.0.0.jar
```

---

# 🧪 Pruebas unitarias

El proyecto incluye pruebas unitarias desarrolladas con **JUnit 5**.

Para ejecutarlas:

```bash
mvn test
```

Las pruebas verifican:

- creación de tareas
- generación de IDs
- eliminación de tareas
- búsqueda de tareas
- marcado de tareas como completadas
- manejo de excepciones

---

# 📚 Documentación

La documentación del proyecto puede generarse utilizando **JavaDoc**.

```bash
mvn javadoc:javadoc
```

---

# 📁 Estructura del repositorio

```
SmartTask
│
├─ src
├─ target
├─ pom.xml
├─ README.md
├─ smarttask-1.0.0.jar
└─ capturas/
```

---

# 👨‍💻 Autor Ed Encina

Proyecto desarrollado como ejercicio académico para demostrar:

- Programación Orientada a Objetos
- Buenas prácticas de diseño
- Pruebas unitarias
- Documentación técnica