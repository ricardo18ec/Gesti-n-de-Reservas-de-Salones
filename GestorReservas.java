import java.time.LocalDate;
import java.time.LocalTime;

public class GestorReservas {
    private Salon[] salones;
    private int salonesCount;
    private SolicitudReserva[] solicitudes;
    private int solicitudesCount;
    private Reserva[] reservas;
    private int reservasCount;
    private ListaEspera listaEspera;
    private int nextSolicitudId = 1;
    private int nextReservaId = 1;

    public GestorReservas(int maxSalones, int maxSolicitudes, int maxReservas, int capacidadEspera) {
        salones = new Salon[maxSalones];
        solicitudes = new SolicitudReserva[maxSolicitudes];
        reservas = new Reserva[maxReservas];
        listaEspera = new ListaEspera(capacidadEspera);
        salonesCount = 0;
        solicitudesCount = 0;
        reservasCount = 0;
    }

    public boolean agregarSalon(Salon s) {
        if (salonesCount < salones.length) {
            salones[salonesCount++] = s;
            return true;
        }
        return false;
    }

    public SolicitudReserva crearSolicitud(Organizador org, String nombreEvento, String tipoEvento,
                                           LocalDate fecha, LocalTime inicio, int duracion, int asistentes) {
        if (solicitudesCount < solicitudes.length) {
            SolicitudReserva s = new SolicitudReserva(nextSolicitudId++, org, nombreEvento, tipoEvento,
                    fecha, inicio, duracion, asistentes);
            solicitudes[solicitudesCount++] = s;
            return s;
        }
        return null;
    }

    public Reserva asignarSalonASolicitud(int idSolicitud) {
        SolicitudReserva sol = buscarSolicitudPorId(idSolicitud);
        if (sol == null) return null;

        for (int i = 0; i < salonesCount; i++) {
            Salon salon = salones[i];
            if (cumpleReglas(sol, salon) && salon.estaDisponible(sol.getFecha(), sol.getHoraInicio(), sol.getDuracionHoras())) {
                Reserva r = new Reserva(nextReservaId++, sol, salon);
                reservas[reservasCount++] = r;
                salon.agregarReserva(r);
                sol.setEstado("Asignada");
                return r;
            }
        }
        sol.setEstado("EnListaEspera");
        listaEspera.encolar(sol);
        return null;
    }

    private boolean cumpleReglas(SolicitudReserva s, Salon salon) {
        if (s.getAsistentesEstimados() > salon.getCapacidadMax()) return false;
        if (s.getDuracionHoras() < 1 || s.getDuracionHoras() > 12) return false;
        if (salon.getTipo().equalsIgnoreCase("Grande") && !s.getTipoEvento().equalsIgnoreCase("VIP")) return false;
        return true;
    }

    public boolean procesarPagoDeposito(int idReserva, double monto) {
        for (int i = 0; i < reservasCount; i++) {
            if (reservas[i].getSolicitud().getIdSolicitud() == idReserva) {
                Reserva r = reservas[i];
                if (monto >= r.getMontoTotal() * 0.3) {
                    r.confirmarReserva();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cancelarReserva(int idReserva) {
        for (int i = 0; i < reservasCount; i++) {
            if (reservas[i].getSolicitud().getIdSolicitud() == idReserva) {
                reservas[i].cancelarReserva();
                SolicitudReserva siguiente = listaEspera.desencolar();
                if (siguiente != null) asignarSalonASolicitud(siguiente.getIdSolicitud());
                return true;
            }
        }
        return false;
    }

    public SolicitudReserva buscarSolicitudPorId(int id) {
        for (int i = 0; i < solicitudesCount; i++) {
            if (solicitudes[i].getIdSolicitud() == id) return solicitudes[i];
        }
        return null;
    }

    public Salon buscarSalonPorNumero(int numero) {
        for (int i = 0; i < salonesCount; i++) {
            if (salones[i].getNumero() == numero) return salones[i];
        }
        return null;
    }

    public Salon[] getSalones() { return salones; }
    public int getSalonesCount() { return salonesCount; }
    public SolicitudReserva[] getSolicitudes() { return solicitudes; }
    public int getSolicitudesCount() { return solicitudesCount; }
    public Reserva[] getReservas() { return reservas; }
    public int getReservasCount() { return reservasCount; }
    public ListaEspera getListaEspera() { return listaEspera; }
}
