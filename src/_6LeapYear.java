import java.util.Scanner;

/**
 * Dado un año calcular si es bisiesto o no.
 * Se sabe si el año es bisiesto si el número es divisible entre 4, no es divisible entre 100 salvo si es divisible entre 400
 */

public class _6LeapYear {
    public static void main(String[] args) {
        leapYear();
    }
    private static final Scanner sc = new Scanner(System.in);
    private static void leapYear() {
        boolean leap;
        int year = enteroCorrecto("Introduce el año para comprobar si es bisiesto: ",0,Integer.MAX_VALUE);

        leap = year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
        String result = leap ? "si" : "no";
        System.out.println("El año " + year +" " + result + " es Bisiesto.");
    }

    public static int enteroCorrecto(String dato, int minInclusive, int maxInclusive) {
        int num = 0;
        boolean datoOk = false;

        while (!datoOk) {
            System.out.println(dato);
            String input = sc.nextLine();
            try {
                num = Integer.parseInt(input);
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
