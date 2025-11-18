import java.util.ArrayList;

public class Olimpiada {
    private String nombre;
    private ArrayList<Evento> eventos;

    public Olimpiada(String nombre) throws DatoInvalidoException {
        if (nombre.isBlank()) {
            throw new DatoInvalidoException("El nombre de la Olimpiada no puede estar vacío.");
        }
        this.nombre = nombre;
        this.eventos = new ArrayList<>();
    }

    public void agregarEvento(Evento e) {
        eventos.add(e);
    }

    public void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("No hay eventos registrados en esta Olimpiada.");
            return;
        }
        System.out.println("Eventos de la Olimpiada " + nombre + ":");
        for (Evento e : eventos) {
            System.out.println("- " + e.getNombre());
        }
    }

    public Evento buscarEvento(String nombre) {
        for (Evento e : eventos) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }
}

