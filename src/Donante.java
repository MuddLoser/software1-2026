public class Donante extends Usuario {
    private String tipo;
    private String horario;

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
}
