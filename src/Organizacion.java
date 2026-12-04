import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Organizacion extends Usuario {
    private String tipo;
    private String horario;
    private int cantidadMiembros;
    private List<Solicitud> solicitudes = new ArrayList<>();

    public Organizacion(String nombre, String correo, String telefono, String direccion,
                        String tipo, String horario, int cantidadMiembros) {
        super(nombre, correo, telefono, direccion);
        this.tipo = tipo;
        this.horario = horario;
        this.cantidadMiembros = cantidadMiembros;
    }

    public Comprobante solicitarDonacion(Producto prod, int cantidad) {
        Solicitud s = new Solicitud(this);
        boolean registrada = s.registrarDetalle(prod, cantidad);

        if (registrada) {
            Comprobante comp = s.emitirComprobante(LocalDate.now());
            agregarSolicitud(s);
            return comp;
        }
        return null;
    }

    public List<Donacion> consultarDonaciones(double radioKm) {
        List<Donacion> donacionesCercanas = new ArrayList<>();

        for (Solicitud s : solicitudes) {
            List<Donacion> donacionesSolicitud = s.obtenerDonacionesDisponibles();

            for (Donacion donacion : donacionesSolicitud) {
                Donante donante = donacion.getDonante();
                String direccionDonante = donante.getDireccion();
                double distancia = calcularDistancia(direccionDonante);

                if (distancia <= radioKm && !donacionesCercanas.contains(donacion)) {
                    donacionesCercanas.add(donacion);
                }
            }
        }

        return donacionesCercanas;
    }

    public double calcularDistancia(String direccionDestino) {
        if (getDireccion() == null || direccionDestino == null) {
            return Double.MAX_VALUE;
        }
        if (getDireccion().trim().equalsIgnoreCase(direccionDestino.trim())) {
            return 0.0;
        }
        return Double.MAX_VALUE;
    }

    public void agregarSolicitud(Solicitud solicitud) {
        if (solicitud != null && !solicitudes.contains(solicitud)) {
            solicitudes.add(solicitud);
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getCantidadMiembros() {
        return cantidadMiembros;
    }

    public void setCantidadMiembros(int cantidadMiembros) {
        this.cantidadMiembros = cantidadMiembros;
    }

    public List<Solicitud> getSolicitudes() {
        return Collections.unmodifiableList(solicitudes);
    }
}