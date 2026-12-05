import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Solicitud {
    private int id;
    private LocalDate fecha;
    private String estado;
    private List<DetalleSolicitud> detalles = new ArrayList<>();
    private List<Comprobante> comprobantes = new ArrayList<>();

    public Solicitud(Organizacion org) {
        this.fecha = LocalDate.now();
        this.estado = "Pendiente";
    }

    public boolean registrarDetalle(Producto prod, int cantidad) {
        DetalleSolicitud det = new DetalleSolicitud(prod, cantidad);
        if (det.validarYDescontarStock()) {
            agregarDetalle(det);
            return true;
        }
        setEstado("Rechazada");
        return false;
    }

    public Comprobante emitirComprobante(LocalDate fechaActual) {
        Comprobante comp = new Comprobante(fechaActual);
        agregarComprobante(comp);
        return comp;
    }

    public List<Donacion> obtenerDonacionesDisponibles() {
        List<Donacion> donacionesSolicitud = new ArrayList<>();
        for (DetalleSolicitud det : detalles) {
            Donacion donacion = det.obtenerDonacionDisponible();
            if (donacion != null && !donacionesSolicitud.contains(donacion)) {
                donacionesSolicitud.add(donacion);
            }
        }
        return donacionesSolicitud;
    }

    public void agregarDetalle(DetalleSolicitud detalle) {
        if (detalle != null && !detalles.contains(detalle)) {
            detalles.add(detalle);
        }
    }

    public void agregarComprobante(Comprobante comprobante) {
        if (comprobante != null && !comprobantes.contains(comprobante)) {
            comprobantes.add(comprobante);
        }
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<DetalleSolicitud> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    public List<Comprobante> getComprobantes() {
        return Collections.unmodifiableList(comprobantes);
    }
}