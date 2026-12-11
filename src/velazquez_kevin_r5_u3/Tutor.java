package velazquez_kevin_r5_u3;

/**
 * Cuenta de tipo Tutor. Da seguimiento a la calificación de un Alumno asignado.
 */
public class Tutor extends Usuario implements Calificaciones {

    private Alumno alumno;

    public Tutor(int id, String nombre, String apellido, String correoElectronico, Alumno alumno) {
        super(id, nombre, apellido, correoElectronico);
        this.alumno = alumno;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    @Override
    public void mostrarCalificaciones() {
        if (alumno == null) {
            System.out.println(getNombre() + " " + getApellido() + " no tiene un alumno asignado.");
            return;
        }
        System.out.println("El tutor " + getNombre() + " " + getApellido()
                + " da seguimiento al alumno " + alumno.getNombre() + " " + alumno.getApellido()
                + ", quien tiene una calificacion de: " + alumno.getCalificacion());
    }

    @Override
    public String getRol() {
        return "Tutor";
    }
}
