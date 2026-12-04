import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List; 
import java.util.ArrayList;
import java.util.Collections;

public class Donacion {
    private LocalDate fechaPublicacion;
    private LocalDateTime inicioVentanaRetiro;
    private LocalDateTime finVentanaRetiro;
    private String estado;
    private Donante donante;
    private List<Producto> productos = new ArrayList<>();


    public Donacion(LocalDate fechaPublicacion, LocalDateTime inicioVentanaRetiro,
                    LocalDateTime finVentanaRetiro, String estado, Donante donante) {
        this.fechaPublicacion = fechaPublicacion;
        this.inicioVentanaRetiro = inicioVentanaRetiro;
        this.finVentanaRetiro = finVentanaRetiro;
        this.estado = estado;
        setDonante(donante);
    }

    public void setDonante(Donante donante) {
        this.donante = donante;
        if (donante != null) {
            donante.agregarDonacion(this);
        }
    }

    public Donante getDonante() {
        return donante;
    }

    public void agregarProducto(Producto producto) {
        if (producto != null && !productos.contains(producto)) {
            productos.add(producto);
            producto.setDonacion(this);
        }
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    public boolean estaDisponible() {
        return "Disponible".equalsIgnoreCase(estado);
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
