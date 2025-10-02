import java.util.Scanner;

/**
 * Pediremos al usuario 2 numeros cualesquiera
 * Después le pediremos un simbolo de operación (+, -, *, =)
 * realizaremos la operacion y mostraremos el resultado
 */

public class _7Calculator {
    private static final Scanner sc = new Scanner(System.in);


    public static void main(String[] args) {
        calculator1();
        calculator2();
        calculator3();
    }

    public static void calculator1() {
        double number1 = doubleCorrecto("Introduce el primer número: ", -Double.MAX_VALUE, Double.MAX_VALUE);
        double number2 = doubleCorrecto("Introduce el segundo número: ", -Double.MAX_VALUE, Double.MAX_VALUE);
        String operator = operadorCorrecto();
        double result = 0;
        boolean error = false;

        switch (operator) {
            case "/":
                if (number2 == 0) {
                    System.out.println(" !!! ERROR !!!, No podemos dividir por 0");
                    error = true;
                } else {
                    result = number1 / number2;
                }
                break;

            case "*":
                result = number1 * number2;
                break;

            case "-":
                result = number1 - number2;
                break;

            case "+":
                result = number1 + number2;
                break;
        }
        if (!error) {
            System.out.println("El resultado de " + number1 + " " + operator + " " + number2 + " es igual a " + result + ".");
        }
    }

    public static void calculator2() {
        double number1 = doubleCorrecto("Introduce el primer número: ", -Double.MAX_VALUE, Double.MAX_VALUE);
        double number2 = doubleCorrecto("Introduce el segundo número: ", -Double.MAX_VALUE, Double.MAX_VALUE);
        String operator = operadorCorrecto();
        double result = 0;
        boolean error = false;
            if (operator.equals("/")) {
            if (number2 == 0) {
                System.out.println(" !!! ERROR !!!, No podemos dividir por 0");
                error = true;
            } else {
                result = number1 / number2;
            }
        }

        if (operator.equals("*")) {
            result = number1 * number2;
        }

        if (operator.equals("-")) {
            result = number1 - number2;
        }

        if (operator.equals("+")) {
            result = number1 + number2;
        }
        if (!error) {
            System.out.println("El resultado de " + number1 + " " + operator + " " + number2 + " es igual a " + result + ".");
        }
    }

    public static void calculator3() {
        double number1 = doubleCorrecto("Introduce el primer número: ", -Double.MAX_VALUE, Double.MAX_VALUE);
        String operator = operadorCorrecto();
        double number2 = doubleCorrecto("Introduce el segundo número: ", -Double.MAX_VALUE, Double.MAX_VALUE);

        double result = 0;
        switch (operator) {
            case "/" -> result = calculatorDiv(number1, number2);
            case "*" -> result = calculatorProduct(number1, number2);
            case "-" -> result = calculatorSubtract(number1, number2);
            case "+" -> result = calculatorPlus(number1, number2);
            case "=" ->
        }
        System.out.println("El resultado de " + number1 + " " + operator + " " + number2 + " es igual a " + result + ".");
    }

    private static double calculatorPlus(double number1, double number2) {
        return number1 + number2;
    }

    private static double calculatorSubtract(double number1, double number2) {
        return number1 - number2;
    }

    public static double calculatorProduct(double number1, double number2) {
        return number1 * number2;
    }

    private static double calculatorDiv(double number1, double number2) {

        if (number2 == 0) {
            System.out.println(" !!! ERROR !!!, No podemos dividir por 0");
            System.exit(1);
        }
        return number1 / number2;
    }



    public static double doubleCorrecto(String dato, double minInclusive, double maxInclusive) {
        double num = 0;
        boolean datoOk = false;

        while (!datoOk) {
            System.out.print(dato);
            String input = sc.nextLine();
            try {
                num = Double.parseDouble(input);
                if (num >= minInclusive && num <= maxInclusive) {
                    datoOk = true;
                } else {
                    System.out.print("El valor debe estar entre " + minInclusive + " y " + maxInclusive);
                }
            } catch (NumberFormatException e) {
                System.out.print("Error: Introduzca un número válido.");
            }
        }
        return num;
    }

    public static String operadorCorrecto() {
        String operator = "";
        boolean datoOk = false;
        while (!datoOk) {
            System.out.print("Introduzca el operador: ");
            operator = sc.nextLine().trim();
            try {
//              if (operator.length() == 1 && operator.matches("[=/*+--]")) -> Funciona
                if (operator.length() == 1 && operator.matches("[=/*+\\-]"))
                {
                    datoOk = true;
                } else {
                    System.out.println("Operador incorrecto, introduce el  operador ( = ), ( / ), ( * ), ( - ) o ( + ):  ");
                }
            } catch (Exception e) {
                System.out.println("Error al leer el operador. Inténtelo nuevamente.");
            }
        }
        return operator;

    }
}
