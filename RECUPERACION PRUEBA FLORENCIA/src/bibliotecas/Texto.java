package bibliotecas;

public class Texto {

    public static String mayusculas(String texto) {
        return texto.toUpperCase();
    }

    public static String minusculas(String texto) {
        return texto.toLowerCase();
    }

    public static int contarCaracteres(String texto) {
        return texto.length();
    }

    public static String invertir(String texto) {
        return new StringBuilder(texto).reverse().toString();
    }

    // Nuevo método 1: Cuenta cuántas vocales (a, e, i, o, u) tiene un texto sin distinguir mayúsculas o minúsculas.
    public static int contarVocales(String texto) {
        int contador = 0;
        String minuscula = texto.toLowerCase();
        for (int i = 0; i < minuscula.length(); i++) {
            char c = minuscula.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }
        return contador;
    }

    // Nuevo método 2: Quita espacios sobrantes en los extremos y reemplaza un subtexto por otro nuevo.
    // Usa String.trim y String.replace. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    public static String reemplazarTexto(String texto, String anterior, String nuevo) {
        return texto.trim().replace(anterior, nuevo);
    }
}

