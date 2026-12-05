import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Donacion {
    private LocalDate fechaPublicacion;
    private LocalTime inicioVentanaRetiro;
    private LocalTime finVentanaRetiro;
    private String estado;
    private Donante donante;
    private List<Producto> productos = new ArrayList<>();

    public Donacion(LocalDate fechaPublicacion, LocalTime inicioVentanaRetiro,
                    LocalTime finVentanaRetiro, Donante donante) {
        this.fechaPublicacion = fechaPublicacion;
        this.inicioVentanaRetiro = inicioVentanaRetiro;
        this.finVentanaRetiro = finVentanaRetiro;
        this.estado = "Disponible";
        this.donante = donante;
        if (donante != null) {
            donante.agregarDonacion(this);
        }
    }

    public boolean estaDisponible() {
        return "Disponible".equalsIgnoreCase(estado);
    }

    public void actualizarEstado() {
        if (productos.isEmpty()) {
            return;
        }
        boolean sinStock = true;
        for (Producto p : productos) {
            if (p.getCantidad() > 0) {
                sinStock = false;
                break;
            }
        }
        if (sinStock) {
            this.estado = "Agotada";
        }
    }

    public void agregarProducto(Producto producto) {
        if (producto != null && !productos.contains(producto)) {
            productos.add(producto);
        }
    }

    public Donante getDonante() {
        return donante;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public LocalTime getInicioVentanaRetiro() {
        return inicioVentanaRetiro;
    }

    public LocalTime getFinVentanaRetiro() {
        return finVentanaRetiro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }
}