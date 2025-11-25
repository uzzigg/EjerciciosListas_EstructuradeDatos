// Clase Cancion
class Cancion {
    private String titulo;
    private String artista;

    public Cancion(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
    }

    @Override
    public String toString() { return "'" + titulo + "' de " + artista; }
}

// Nodo para la lista doblemente enlazada
class NodoCancion {
    Cancion dato;
    NodoCancion siguiente;
    NodoCancion anterior;

    public NodoCancion(Cancion dato) {
        this.dato = dato;
    }
}

// Clase Controlador de la Playlist
class PlaylistCircular {
    private NodoCancion actual;
    private NodoCancion primero;
    private NodoCancion ultimo;

    // Agregar canción al final
    public void agregarCancion(String titulo, String artista) {
        Cancion nueva = new Cancion(titulo, artista);
        NodoCancion nuevoNodo = new NodoCancion(nueva);

        if (primero == null) { // Lista vacía
            primero = nuevoNodo;
            ultimo = nuevoNodo;
            actual = nuevoNodo;
            // Enlaces circulares (se apunta a sí mismo)
            primero.siguiente = primero;
            primero.anterior = primero;
        } else {
            ultimo.siguiente = nuevoNodo;
            nuevoNodo.anterior = ultimo;
            nuevoNodo.siguiente = primero; // Cierra el círculo
            primero.anterior = nuevoNodo;
            ultimo = nuevoNodo;
        }
        System.out.println("Agregada: " + titulo);
    }

    // Reproducir siguiente
    public void siguienteCancion() {
        if (actual != null) {
            actual = actual.siguiente;
            System.out.println(">> Siguiente: " + actual.dato);
        }
    }

    // Reproducir anterior
    public void anteriorCancion() {
        if (actual != null) {
            actual = actual.anterior;
            System.out.println("<< Anterior: " + actual.dato);
        }
    }

    // Mostrar canción actual
    public void cancionActual() {
        if (actual != null) {
            System.out.println("Reproduciendo ahora: " + actual.dato);
        } else {
            System.out.println("Playlist vacía.");
        }
    }

    // Eliminar la canción actual
    public void eliminarActual() {
        if (actual == null) return;
        System.out.println("Eliminando: " + actual.dato);

        if (actual == primero && actual == ultimo) { // Solo había una
            primero = null;
            ultimo = null;
            actual = null;
        } else {
            NodoCancion anterior = actual.anterior;
            NodoCancion siguiente = actual.siguiente;

            anterior.siguiente = siguiente;
            siguiente.anterior = anterior;

            if (actual == primero) primero = siguiente;
            if (actual == ultimo) ultimo = anterior;

            actual = siguiente; // Saltamos a la siguiente automáticamente
        }
    }

    // Mostrar todas
    public void mostrarPlaylist() {
        if (primero == null) return;
        NodoCancion temp = primero;
        System.out.println("\n--- Playlist Completa ---");
        do {
            String mark = (temp == actual) ? " <(REPRODUCIENDO)" : "";
            System.out.println(temp.dato + mark);
            temp = temp.siguiente;
        } while (temp != primero);
        System.out.println("-------------------------");
    }
}

// Clase Principal (Main) - El archivo debe llamarse MainPlaylist.java
public class MainPlaylist {
    public static void main(String[] args) {
        PlaylistCircular ipod = new PlaylistCircular();

        ipod.agregarCancion("Billie Jean", "Michael Jackson");
        ipod.agregarCancion("Bohemian Rhapsody", "Queen");
        ipod.agregarCancion("Hotel California", "Eagles");

        ipod.cancionActual();

        ipod.siguienteCancion(); // Va a Bohemian
        ipod.siguienteCancion(); // Va a Hotel
        ipod.siguienteCancion(); // Vuelve a Billie Jean (Circular)

        ipod.anteriorCancion();  // Vuelve a Hotel (Circular hacia atrás)

        ipod.mostrarPlaylist();

        ipod.eliminarActual();   // Elimina Hotel California
        ipod.cancionActual();    // Debería sonar Billie Jean
    }
}