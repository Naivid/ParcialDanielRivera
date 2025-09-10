package ParcialDanielRivera;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ArchivoEspañol {
    public static void main(String[] args) {
      String texto = "En el año 2025, 15 científicos investigan juntos. ¡Hola! ¿Te gusta la ciencia? El cielo claro, las estrellas (★) brillan. 11 niños experimentan, 10.25 horas de laboratorio. Lista: microscopio, tubo, fórmula. El costo es $50.60. ¿Sabías que el código #1122 es especial? La vida es descubrimiento, @todos participan. El tiempo avanza, 12 días de estudio. ¡Innovación! El número especial es 505. ¿Qué harías con 32.10 pesos? La respuesta está en la lista: analizar, crear, descubrir. ¡Explora el mundo! 100 palabras, 12 enteros, 3 decimales, 2 listas.";
Pattern enteros = Pattern.compile("(?<!\\d[.,])\\b\\d+\\b(?![.,]\\d)");
Matcher encontrarEnteros = enteros.matcher(texto);

int i = 0;
while (encontrarEnteros.find()) {
    i++;
}
System.out.println("Cantidad de enteros: " + i);

Pattern decimales = Pattern.compile("\\d+[.,]\\d+");
Matcher encontrarDecimales = decimales.matcher(texto);    

int i2 = 0;
while (encontrarDecimales.find()) {
    i2++;
}
System.out.println("Cantidad de decimales: " + i2);


Pattern palabras = Pattern.compile("\\b\\w+\\b");
Matcher encontrarPalabras = palabras.matcher(texto);

int i3 = 0;
while (encontrarPalabras.find()) {
    i3++;
}
System.out.println("Cantidad de palabras: " + i3);

Pattern listas = Pattern.compile("(?i)lista:");
Matcher matcher = listas.matcher(texto);

int cantidadListas = 0;
while (matcher.find()) {
    cantidadListas++;
}
System.out.println("Cantidad de listas: " + cantidadListas);

    }
}
