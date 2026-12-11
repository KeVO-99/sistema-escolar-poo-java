package velazquez_kevin_r5_u3;

import java.util.ArrayList;

/**
 * Simula el almacenamiento y consulta de las cuentas del sistema escolar
 * en una base de datos, usando listas en memoria e impresiones en consola.
 */
public class BaseDatos {

    private ArrayList<Maestro> maestros;
    private ArrayList<Alumno> alumnos;
    private ArrayList<Tutor> tutores;

    public BaseDatos() {
        this.maestros = new ArrayList<>();
        this.alumnos = new ArrayList<>();
        this.tutores = new ArrayList<>();
    }

    public void guardarMaestro(Maestro maestro) {
        maestros.add(maestro);
        System.out.println("[BD] INSERT INTO maestros -> registro con Id " + maestro.getId() + " guardado.");
    }

    public void guardarAlumno(Alumno alumno) {
        alumnos.add(alumno);
        System.out.println("[BD] INSERT INTO alumnos -> registro con Id " + alumno.getId() + " guardado.");
    }

    public void guardarTutor(Tutor tutor) {
        tutores.add(tutor);
        System.out.println("[BD] INSERT INTO tutores -> registro con Id " + tutor.getId() + " guardado.");
    }

    public Alumno buscarAlumnoPorId(int id) {
        for (Alumno alumno : alumnos) {
            if (alumno.getId() == id) {
                return alumno;
            }
        }
        return null;
    }

    public ArrayList<Maestro> getMaestros() {
        return maestros;
    }

    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public ArrayList<Tutor> getTutores() {
        return tutores;
    }

    public void listarTodo() {
        System.out.println("\n[BD] SELECT * FROM maestros;");
        for (Maestro maestro : maestros) {
            maestro.imprimirPerfil();
        }

        System.out.println("\n[BD] SELECT * FROM alumnos;");
        for (Alumno alumno : alumnos) {
            alumno.imprimirPerfil();
        }

        System.out.println("\n[BD] SELECT * FROM tutores;");
        for (Tutor tutor : tutores) {
            tutor.imprimirPerfil();
        }
    }
}
