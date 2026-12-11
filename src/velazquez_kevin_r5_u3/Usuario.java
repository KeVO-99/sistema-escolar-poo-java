package velazquez_kevin_r5_u3;

/**
 * Clase abstracta que agrupa los datos y el comportamiento común
 * a cualquier cuenta del sistema escolar (Maestro, Alumno, Tutor).
 */
public abstract class Usuario implements Perfil {

    private int id;
    private String nombre;
    private String apellido;
    private String correoElectronico;

    public Usuario(int id, String nombre, String apellido, String correoElectronico) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correoElectronico = correoElectronico;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    /**
     * Cada tipo de cuenta define su propio rol; obliga a las subclases
     * a especializar el comportamiento (uso real de la clase abstracta).
     */
    public abstract String getRol();

    @Override
    public void imprimirPerfil() {
        System.out.println("---- Perfil de " + getRol() + " ----");
        System.out.println("Id: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Correo electronico: " + correoElectronico);
    }
}
