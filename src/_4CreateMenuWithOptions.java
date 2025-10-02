import java.util.Scanner;

/**
 * Crea un menu en el que se tengan 4 opciones y muestren los siguiente mensajes
 * 1. U SHALL NOT PASS
 * 2. I M UR FATHER
 * 3. Cowabunga
 * 4. Shayonara Baby!!!
 * <p>
 * Puedes usar la sentencia String s = getUserInput("Seleciona una opcion:");
 * para pedirle al usuario que introduzca una opcion por teclado.
 *
 *
 */
public class _4CreateMenuWithOptions {


    public static void main(String[] args) {
        _4CreateMenuWithOptions obj = new _4CreateMenuWithOptions();
        obj.menuWithoutUser();
        obj.menuWithUser();
        obj.menuWithUserCheckingInput();
        obj.createMenuWithOptions();
    }

    //Primero creamos el menu sin input del usuario
    public void menuWithoutUser() {
        enum MovieSentences {
            LORD_OF_THE_RINGS, STAR_WARS, NINJA_TURTLES, TERMINATOR
        }

        MovieSentences movSentence = MovieSentences.LORD_OF_THE_RINGS;

        switch (movSentence) {
            case LORD_OF_THE_RINGS:
                System.out.println("U shall not pass");
                break;
            case STAR_WARS:
                System.out.println("I m ur father");
                break;
            case NINJA_TURTLES:
                System.out.println("Cowabunga");
                break;
            case TERMINATOR:
                System.out.println("Shayonara Baby!!");
                break;
        }
    }


    public void menuWithUser() {
        enum MovieSentences {
            LORD_OF_THE_RINGS, STAR_WARS, NINJA_TURTLES, TERMINATOR
        }

        MovieSentences movSentence = MovieSentences.LORD_OF_THE_RINGS;

        int userInput;

        //Le muestro el menu al usuario para que sepa cual escoger
        System.out.println("Escoge una de las opciones siguientes\n" +
                "\t1. U SHALL NOT PASS\n" +
                "\t2. I M UR FATHER\n" +
                "\t3. Cowabunga\n" +
                "\t4. Shayonara Baby!!!");

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número para calcular");
        userInput = sc.nextInt();

        //Al usar un número para saber la opcion del enumerado tenemos que usar esa sintaxis rara, de la que hablaremos en clase
        switch (MovieSentences.values()[userInput]) {
            case LORD_OF_THE_RINGS:
                System.out.println("U shall not pass");
                break;
            case STAR_WARS:
                System.out.println("I m ur father");
                break;
            case NINJA_TURTLES:
                System.out.println("Cowabunga");
                break;
            case TERMINATOR:
                System.out.println("Shayonara Baby!!");
                break;
        }
    }

    public void menuWithUserCheckingInput() {
        enum MovieSentences {
            LORD_OF_THE_RINGS, STAR_WARS, NINJA_TURTLES, TERMINATOR
        }

        MovieSentences movSentence = MovieSentences.LORD_OF_THE_RINGS;

        int userInput;

        //Le muestro el menu al usuario para que sepa cual escoger
        System.out.println("Escoge una de las opciones siguientes\n" +
                "\t1. U SHALL NOT PASS\n" +
                "\t2. I M UR FATHER\n" +
                "\t3. Cowabunga\n" +
                "\t4. Shayonara Baby!!!");

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número para calcular");
        userInput = sc.nextInt();
        //Le restamos 1 porque el usuario introduce un número entre 1 y 4, pero el código empieza en 0, por lo que
        //tenemos que ajustar la entrada del usuario a los valores del código
        userInput = userInput - 1;

        //Esto lo vamos a llamar una precondición es un cacho de código que nos permite saber si
        //podemos ejecutar el siguiente código. La palabra return la veremos en más detalle en el siguiente bloque de contenido
        if (userInput < 0 || userInput > 4) {
            System.out.println("Se ha introducido una acción invalida");
            return;
        }

        //Al usar un número para saber la opción del enumerado tenemos que usar esa sintaxis rara, de la que hablaremos en clase
        switch (MovieSentences.values()[userInput]) {
            case LORD_OF_THE_RINGS:
                System.out.println("U shall not pass");
                break;
            case STAR_WARS:
                System.out.println("I m ur father");
                break;
            case NINJA_TURTLES:
                System.out.println("Cowabunga");
                break;
            case TERMINATOR:
                System.out.println("Shayonara Baby!!");
                break;
        }
    }

    private void createMenuWithOptions() {
        menuOptions();
        int numberMenu;
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número para realizar la selección del mensaje a mostrar: ");
        numberMenu = sc.nextInt();
        switch (numberMenu) {
            case 1 -> System.out.println("U SHALL NOT PASS");
            case 2 -> System.out.println("I M UR FATHER");
            case 3 -> System.out.println("Cowabunga");
            case 4 -> System.out.println("Shayonara Baby!!!");
            default -> System.out.println("Opción incorrecta");
        }
    }

    private void menuOptions(){
        System.out.println("\n\t _________________________________________________\n");
        System.out.println("\t Películas");
        System.out.println("1. Lord of the Rings");
        System.out.println("2. Star wars");
        System.out.println("3. Ninja Turtles");
        System.out.println("4. Terminator");
        System.out.println("0. Salir del programa");
        System.out.println("\n");
    }
}
