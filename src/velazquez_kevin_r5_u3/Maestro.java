package velazquez_kevin_r5_u3;

/**
 * Cuenta de tipo Maestro. Hereda de Usuario los datos básicos de la cuenta.
 */
public class Maestro extends Usuario {

    public Maestro(int id, String nombre, String apellido, String correoElectronico) {
        super(id, nombre, apellido, correoElectronico);
    }

    @Override
    public String getRol() {
        return "Maestro";
    }
}
