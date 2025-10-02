import java.util.Scanner;


/**
 * Pregunta al usuario por su edad, si es mayor que 18 muestra
 * un mensaje indicando que es mayor de edad si no que es menor de edad
 */
public class _2IsAdult {

    public static void main(String[] args) {
        checkIfAdult();
    }

    private static final Scanner sc = new Scanner(System.in);

    public static void checkIfAdult(){
        int age = enteroCorrecto("Introduce la edad: ",0,150);
        if (age < 18){
            System.out.println("Es menor de edad.");
        }else{
            System.out.println("Es mayor de edad.");
        }
    }

    public static int enteroCorrecto(String dato, int minInclusive, int maxInclusive) {
        int age = 0;
        boolean datoOk = false;

        while (!datoOk) {
            System.out.println(dato);
            String input = sc.nextLine();
            try {
                age = Integer.parseInt(input);
                if (age >= minInclusive && age <= maxInclusive) {
                    datoOk = true;
                } else {
                    System.out.println("El valor debe estar entre " + minInclusive + " y " + maxInclusive);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Introduzca un número válido.");
            }
        }
        return age;
    }
}
