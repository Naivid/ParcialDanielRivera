package ParcialDanielRivera;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ArchivoFrances {
    public static void main(String[] args) {
      String texto = "Bonjour! En 2025, 13 scientifiques explorent ensemble. Liste: microscope, tube, formule. Le prix est de 48,30€. Les étoiles (★) brillent la nuit. 9 chats analysent, 8 chiens découvrent. Le code #3344 est unique. 12 jours d'étude, 6 jours de repos. @tous explorent. Le numéro magique est 515. Que feriez-vous avec 35,80€? La réponse est dans la liste: analyser, créer, découvrir. Explorez le monde! 100 mots, 12 entiers, 3 décimaux, 2 listas.";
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
