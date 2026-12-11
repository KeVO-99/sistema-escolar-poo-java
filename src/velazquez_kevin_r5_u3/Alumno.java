package velazquez_kevin_r5_u3;

/**
 * Cuenta de tipo Alumno. Además de los datos básicos, administra su calificación.
 */
public class Alumno extends Usuario implements Calificaciones {

    private double calificacion;

    public Alumno(int id, String nombre, String apellido, String correoElectronico) {
        super(id, nombre, apellido, correoElectronico);
        this.calificacion = 0.0;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void guardarCalificacion(double calificacion) {
        this.calificacion = calificacion;
        System.out.println("Guardando calificacion de " + getNombre() + " " + getApellido()
                + " en la base de datos...");
    }

    @Override
    public void mostrarCalificaciones() {
        System.out.println(getNombre() + " " + getApellido() + " tiene una calificacion de: " + calificacion);
    }

    @Override
    public String getRol() {
        return "Alumno";
    }
}
