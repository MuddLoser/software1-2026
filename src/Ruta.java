import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ruta {
    private LocalTime inicio;
    private LocalTime fin;
    private List<Solicitud> solicitudes = new ArrayList<>();

    public Ruta(LocalTime inicio, LocalTime fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    public LocalTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalTime inicio) {
        this.inicio = inicio;
    }

    public LocalTime getFin() {
        return fin;
    }

    public void setFin(LocalTime fin) {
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
}