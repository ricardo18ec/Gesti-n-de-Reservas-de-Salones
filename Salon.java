import java.time.LocalDate;
import java.time.LocalTime;

public class Salon {
    private int numero;
    private String tipo;
    private int capacidadMax;
    private double costoPorHora;
    private Reserva[] reservas;
    private int reservasCount;

    public Salon(int numero, String tipo, int capacidadMax, double costoPorHora, int maxReservas) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidadMax = capacidadMax;
        this.costoPorHora = costoPorHora;
        this.reservas = new Reserva[maxReservas];
        this.reservasCount = 0;
    }

    public int getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public int getCapacidadMax() { return capacidadMax; }
    public double getCostoPorHora() { return costoPorHora; }

    public boolean estaDisponible(LocalDate fecha, LocalTime inicio, int duracion) {
        for (int i = 0; i < reservasCount; i++) {
            Reserva r = reservas[i];
            if (r.getFecha().equals(fecha)) {
                LocalTime fin1 = inicio.plusHours(duracion);
                LocalTime fin2 = r.getHoraInicio().plusHours(r.getDuracionHoras());
                boolean solapa = !(fin1.isBefore(r.getHoraInicio()) || inicio.isAfter(fin2));
                if (solapa) return false;
            }
        }
        return true;
    }

    public boolean agregarReserva(Reserva r) {
        if (reservasCount < reservas.length) {
            reservas[reservasCount++] = r;
            return true;
        }
        return false;
    }

    public Reserva[] getReservas() { return reservas; }
    public int getReservasCount() { return reservasCount; }
}
