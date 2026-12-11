package velazquez_kevin_r5_u3;

/**
 * Simulación del sistema escolar de la escuela de informática Río Grande.
 *
 * @author kevin
 * Universidad: Universidad Virtual del Estado de Guanajuato
 * Módulo: Programación orientada a objetos
 * Reto 5: Proyecto final del paradigma orientado a objetos
 * Alumno: Kevin Velazquez Ocampo
 * Fecha: 24/07/2026
 */
public class Main {

    public static void main(String[] args) {
        BaseDatos baseDatos = new BaseDatos();

        System.out.println("===== Registrando cuentas en el sistema =====");
        Maestro maestro = new Maestro(1, "Laura", "Mendez", "laura.mendez@riogrande.edu");
        Alumno alumno = new Alumno(2, "Diego", "Ramirez", "diego.ramirez@riogrande.edu");
        Tutor tutor = new Tutor(3, "Carlos", "Ramirez", "carlos.ramirez@riogrande.edu", alumno);

        baseDatos.guardarMaestro(maestro);
        baseDatos.guardarAlumno(alumno);
        baseDatos.guardarTutor(tutor);

        System.out.println("\n===== El maestro captura la calificacion del alumno =====");
        alumno.guardarCalificacion(9.2);

        System.out.println("\n===== Perfiles de cada cuenta (interfaz Perfil / clase abstracta Usuario) =====");
        maestro.imprimirPerfil();
        alumno.imprimirPerfil();
        tutor.imprimirPerfil();

        System.out.println("\n===== Consulta de calificaciones (interfaz Calificaciones) =====");
        alumno.mostrarCalificaciones();
        tutor.mostrarCalificaciones();

        System.out.println("\n===== Busqueda en la base de datos por Id (retorno de valores) =====");
        Alumno encontrado = baseDatos.buscarAlumnoPorId(2);
        if (encontrado != null) {
            System.out.println("Alumno encontrado: " + encontrado.getNombre() + " " + encontrado.getApellido());
        }

        baseDatos.listarTodo();
    }

}
