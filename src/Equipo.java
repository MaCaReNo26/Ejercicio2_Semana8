public class Equipo extends Participante {
    private int integrantes;
    public Equipo(String nombre, int edad, int integrantes) throws DatoInvalidoException {
        super(nombre, edad);
        if (integrantes <= 1) {
            throw new DatoInvalidoException("Un equipo debe tener más de un integrante.");
        }
        this.integrantes = integrantes;
    }

    @Override
    public String mostrarTipo() {
        return "Equipo - Integrantes: " + integrantes;
    }
}
