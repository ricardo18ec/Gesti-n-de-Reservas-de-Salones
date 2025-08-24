import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {
    private int idReserva;
    private SolicitudReserva solicitud;
    private Salon salonAsignado;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracionHoras;
    private double montoTotal;
    private boolean depositoPagado;
    private String estado;

    public Reserva(int idReserva, SolicitudReserva solicitud, Salon salon) {
        this.idReserva = idReserva;
        this.solicitud = solicitud;
        this.salonAsignado = salon;
        this.fecha = solicitud.getFecha();
        this.horaInicio = solicitud.getHoraInicio();
        this.duracionHoras = solicitud.getDuracionHoras();
        this.montoTotal = calcularMonto();
        this.depositoPagado = false;
        this.estado = "Provisional";
    }

    public double calcularMonto() {
        return salonAsignado.getCostoPorHora() * duracionHoras;
    }

    public void confirmarReserva() {
        this.depositoPagado = true;
        this.estado = "Confirmada";
    }

    public void cancelarReserva() {
        this.estado = "Cancelada";
    }

    public String getEstado() { return estado; }
    public boolean isDepositoPagado() { return depositoPagado; }
    public SolicitudReserva getSolicitud() { return solicitud; }
    public Salon getSalonAsignado() { return salonAsignado; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public int getDuracionHoras() { return duracionHoras; }
    public double getMontoTotal() { return montoTotal; }
}

