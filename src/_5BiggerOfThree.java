import java.util.Scanner;

/**
 *
 * Pedimos al usuario 3 numeros enteros
 * los mostramos en orden de mayor a menor
 */
public class _5BiggerOfThree {
    public static void main(String[] args) {
        biggerOfThree();
        biggerOfThree2();
    }
    private static final Scanner sc = new Scanner(System.in);



    private static void biggerOfThree() {

        int number1 = enteroCorrecto("Introduce el primer número entero: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        int number2 = enteroCorrecto("Introduce el segundo número entero: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        int number3 = enteroCorrecto("Introduce el tercer número entero: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.println();

        if (number1 > number2 && number1 > number3){
            System.out.print(number1);
            if (number2 > number3) {
                System.out.print(", " + number2);
                System.out.print(", " + number3);
            }else{
                System.out.print(", " + number3);
                System.out.print(", " + number2);
            }
        }else if (number2 > number1 && number2 > number3) {
            System.out.print(number2);
            if (number1 > number3) {
                System.out.print(", " + number1);
                System.out.print(", " + number3);
            } else {
                System.out.print(", " + number3);
                System.out.print(", " + number1);
            }
        }else {
            System.out.print(number3);
            if (number1 > number2) {
                System.out.print(", " + number1);
                System.out.print(", " + number2);
            } else {
                System.out.print(", " + number2);
                System.out.print(", " + number1);
            }
        }
    }

    private static void biggerOfThree2() {
        System.out.println();
        int number1 = enteroCorrecto("Introduce el primer número entero: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.println("Número 1 es: " + number1);
        int number2 = enteroCorrecto("Introduce el segundo número entero: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.println("Número 2 es: " + number2);
        int number3 = enteroCorrecto("Introduce el tercer número entero: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.println("Número 3 es: " + number3);
        int aux;

        if (number1 < number2){
            aux = number1;
            number1 = number2;
            number2 = aux;
        }
        if (number1 < number3){
            aux = number1;
            number1 = number3;
            number3 = aux;
        }
        if (number2 < number3){
            aux = number2;
            number2 = number3;
            number3 = aux;
        }
        System.out.println();
        System.out.println("Los números ordenados de mayor a menor son: " + number1 + ", " + number2 + ", " + number3 + ".");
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
