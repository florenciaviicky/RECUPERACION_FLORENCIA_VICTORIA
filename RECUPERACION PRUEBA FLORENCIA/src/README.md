FLORENCIA VICTORIA
30/11/2026
FUNDAMENTOS DE PROGRAMACION 
RECUPERACION PRUEBA

-----------------------------------------------------------------------------------------------------------------------------
PREGUNTAS 


1. ¿Qué es un paquete (package) en Java y por qué los programadores agrupan sus clases enpaquetes? Menciona tres razones.

   Un paquete en Java es un mecanismo para agrupar clases e interfaces relacionadas dentro de un mismo espacio de nombres y estructura de carpetas. Los desarrolladores los usan para ordenar mejor el código, evitar choques de nombres entre clases que se llaman igual en distintos módulos y controlar el acceso o visibilidad entre clases.

2. ¿Cuál es la diferencia entre una biblioteca estándar (API de Java) y un paquete propio? Da unejemplo de cada uno tomado del código base.

   La biblioteca estándar es el conjunto de clases y utilidades ya construidas que vienen incluidas con el lenguaje Java para resolver tareas comunes como cadenas, matemáticas, arreglos o fechas. Un paquete propio, en cambio, es creado por nosotros para organizar nuestras propias clases, como ocurre en el proyecto con bibliotecas (Matematicas, Texto, Estadistica y Fechas).

3. ¿Por qué Math y String no necesitan import, pero Arrays, Random y LocalDate sí lonecesitan?

   Las clases Math y String pertenecen al paquete java.lang, el cual Java importa de forma automática en todos los programas sin necesidad de escribir una sentencia import. En cambio, Arrays y Random están en java.util, y LocalDate está en java.time, por lo que debemos importarlos explícitamente para usarlos.

4. ¿Qué significa que un método sea public static? ¿Por qué podemos escribir Matematicas.sumar(2, 3) sin crear nada antes?

   Que un método sea public significa que puede llamarse desde otras clases y paquetes, y que sea static indica que pertenece directamente a la clase y no a un objeto en particular. Por eso podemos invocar Matematicas.sumar(2, 3) directamente usando el nombre de la clase, sin crear una instancia previa con new.


-------------------------------------------------------------------------------------------------------------------------------------

TABLA DE METODOS NUEVOS 

 ![alt text](image.png)


------------------------------------------------------------------------------------------------------------------------------------

ENLACES CONSULTADOS 


Packages tutorial (Oracle): https://docs.oracle.com/javase/tutorial/java/package/index.html

Using Package Members (Oracle): https://docs.oracle.com/javase/tutorial/java/package/packages.html

Java Packages (W3Schools): https://www.w3schools.com/java/java_packages.asp

Dev.java Packages: https://dev.java/learn/packages/

Javadoc java.lang.Math (JDK 21): https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html

Javadoc java.lang.String (JDK 21): https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html

Javadoc java.util.Arrays (JDK 21): https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html

Javadoc java.time.LocalDate (JDK 21): https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html

-----------------------------------------------------------------------------------------------------------------------------------

CAPTURAS DE PANTALLA DE EJECUCION 

![alt text](image-1.png)

![alt text](image-2.png)

![alt text](image-3.png)

![alt text](image-4.png)