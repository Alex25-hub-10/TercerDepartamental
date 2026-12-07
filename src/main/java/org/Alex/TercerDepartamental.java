package org.Alex;
import java.util.Scanner;
public class TercerDepartamental {
    static String[] alumnos;
    static String[] materias;
    static double[][] calificaciones;
    static double[] promedios;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarEncabezado();
        configuraciondelsistema();
        menu();
    }

    public static void mostrarEncabezado() {
        System.out.println("========================================");
        System.out.println("TERCER EXAMEN DEPARTAMENTAL");
        System.out.println("Alumno: Alexander Jeriel Escamilla Alvarez");
        System.out.println("Boleta: 2026090358");
        System.out.println("Grupo: 3IM10");
        System.out.println("Proyecto: Sistema de control de calificaciones escolares");
        System.out.println("========================================\n");
    }

    public static void configuraciondelsistema() {
        System.out.println("=========================================");
        System.out.println("CONFIGURACION DEL SISTEMA");
        System.out.println("=========================================");
        int numAlumnos = leerEntero("Numero de alumnos: ");
        int numMaterias = leerEntero("Número de materias: ");

        alumnos = new String[numAlumnos];
        materias = new String[numMaterias];
        calificaciones = new double[numAlumnos][numMaterias];
        promedios = new double[numAlumnos];

        for (int i = 0; i < numMaterias; i++) {
            System.out.print("Nombre de la materia " + (i + 1) + ": ");
            materias[i] = sc.nextLine();
        }

        System.out.println("Configuración realizada correctamente.");
        System.out.println("========================================\n");
    }

    public static int leerEntero(String mensaje) {
        int valor;
        do {
            System.out.print(mensaje);
            valor = sc.nextInt();
            if (valor <= 0) {
                System.out.println("Error: El valor debe ser mayor que cero.");
            }
        } while (valor <= 0);
        sc.nextLine();
        return valor;
    }

    public static void menu() {
        int opc;
        int totalMaterias = materias.length;
        int opcSalir = totalMaterias + 5;

        do {
            System.out.println("\n========================================");
            System.out.println("SISTEMA DE CALIFICACIONES");
            System.out.println("========================================");
            System.out.println("1. Capturar alumnos");

            for (int i = 0; i < totalMaterias; i++) {
                System.out.println((i + 2) + ". Capturar calificaciones de " + materias[i]);
            }

            System.out.println((totalMaterias + 2) + ". Mostrar calificaciones");
            System.out.println((totalMaterias + 3) + ". Mostrar promedios por alumno");
            System.out.println((totalMaterias + 4) + ". Ordenar alumnos por promedio");
            System.out.println(opcSalir + ". Salir");
            System.out.println("========================================");
            System.out.print("Selecciona una opción: ");
            opc = sc.nextInt();
            sc.nextLine();

            if (opc == 1) {
                capturarAlumnos();
            } else if (opc >= 2 && opc <= totalMaterias + 1) {
                capturarCalificaciones(opc - 2);
            } else if (opc == totalMaterias + 2) {
                mostrarCalificaciones();
            } else if (opc == totalMaterias + 3) {
                mostrarPromedios();
            } else if (opc == totalMaterias + 4) {
                ordenarPorBurbuja();
            } else if (opc == opcSalir) {
                System.out.println("\nSaliendo del sistema... ¡Nos vemos!");
            } else {
                System.out.println("\nOpción no válida. Intenta de nuevo.");
            }

        } while (opc != opcSalir);
    }

    public static void capturarAlumnos() {
        System.out.println("\n========================================");
        System.out.println("CAPTURA DE ALUMNOS");
        System.out.println("========================================");

        for (int i = 0; i < alumnos.length; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            alumnos[i] = sc.nextLine();
        }

        System.out.println("Alumnos registrados correctamente.");
    }

    public static void capturarCalificaciones(int indiceMateria) {

        if (alumnos[0] == null) {
            System.out.println("\nAviso: Primero debes capturar los nombres de los alumnos (Opción 1).");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("CAPTURA DE CALIFICACIONES");
        System.out.println(materias[indiceMateria].toUpperCase());
        System.out.println("========================================");

        for (int i = 0; i < alumnos.length; i++) {
            System.out.print("Calificación de " + alumnos[i] + ": ");
            calificaciones[i][indiceMateria] = sc.nextDouble();
        }
        sc.nextLine();

        System.out.println("Calificaciones registradas correctamente.");
    }

    public static void mostrarCalificaciones() {
        System.out.println("\n============================================================");
        System.out.println("CALIFICACIONES");
        System.out.println("============================================================");

        System.out.printf("%-30s", "Alumno");

        for (int j = 0; j < materias.length; j++) {
            System.out.printf("%-30s", materias[j]);
        }
        System.out.println();

        for (int i = 0; i < alumnos.length; i++) {
            System.out.printf("%-30s", alumnos[i]);

            for (int j = 0; j < materias.length; j++) {
                if (calificaciones[i][j] % 1 == 0) {
                    System.out.printf("%-30.0f", calificaciones[i][j]);
                } else {
                    System.out.printf("%-30.2f", calificaciones[i][j]);
                }
            }
            System.out.println();
        }
    }

    public static void calcularPromedios() {
        for (int i = 0; i < alumnos.length; i++) {
            double suma = 0;
            for (int j = 0; j < materias.length; j++) {
                suma += calificaciones[i][j];
            }
            promedios[i] = suma / materias.length;
        }
    }

    public static void mostrarPromedios() {
        calcularPromedios(); // Aseguramos que estén actualizados

        System.out.println("\n========================================");
        System.out.println("PROMEDIOS POR ALUMNO");
        System.out.println("========================================");
        System.out.printf("%-30s %-10s%n", "Alumno", "Promedio");

        for (int i = 0; i < alumnos.length; i++) {
            String nombre = (alumnos[i] != null) ? alumnos[i] : "Sin nombre";
            System.out.printf("%-30s %.2f%n", nombre, promedios[i]);
        }
        System.out.println("========================================");
    }

    public static void ordenarPorBurbuja() {
        calcularPromedios();
        int n = alumnos.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                (promedios[j] < promedios[j + 1]) {
                    // 1. Intercambiar promedios
                    double tempProm = promedios[j];
                    promedios[j] = promedios[j + 1];
                    promedios[j + 1] = tempProm;

                    // 2. Intercambiar nombres de alumnos
                    String tempAlumno = alumnos[j];
                    alumnos[j] = alumnos[j + 1];
                    alumnos[j + 1] = tempAlumno;

                    // 3. Intercambiar filas completas de calificaciones
                    double[] tempCalif = calificaciones[j];
                    calificaciones[j] = calificaciones[j + 1];
                    calificaciones[j + 1] = tempCalif;
                }
            }
        }
    }
}