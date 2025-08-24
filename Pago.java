import java.time.LocalDateTime;

public class Pago {
    private int idPago;
    private double monto;
    private LocalDateTime fechaPago;
    private String medioPago;

    public Pago(int idPago, double monto, LocalDateTime fechaPago, String medioPago) {
        this.idPago = idPago;
        this.monto = monto;
        this.fechaPago = fechaPago;
        this.medioPago = medioPago;
    }

    public double getMonto() { return monto; }
    public LocalDateTime getFechaPago() { return fechaPago; }
    public String getMedioPago() { return medioPago; }
}