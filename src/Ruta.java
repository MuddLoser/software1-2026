import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ruta {
    private String inicio;
    private String fin;
    private List<Solicitud> solicitudes = new ArrayList<>();

    public Ruta(String inicio, String fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    public void agregarSolicitud(Solicitud solicitud) {
        if (solicitud != null && !solicitudes.contains(solicitud)) {
            solicitudes.add(solicitud);
        }
    }

    public List<Solicitud> getSolicitudes() {
        return Collections.unmodifiableList(solicitudes);
    }

    public String getInicio() {
        return inicio;
    }

    public void setInicio(String inicio) {
        this.inicio = inicio;
    }

    public String getFin() {
        return fin;
    }

    public void setFin(String fin) {
        this.fin = fin;
    }
}
