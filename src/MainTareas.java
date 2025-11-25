import java.util.LinkedList;

// Clase para el objeto Tarea
class Tarea {
    private String descripcion;
    private String prioridad; // "Alta", "Media", "Baja"

    public Tarea(String descripcion, String prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
    }

    public String getDescripcion() { return descripcion; }
    public String getPrioridad() { return prioridad; }

    @Override
    public String toString() {
        return " [Prioridad: " + prioridad + "] " + descripcion;
    }
}

// Clase que maneja la lista (Controlador)
class ListaTareas {
    private LinkedList<Tarea> lista;

    public ListaTareas() {
        this.lista = new LinkedList<>();
    }

    // Agregar tarea nueva
    public void agregarTarea(String descripcion, String prioridad) {
        Tarea nueva = new Tarea(descripcion, prioridad);
        lista.add(nueva);
        System.out.println("Tarea agregada: " + descripcion);
    }

    // Marcar como completada (eliminar)
    public void tareaCompletada(String descripcion) {
        boolean eliminada = lista.removeIf(t -> t.getDescripcion().equalsIgnoreCase(descripcion));
        if (eliminada) {
            System.out.println("Tarea '" + descripcion + "' completada y eliminada.");
        } else {
            System.out.println("No se encontró la tarea: " + descripcion);
        }
    }

    // Mostrar todas las tareas
    public void mostrarTodas() {
        System.out.println("\n--- LISTA DE TAREAS ---");
        if (lista.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            for (Tarea t : lista) {
                System.out.println(t);
            }
        }
    }

    // Buscar tarea por descripción
    public void buscarTarea(String descripcion) {
        for (Tarea t : lista) {
            if (t.getDescripcion().equalsIgnoreCase(descripcion)) {
                System.out.println("Tarea encontrada: " + t);
                return;
            }
        }
        System.out.println("Tarea no encontrada.");
    }

    // Mostrar solo prioridad Alta
    public void mostrarPrioridadAlta() {
        System.out.println("\n--- TAREAS PRIORIDAD ALTA ---");
        boolean hayAltas = false;
        for (Tarea t : lista) {
            if (t.getPrioridad().equalsIgnoreCase("Alta")) {
                System.out.println(t);
                hayAltas = true;
            }
        }
        if (!hayAltas) System.out.println("No hay tareas de prioridad alta.");
    }
}

// Clase Principal (Main) - El archivo debe llamarse MainTareas.java
public class MainTareas {
    public static void main(String[] args) {
        ListaTareas gestor = new ListaTareas();

        // Pruebas automáticas
        gestor.agregarTarea("Estudiar Estructura de Datos", "Alta");
        gestor.agregarTarea("Comprar leche", "Baja");
        gestor.agregarTarea("Terminar proyecto de Android", "Alta");
        gestor.agregarTarea("Lavar el coche", "Media");

        gestor.mostrarTodas();

        gestor.mostrarPrioridadAlta();

        System.out.println("\n--- Buscando tarea ---");
        gestor.buscarTarea("Comprar leche");

        System.out.println("\n--- Completando tarea ---");
        gestor.tareaCompletada("Estudiar Estructura de Datos");

        gestor.mostrarTodas();
    }
}