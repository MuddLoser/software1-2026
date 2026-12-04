import java.time.LocalDate;

public class Comprobante {
    private int id;
    private LocalDate fecha;

    public Comprobante(LocalDate fechaActual) {
        this.fecha = fechaActual;
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}