import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Donante extends Usuario {
    private String tipo;
    private String horario;
    private List<Donacion> donaciones = new ArrayList<>();

    public Donante(String nombre, String correo, String telefono, String direccion,
                   String tipo, String horario) {
        super(nombre, correo, telefono, direccion);
        this.tipo = tipo;
        this.horario = horario;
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

    public void agregarDonacion(Donacion donacion) {
        if (donacion != null && !donaciones.contains(donacion)) {
            donaciones.add(donacion);
        }
    }

    public List<Donacion> getDonaciones() {
        return Collections.unmodifiableList(donaciones);
    }
}