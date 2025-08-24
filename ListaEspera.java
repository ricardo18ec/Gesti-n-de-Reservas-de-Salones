public class ListaEspera {
    private SolicitudReserva[] cola;
    private int frente;
    private int fin;
    private int count;

    public ListaEspera(int capacidad) {
        cola = new SolicitudReserva[capacidad];
        frente = 0;
        fin = 0;
        count = 0;
    }

    public boolean encolar(SolicitudReserva s) {
        if (count < cola.length) {
            cola[fin] = s;
            fin = (fin + 1) % cola.length;
            count++;
            return true;
        }
        return false;
    }

    public SolicitudReserva desencolar() {
        if (count > 0) {
            SolicitudReserva s = cola[frente];
            frente = (frente + 1) % cola.length;
            count--;
            return s;
        }
        return null;
    }

    public boolean estaVacia() { return count == 0; }
    public int getCount() { return count; }
}
