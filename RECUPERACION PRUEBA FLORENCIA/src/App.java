import bibliotecas.Estadistica;
import bibliotecas.Fechas;
import bibliotecas.Matematica;
import bibliotecas.Texto;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENU DE PRUEBAS - BIBLIOTECAS JAVA ===");
            System.out.println("1. Probar Matematicas (esPar, redondear)");
            System.out.println("2. Probar Texto (contarVocales, reemplazarTexto)");
            System.out.println("3. Probar Estadistica (reprobados, existeNota)");
            System.out.println("4. Probar Fechas (esBisiesto, sumarMeses)");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");

            while (!sc.hasNextInt()) {
                System.out.print("Ingresa un numero entero valido: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar salto de linea

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa un numero entero para saber si es par: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida. Se esperaba un numero entero.");
                        sc.nextLine();
                        break;
                    }
                    int entero = sc.nextInt();
                    System.out.println("¿Es par? " + Matematica.esPar(entero));

                    System.out.print("Ingresa un numero decimal para redondear: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Entrada invalida. Se esperaba un numero decimal.");
                        sc.nextLine();
                        break;
                    }
                    double decimal = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Redondeado: " + Matematica.redondear(decimal));
                    break;

                case 2:
                    System.out.print("Ingresa un texto (no vacio): ");
                    String cadena = sc.nextLine();
                    if (cadena.trim().isEmpty()) {
                        System.out.println("Error: el texto no puede estar vacio.");
                        break;
                    }
                    System.out.println("Cantidad de vocales: " + Texto.contarVocales(cadena));

                    System.out.print("Texto a reemplazar: ");
                    String buscar = sc.nextLine();
                    System.out.print("Nuevo texto: ");
                    String reemplazo = sc.nextLine();
                    if (buscar.isEmpty()) {
                        System.out.println("Error: el texto a reemplazar no puede estar vacio.");
                        break;
                    }
                    System.out.println("Resultado: " + Texto.reemplazarTexto(cadena, buscar, reemplazo));
                    break;

                case 3:
                    System.out.print("¿Cuantas notas aleatorias (0-20) deseas generar? (1 a 50): ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida. Se esperaba un entero.");
                        sc.nextLine();
                        break;
                    }
                    int cantidad = sc.nextInt();
                    if (cantidad <= 0 || cantidad > 50) {
                        System.out.println("Error: la cantidad debe estar entre 1 y 50.");
                        sc.nextLine();
                        break;
                    }
                    int[] notas = Estadistica.generarNotas(cantidad);
                    System.out.println("Notas generadas: " + Arrays.toString(notas));
                    System.out.println("Cantidad de reprobados (< 14): " + Estadistica.reprobados(notas));

                    System.out.print("Ingresa una nota a buscar (0 a 20): ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida. Se esperaba un entero.");
                        sc.nextLine();
                        break;
                    }
                    int buscada = sc.nextInt();
                    sc.nextLine();
                    if (buscada < 0 || buscada > 20) {
                        System.out.println("Error: la nota debe estar entre 0 y 20.");
                        break;
                    }
                    System.out.println("¿Existe la nota " + buscada + "? " + Estadistica.existeNota(notas, buscada));
                    break;

                case 4:
                    System.out.print("Ingresa un anio para verificar si es bisiesto (1 a 9999): ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida. Se esperaba un entero.");
                        sc.nextLine();
                        break;
                    }
                    int anio = sc.nextInt();
                    if (anio < 1 || anio > 9999) {
                        System.out.println("Error: ingresa un anio valido entre 1 y 9999.");
                        sc.nextLine();
                        break;
                    }
                    System.out.println("¿" + anio + " es bisiesto? " + Fechas.esBisiesto(anio));

                    System.out.print("Ingresa dia (1-31): ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida.");
                        sc.nextLine();
                        break;
                    }
                    int dia = sc.nextInt();

                    System.out.print("Ingresa mes (1-12): ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida.");
                        sc.nextLine();
                        break;
                    }
                    int mes = sc.nextInt();

                    System.out.print("Ingresa anio: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida.");
                        sc.nextLine();
                        break;
                    }
                    int anioFecha = sc.nextInt();

                    LocalDate fechaBase;
                    try {
                        fechaBase = LocalDate.of(anioFecha, mes, dia);
                    } catch (DateTimeException e) {
                        System.out.println("Error: fecha invalida (verifica mes entre 1 y 12 y dia del mes).");
                        sc.nextLine();
                        break;
                    }

                    System.out.print("¿Cuantos meses deseas sumar? (puede ser negativo o positivo): ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Entrada invalida.");
                        sc.nextLine();
                        break;
                    }
                    int mesesSumar = sc.nextInt();
                    sc.nextLine();
                    LocalDate nuevaFecha = Fechas.sumarMeses(fechaBase, mesesSumar);
                    System.out.println("Fecha inicial: " + Fechas.formatear(fechaBase));
                    System.out.println("Nueva fecha: " + Fechas.formatear(nuevaFecha));
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
                    break;
            }
        } while (opcion != 5);

        sc.close();
    }
}


