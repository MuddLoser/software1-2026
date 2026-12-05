import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Voluntario extends Usuario {
    private String vehiculo;
    private boolean disponibilidad;
    private List<Ruta> rutas = new ArrayList<>();

    public Voluntario(String nombre, String correo, String telefono, String direccion,
                      String vehiculo, boolean disponibilidad) {
        super(nombre, correo, telefono, direccion);
        this.vehiculo = vehiculo;
        this.disponibilidad = disponibilidad;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public void asignarRuta(Ruta ruta) {
        if (ruta != null && !rutas.contains(ruta)) {
            rutas.add(ruta);
        }
    }

    public List<Ruta> getRutas() {
        return Collections.unmodifiableList(rutas);
    }
}