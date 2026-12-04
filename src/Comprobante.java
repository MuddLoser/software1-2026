import java.time.LocalDate;

public class Comprobante {
    private String id;
    private LocalDate fecha;

    public Comprobante(String id, LocalDate fecha) {
        this.id = id;
        this.fecha = fecha;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
