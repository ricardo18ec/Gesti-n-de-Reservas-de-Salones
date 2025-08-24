import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static GestorReservas gestor;

    public static void main(String[] args) {
        gestor = new GestorReservas(10, 50, 50, 20);

        // Salones iniciales
        gestor.agregarSalon(new Salon(1, "Pequeño", 20, 100.0, 10));
        gestor.agregarSalon(new Salon(2, "Mediano", 50, 200.0, 10));
        gestor.agregarSalon(new Salon(3, "Grande", 200, 1000.0, 10));
        gestor.agregarSalon(new Salon(4, "Mediano", 60, 250.0, 10));

        boolean running = true;
        while (running) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Crear solicitud de reserva");
            System.out.println("2. Asignar salón a solicitud");
            System.out.println("3. Mostrar solicitudes");
            System.out.println("4. Mostrar reservas");
            System.out.println("5. Cancelar reserva");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1: crearSolicitud(); break;
                case 2: asignarSalon(); break;
                case 3: mostrarSolicitudes(); break;
                case 4: mostrarReservas(); break;
                case 5: cancelarReserva(); break;
                case 6: running = false; break;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    private static void crearSolicitud() {
        System.out.print("Nombre del organizador: ");
        String nombre = scanner.nextLine();
        System.out.print("Teléfono: ");
        String tel = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        Organizador org = new Organizador(nombre, tel, email);

        System.out.print("Nombre del evento: ");
        String evento = scanner.nextLine();
        System.out.print("Tipo de evento (VIP/Social/Corporativo): ");
        String tipoEvento = scanner.nextLine();
        System.out.print("Fecha (yyyy-MM-dd): ");
        LocalDate fecha = LocalDate.parse(scanner.nextLine());
        System.out.print("Hora inicio (HH:mm): ");
        LocalTime hora = LocalTime.parse(scanner.nextLine());
        System.out.print("Duración en horas: ");
        int dur = scanner.nextInt();
        System.out.print("Asistentes estimados: ");
        int asist = scanner.nextInt();
        scanner.nextLine();

        SolicitudReserva s = gestor.crearSolicitud(org, evento, tipoEvento, fecha, hora, dur, asist);
        if (s != null) {
            System.out.println("Solicitud creada con ID: " + s.getIdSolicitud());
        } else {
            System.out.println("No se pudo crear la solicitud (capacidad máxima alcanzada).");
        }
    }

    private static void asignarSalon() {
        System.out.print("Ingrese ID de la solicitud: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Reserva r = gestor.asignarSalonASolicitud(id);
        if (r != null) {
            System.out.println("Reserva provisional creada con ID: " + r.getSolicitud().getIdSolicitud() +
                               " en salón " + r.getSalonAsignado().getNumero() +
                               " por " + r.getMontoTotal() + " Q");
        } else {
            System.out.println("No se pudo asignar un salón, solicitud enviada a lista de espera.");
        }
    }

    private static void mostrarSolicitudes() {
        SolicitudReserva[] arr = gestor.getSolicitudes();
        for (int i = 0; i < gestor.getSolicitudesCount(); i++) {
            SolicitudReserva s = arr[i];
            System.out.println("ID: " + s.getIdSolicitud() +
                               ", Evento: " + s.getNombreEvento() +
                               ", Estado: " + s.getEstado());
        }
    }

    private static void mostrarReservas() {
        Reserva[] arr = gestor.getReservas();
        for (int i = 0; i < gestor.getReservasCount(); i++) {
            Reserva r = arr[i];
            System.out.println("Reserva ID: " + r.getSolicitud().getIdSolicitud() +
                               ", Evento: " + r.getSolicitud().getNombreEvento() +
                               ", Salón: " + r.getSalonAsignado().getNumero() +
                               ", Estado: " + r.getEstado() +
                               ", Monto: " + r.getMontoTotal());
        }
    }

    private static void cancelarReserva() {
        System.out.print("Ingrese ID de la solicitud a cancelar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        boolean ok = gestor.cancelarReserva(id);
        if (ok) System.out.println("Reserva cancelada exitosamente.");
        else System.out.println("No se encontró la reserva con ese ID.");
    }
}
