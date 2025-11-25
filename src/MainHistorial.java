import java.util.ArrayList;
import java.util.List;

// Clase Pagina Web
class PaginaWeb {
    private String url;
    private String titulo;

    public PaginaWeb(String url, String titulo) {
        this.url = url;
        this.titulo = titulo;
    }

    public String getTitulo() { return titulo; }
    @Override
    public String toString() { return "[" + titulo + "] (" + url + ")"; }
}

// Clase Controlador
class HistorialNavegacion {
    private List<PaginaWeb> historial;
    private int indiceActual;
    private final int LIMITE = 10;

    public HistorialNavegacion() {
        this.historial = new ArrayList<>();
        this.indiceActual = -1;
    }

    public void agregarPagina(String titulo, String url) {
        // Si estamos en medio del historial y visitamos una nueva, 
        // borramos el "futuro" (lo que estaba adelante)
        if (indiceActual < historial.size() - 1) {
            historial.subList(indiceActual + 1, historial.size()).clear();
        }

        PaginaWeb nueva = new PaginaWeb(url, titulo);
        historial.add(nueva);
        indiceActual++;

        // Si pasamos de 10, borramos la más antigua (índice 0)
        if (historial.size() > LIMITE) {
            historial.remove(0);
            indiceActual--; // Ajustamos el índice
        }
        System.out.println("Visitando: " + titulo);
    }

    public void atras() {
        if (indiceActual > 0) {
            indiceActual--;
            System.out.println("<- Atrás: " + historial.get(indiceActual));
        } else {
            System.out.println("No puedes ir más atrás.");
        }
    }

    public void adelante() {
        if (indiceActual < historial.size() - 1) {
            indiceActual++;
            System.out.println("-> Adelante: " + historial.get(indiceActual));
        } else {
            System.out.println("No puedes ir más adelante.");
        }
    }

    public void mostrarHistorial() {
        System.out.println("\n--- HISTORIAL (" + historial.size() + "/10) ---");
        for (int i = 0; i < historial.size(); i++) {
            String flecha = (i == indiceActual) ? " <--- ESTÁS AQUÍ" : "";
            System.out.println((i + 1) + ". " + historial.get(i) + flecha);
        }
    }

    public void limpiarHistorial() {
        historial.clear();
        indiceActual = -1;
        System.out.println("Historial borrado.");
    }
}

// Clase Principal (Main) - El archivo debe llamarse MainHistorial.java
public class MainHistorial {
    public static void main(String[] args) {
        HistorialNavegacion navegador = new HistorialNavegacion();

        // Llenamos para probar
        navegador.agregarPagina("Google", "google.com");
        navegador.agregarPagina("Facebook", "facebook.com");
        navegador.agregarPagina("Instagram", "instagram.com");
        navegador.agregarPagina("YouTube", "youtube.com");

        navegador.mostrarHistorial();

        navegador.atras(); // A Instagram
        navegador.atras(); // A Facebook

        // Al visitar una nueva página estando atrás, se borra el futuro (Instagram y Youtube)
        navegador.agregarPagina("Wikipedia", "wikipedia.org");

        navegador.mostrarHistorial();

        navegador.adelante(); // No debería haber nada adelante de Wikipedia
    }
}