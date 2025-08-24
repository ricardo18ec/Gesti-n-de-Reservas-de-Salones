import java.time.LocalDate;
import java.time.LocalTime;

public class SolicitudReserva {
    private int idSolicitud;
    private Organizador organizador;
    private String nombreEvento;
    private String tipoEvento;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracionHoras;
    private int asistentesEstimados;
    private String estado; // Pendiente, Asignada, EnListaEspera, Cancelada
    private String comentarios;

    public SolicitudReserva(int id, Organizador org, String nombreEvento, String tipoEvento,
                            LocalDate fecha, LocalTime horaInicio, int duracion, int asistentes) {
        this.idSolicitud = id;
        this.organizador = org;
        this.nombreEvento = nombreEvento;
        this.tipoEvento = tipoEvento;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracionHoras = duracion;
        this.asistentesEstimados = asistentes;
        this.estado = "Pendiente";
    }

    public int getIdSolicitud() { return idSolicitud; }
    public Organizador getOrganizador() { return organizador; }
    public String getNombreEvento() { return nombreEvento; }
    public String getTipoEvento() { return tipoEvento; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public int getDuracionHoras() { return duracionHoras; }
    public int getAsistentesEstimados() { return asistentesEstimados; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
