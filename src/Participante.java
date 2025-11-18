public abstract class Participante {
    protected String nombre;
    protected int edad;
    public Participante(String nombre, int edad) throws DatoInvalidoException {
        if (nombre.isBlank()) {
            throw new DatoInvalidoException("El nombre no puede estar vacío.");
        }
        if (edad <= 0) {
            throw new DatoInvalidoException("La edad debe ser mayor que cero.");
        }
        this.nombre = nombre;
        this.edad = edad;
    }
    public abstract String mostrarTipo();
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
}
