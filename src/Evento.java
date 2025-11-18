import java.util.ArrayList;

public class Evento {
    private String nombre;
    private ArrayList<Participante> participantes;

    public Evento(String nombre) throws DatoInvalidoException {
        if (nombre.isBlank()) {
            throw new DatoInvalidoException("El nombre del evento no puede estar vacío.");
        }
        this.nombre = nombre;
        this.participantes = new ArrayList<>();
    }

    public void agregarParticipante(Participante p) {
        participantes.add(p);
    }

    public void listarParticipantes() {
        if (participantes.isEmpty()) {
            System.out.println("No hay participantes registrados en el evento.");
            return;
        }
        System.out.println("Participantes del evento " + nombre + ":");
        for (Participante p : participantes) {
            System.out.println(p.getNombre() + " - " + p.mostrarTipo());
        }
    }

    public String getNombre() {
        return nombre;
    }
}
