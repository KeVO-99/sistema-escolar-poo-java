# Sistema escolar con programación orientada a objetos (Java)

Simulación por consola de un sistema escolar con tres tipos de cuenta: maestro, alumno y tutor. Registra las cuentas, captura una calificación y la consulta desde la cuenta del alumno y la del tutor.

Proyecto final del módulo *Programación orientada a objetos* (Ingeniería en Sistemas Computacionales, UVEG).

## Conceptos aplicados

- **Clase abstracta:** `Usuario` concentra los datos comunes (id, nombre, apellido, correo) y obliga a cada subclase a definir su rol con `getRol()`.
- **Herencia:** `Maestro`, `Alumno` y `Tutor` extienden `Usuario`.
- **Interfaces:** `Perfil` (mostrar el perfil) y `Calificaciones` (consultar calificaciones, solo `Alumno` y `Tutor`).
- **Polimorfismo:** cada cuenta imprime su perfil y sus calificaciones a su manera con la misma llamada.
- **Encapsulamiento:** atributos privados con getters y setters.
- **Composición:** un `Tutor` tiene asignado un `Alumno`.
- **Colecciones:** `BaseDatos` simula el almacenamiento con `ArrayList` y búsquedas por id.

## Estructura

```
src/velazquez_kevin_r5_u3/
    Main.java            Escenario de demostración
    Usuario.java         Clase abstracta base
    Maestro.java         Cuenta de maestro
    Alumno.java          Cuenta de alumno, administra su calificación
    Tutor.java           Cuenta de tutor, da seguimiento a un alumno
    Perfil.java          Interfaz de perfil
    Calificaciones.java  Interfaz de consulta de calificaciones
    BaseDatos.java       Almacenamiento simulado en memoria
```

## Cómo ejecutarlo

Requiere JDK 17 o superior.

```
javac -encoding UTF-8 -d out src/velazquez_kevin_r5_u3/*.java
java -cp out velazquez_kevin_r5_u3.Main
```

## Salida de ejemplo

```
===== Registrando cuentas en el sistema =====
[BD] INSERT INTO maestros -> registro con Id 1 guardado.
[BD] INSERT INTO alumnos -> registro con Id 2 guardado.
[BD] INSERT INTO tutores -> registro con Id 3 guardado.

===== Consulta de calificaciones (interfaz Calificaciones) =====
Diego Ramirez tiene una calificacion de: 9.2
El tutor Carlos Ramirez da seguimiento al alumno Diego Ramirez, quien tiene una calificacion de: 9.2
```
