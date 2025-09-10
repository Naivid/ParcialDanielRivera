package ParcialDanielRivera;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ArchivoItaliano {
    public static void main(String[] args) {
      String texto = "Ciao! Nel 2025, 14 scienziati studiano insieme. Lista: microscopio, tubo, formula. Il prezzo è €45,90. Le stelle (★) brillano sopra il laboratorio. 8 gatti analizzano, 7 cani scoprono. Il codice #5566 è speciale. 11 giorni di studio, 7 di riposo. @tutti studiano. Il numero magico è 525. Cosa faresti con 29,80€? La risposta è nella lista: analizzare, creare, scoprire. Esplora il mondo! 100 parole, 11 interi, 3 decimali, 2 listas.";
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
