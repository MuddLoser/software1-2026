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

    public void agregarSolicitud(Solicitud solicitud) {
        if (solicitud != null && !solicitudes.contains(solicitud)) {
            solicitudes.add(solicitud);
        }
    }

    public List<Solicitud> getSolicitudes() {
        return Collections.unmodifiableList(solicitudes);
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
}
