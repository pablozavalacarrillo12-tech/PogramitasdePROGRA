import java.util.Scanner;

public class Calificaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int ALUMNOS = 10;
        final int MATERIAS = 3;
        String[] materias = {"Programación", "Fundamentos", "Matemáticas"};

        // almacena calificaciones: notas[alumnoIndex][materiaIndex]
        double[][] notas = new double[ALUMNOS][MATERIAS];

        // Totales por materia (para calcular promedio general por materia)
        double[] totalesPorMateria = new double[MATERIAS];

        // (Opcional) Nombres de alumnos para presentarlo más claro
        String[] nombres = new String[ALUMNOS];

        System.out.println("Captura de calificaciones (0 - 100). Hay " + ALUMNOS + " alumnos.");
        System.out.println("Si no quieres ingresar nombre, presiona Enter para usar 'AlumnoX'.");
        System.out.println();

        for (int i = 0; i < ALUMNOS; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            String nombre = sc.nextLine().trim();
            if (nombre.isEmpty()) {
                nombre = "Alumno" + (i + 1);
            }
            nombres[i] = nombre;

            for (int j = 0; j < MATERIAS; j++) {
                double cal;
                while (true) {
                    System.out.print("  Calificación de " + materias[j] + " para " + nombre + " (0-100): ");
                    String linea = sc.nextLine().trim();
                    try {
                        cal = Double.parseDouble(linea);
                        if (cal < 0 || cal > 100) {
                            System.out.println("    >> Ingresa un valor entre 0 y 100.");
                        } else {
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("    >> Entrada no válida. Ingresa un número (ej. 78.5).");
                    }
                }
                notas[i][j] = cal;
                totalesPorMateria[j] += cal;
            }
            System.out.println();
        }

        // Mostrar promedio por alumno (opcional)
        System.out.println("PROMEDIOS POR ALUMNO:");
        for (int i = 0; i < ALUMNOS; i++) {
            double sumaAlumno = 0;
            for (int j = 0; j < MATERIAS; j++) {
                sumaAlumno += notas[i][j];
            }
            double promedioAlumno = sumaAlumno / MATERIAS;
            System.out.printf("%-12s -> Promedio: %.2f%n", nombres[i], promedioAlumno);
        }

        // Calcular y mostrar promedio general por materia
        System.out.println("\nPROMEDIO GENERAL POR MATERIA (clase):");
        for (int j = 0; j < MATERIAS; j++) {
            double promedioMateria = totalesPorMateria[j] / ALUMNOS;
            System.out.printf("%-12s : %.2f%n", materias[j], promedioMateria);
        }

        sc.close();
    }
}
