public class Atleta extends Participante {
    private String deporte;
    public Atleta(String nombre, int edad, String deporte) throws DatoInvalidoException {
        super(nombre, edad);
        if (deporte.isBlank()) {
            throw new DatoInvalidoException("El deporte no puede estar vacío.");
        }
        this.deporte = deporte;
    }

    @Override
    public String mostrarTipo() {
        return "Atleta - Deporte: " + deporte;
    }
}

