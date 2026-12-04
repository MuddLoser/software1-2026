import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Voluntario extends Usuario {
    private String vehiculo;
    private String disponibilidad;
    private List<Ruta> rutas = new ArrayList<>();

    public Voluntario(String nombre, String correo, String telefono, String direccion,
                      String vehiculo, String disponibilidad) {
        super(nombre, correo, telefono, direccion);
        this.vehiculo = vehiculo;
        this.disponibilidad = disponibilidad;
    }

    public void agregarRuta(Ruta ruta) {
        if (ruta != null && !rutas.contains(ruta)) {
            rutas.add(ruta);
        }
    }

    public List<Ruta> getRutas() {
        return Collections.unmodifiableList(rutas);
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
}
