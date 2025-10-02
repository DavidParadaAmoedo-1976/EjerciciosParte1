import java.util.Scanner;

/**
 * Pregunta a un usuario por su nota numerica
 *
 * Traduce la nota numerica a su versión en texto.
 *
 *  0-5: Suspenso
 *  5: Suficiente
 *  6: Bien
 *  7-8: Notable
 *  9-10: Sobresaliente
 */
public class _3ScoreToText {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        scoreText();
    }

    private static void scoreText() {
        double score = doubleCorrecto("Introduce la nota: ",0,10);
        String notaEnTexto;
        if (score < 5){
            notaEnTexto = "Suspenso";
        }else if (score >=5 && score <6){
            notaEnTexto = "Suficiente";
        }else if (score >=6 && score <7){
            notaEnTexto = "Bien";
        }else if (score >=7 && score <9) {
            notaEnTexto = "Notable";
        }else{
            notaEnTexto = "Sobresaliente";
        }
        System.out.println("La nota de este alumno es " + notaEnTexto);
    }

    public static double doubleCorrecto(String dato, double minInclusive, double maxInclusive) {
        double num = 0;
        boolean datoOk = false;

        while (!datoOk) {
            System.out.println(dato);
            String input = sc.nextLine();
            try {
                num = Double.parseDouble(input);
                if (num >= minInclusive && num <= maxInclusive) {
                    datoOk = true;
                } else {
                    System.out.println("El valor debe estar entre " + minInclusive + " y " + maxInclusive);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Introduzca un número válido.");
            }
        }
        return num;
    }
}
