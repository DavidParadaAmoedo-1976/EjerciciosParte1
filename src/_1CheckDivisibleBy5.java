import java.util.Scanner;

/**
 * Muestra si o no si el numero declarado es divisible entre 5
 */
public class _1CheckDivisibleBy5 {


    public static void main(String[] args) {
        _1CheckDivisibleBy5 obj = new _1CheckDivisibleBy5();
        obj.checkDivisible();
        obj.checkDivisibleUserInput();
        obj.checkDivisibleNotNegative();
    }


    //Primero hacemos el codigo sin que exista interaccion con el usuario

    public void checkDivisible(){
        //Declaro la variable que voy a usar para almacenar el número
        int numberToCheck = 30;

        //Compruebo si el número es divisible entre 5 (usando el módulo)
        if(numberToCheck % 5 == 0) {
            System.out.println("El número " + numberToCheck + " es divisible");
        }else{
            System.out.println("El número " + numberToCheck + " no es divisible");
        }
    }

    //Ahora le pedimos al usuario que introduzca el número por teclado
    public void checkDivisibleUserInput(){
        //Declaro el número, pero no le asigno un valor, porque lo hará después el usuario
        int numberToCheck;

        //Este cacho de código servirá para solicitar al usuario que introduzca un número y lo almacenamos en la variable
        //que hemos declarado

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número para calcular");
        numberToCheck = sc.nextInt();

        //Compruebo si el número es divisible entre 5 (usando el módulo)
        if(numberToCheck % 5 == 0) {
            System.out.println("El número " + numberToCheck + " es divisible");
        }else{
            System.out.println("El número " + numberToCheck + " no es divisible");
        }
    }

    //Finalmente, y para practicar vamos a hacer el que no se permita el número en negativo
    public void checkDivisibleNotNegative(){
        //Declaro el número, pero no le asigno un valor, porque lo hará después el usuario
        int numberToCheck;

        //Este cacho de código servirá para solicitar al usuario que introduzca un número y lo almacenamos en la variable
        //que hemos declarado

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número para calcular");
        numberToCheck = sc.nextInt();


        //Primero compruebo si el numero es negativo, si lo es muestro el mensaje de error, si no hago la operación
        if(numberToCheck < 0){
            System.out.println("El numero no puede ser negativo");
        }else{
            //Compruebo si el número es divisible entre 5 (usando el módulo)
            if(numberToCheck % 5 == 0) {
                System.out.println("El número " + numberToCheck + " es divisible");
            }else{
                System.out.println("El número " + numberToCheck + " no es divisible");
            }
        }
    }
}
