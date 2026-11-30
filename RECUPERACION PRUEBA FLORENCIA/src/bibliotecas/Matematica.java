package bibliotecas;

public class Matematica {

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    public static double raiz(double numero) {
        return Math.sqrt(numero);
    }

    // Nuevo método 1: Determina si un número entero es par utilizando el operador módulo (%).
    public static boolean esPar(int n) {
        return n % 2 == 0;
    }

    // Nuevo método 2: Redondea un número decimal al entero más cercano.
    // Usa Math.round. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
    public static long redondear(double n) {
        return Math.round(n);
    }
}

