import java.time.LocalDate;
import java.time.LocalDateTime;

public class Donacion {
    private LocalDate fechaPublicacion;
    private LocalDateTime inicioVentanaRetiro;
    private LocalDateTime finVentanaRetiro;
    private String estado;

    public Donacion(LocalDate fechaPublicacion, LocalDateTime inicioVentanaRetiro,
                    LocalDateTime finVentanaRetiro, String estado) {
        this.fechaPublicacion = fechaPublicacion;
        this.inicioVentanaRetiro = inicioVentanaRetiro;
        this.finVentanaRetiro = finVentanaRetiro;
        this.estado = estado;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public LocalDateTime getInicioVentanaRetiro() {
        return inicioVentanaRetiro;
    }

    public void setInicioVentanaRetiro(LocalDateTime inicioVentanaRetiro) {
        this.inicioVentanaRetiro = inicioVentanaRetiro;
    }

    public LocalDateTime getFinVentanaRetiro() {
        return finVentanaRetiro;
    }

    public void setFinVentanaRetiro(LocalDateTime finVentanaRetiro) {
        this.finVentanaRetiro = finVentanaRetiro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
