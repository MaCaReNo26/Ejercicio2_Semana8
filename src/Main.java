
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Olimpiada olimpiada = null;
        try {
            System.out.print("Ingrese el nombre de la Olimpiada: ");
            olimpiada = new Olimpiada(sc.nextLine());
        } catch (DatoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        int opc;
        do {
            System.out.println("\n--------------|| OLIMPIADAS ||--------------");
            System.out.println("1. Crear evento");
            System.out.println("2. Registrar Atleta");
            System.out.println("3. Registrar Equipo");
            System.out.println("4. Mostrar eventos");
            System.out.println("5. Mostrar participantes de un evento");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opc = sc.nextInt();
            sc.nextLine();
            switch (opc) {
                case 1 -> {
                    System.out.print("Nombre del evento: ");
                    String nombreEvento = sc.nextLine();

                    try {
                        Evento ev = new Evento(nombreEvento);
                        olimpiada.agregarEvento(ev);
                        System.out.println("Evento registrado correctamente.");
                    } catch (DatoInvalidoException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 2 -> {
                    System.out.print("Nombre del evento donde se registrará: ");
                    String eventoBuscado = sc.nextLine();
                    Evento evento = olimpiada.buscarEvento(eventoBuscado);
                    if (evento == null) {
                        System.out.println("Evento no encontrado.");
                        break;
                    }
                    try {
                        System.out.print("Nombre del atleta: ");
                        String nombre = sc.nextLine();
                        System.out.print("Edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Deporte: ");
                        String deporte = sc.nextLine();

                        Atleta a = new Atleta(nombre, edad, deporte);
                        evento.agregarParticipante(a);
                        System.out.println("Atleta registrado.");
                    } catch (DatoInvalidoException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 3 -> {
                    System.out.print("Nombre del evento: ");
                    String eventoBuscado = sc.nextLine();
                    Evento evento = olimpiada.buscarEvento(eventoBuscado);
                    if (evento == null) {
                        System.out.println("Evento no encontrado.");
                        break;
                    }
                    try {
                        System.out.print("Nombre del equipo: ");
                        String nombreEquipo = sc.nextLine();
                        System.out.print("Edad (representante): ");
                        int edad = sc.nextInt();
                        System.out.print("Número de integrantes: ");
                        int integrantes = sc.nextInt();
                        sc.nextLine();
                        Equipo eq = new Equipo(nombreEquipo, edad, integrantes);
                        evento.agregarParticipante(eq);
                        System.out.println("Equipo registrado.");
                    } catch (DatoInvalidoException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 4 -> olimpiada.listarEventos();
                case 5 -> {
                    System.out.print("Nombre del evento: ");
                    Evento evento = olimpiada.buscarEvento(sc.nextLine());

                    if (evento == null) {
                        System.out.println("Evento no encontrado.");
                    } else {
                        evento.listarParticipantes();
                    }
                }
                case 6 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opc != 6);
    }
}
