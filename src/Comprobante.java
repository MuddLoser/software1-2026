import java.time.LocalDate;
import java.time.LocalDateTime;

public class Comprobante {
    private String id;
    private LocalDate fecha;
    private LocalDateTime fechaEmision;

    public Comprobante(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
        this.fecha = (fechaEmision != null) ? fechaEmision.toLocalDate() : LocalDate.now();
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

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }
}
