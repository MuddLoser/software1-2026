import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Solicitud {
    private String id;
    private LocalDate fecha;
    private String estado;
    private Organizacion organizacion;
    private List<DetalleSolicitud> detalles = new ArrayList<>();
    private List<Comprobante> comprobantes = new ArrayList<>();

    public Solicitud(Organizacion organizacion) {
        this.organizacion = organizacion;
        this.fecha = LocalDate.now();
        this.estado = "Pendiente";
    }

    public Comprobante registrarDetalle(Producto prod, int cantidad) {
        DetalleSolicitud det = new DetalleSolicitud(prod, cantidad);
        boolean ok = det.validarYDescontarStock();
        if (!ok) {
            setEstado("Rechazada");
            return null;
        }
        agregarDetalle(det);
        Comprobante comp = emitirComprobante(LocalDateTime.now());
        agregarComprobante(comp);
        setEstado("Confirmada");
        return comp;
    }

    public void agregarDetalle(DetalleSolicitud det) {
        if (det != null && !detalles.contains(det)) {
            detalles.add(det);
        }
    }

    public Comprobante emitirComprobante(LocalDateTime fechaActual) {
        return new Comprobante(fechaActual);
    }

    public void agregarComprobante(Comprobante comp) {
        if (comp != null && !comprobantes.contains(comp)) {
            comprobantes.add(comp);
        }
    }

    public List<Donacion> obtenerDonacionesDisponibles() {
        List<Donacion> resultado = new ArrayList<>();
        for (DetalleSolicitud det : detalles) {
            Donacion donacion = det.obtenerDonacionDisponible();
            if (donacion != null && !resultado.contains(donacion)) {
                resultado.add(donacion);
            }
        }
        return resultado;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Organizacion getOrganizacion() {
        return organizacion;
    }

    public void setOrganizacion(Organizacion organizacion) {
        this.organizacion = organizacion;
    }

    public List<DetalleSolicitud> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    public List<Comprobante> getComprobantes() {
        return Collections.unmodifiableList(comprobantes);
    }
}
