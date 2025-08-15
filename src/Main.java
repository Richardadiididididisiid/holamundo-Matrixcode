//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println(" menu");
            System.out.println("1. Verificar si un número es par o impar");
            System.out.println("2. Verificar si un número es primo");
            System.out.println("3. Adivinar número del  (1-10)");
            System.out.println("4. Conversión de Celsius a Fahrenheit");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch(opcion) {
                case 1:
                    verificarParImpar(scanner);
                    break;
                case 2:
                    verificarPrimo(scanner);
                    break;
                case 3:
                    adivinarNumero(scanner);
                    break;
                case 4:
                    convertirCelsiusFahrenheit(scanner);
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while(opcion != 0);

        scanner.close();
    }

    public static void verificarParImpar(Scanner scanner) {
        System.out.print("1Ingrese un número entero: ");
        int numero = scanner.nextInt();

        if(numero % 2 == 0) {
            System.out.println(numero + " es un número par.");
        } else {
            System.out.println(numero + " es un número impar.");
        }
    }

    public static void verificarPrimo(Scanner scanner) {
        System.out.print("Ingrese un número entero positivo: ");
        int numero = scanner.nextInt();

        if(numero <= 1) {
            System.out.println(numero + " no es un número primo.");
            return;
        }

        boolean esPrimo = true;
        for(int i = 2; i <= Math.sqrt(numero); i++) {
            if(numero % i == 0) {
                esPrimo = false;
                break;
            }
        }

        if(esPrimo) {
            System.out.println(numero + " es un número primo.");
        } else {
            System.out.println(numero + " no es un número primo.");
        }
    }
    public static void adivinarNumero(Scanner scanner) {
        Random random = new Random();
        int numeroAleatorio = random.nextInt(10) + 1;
        int intentos = 0;
        int intentoUsuario;

        System.out.println("Adivina el número entre 1 y 10");

        do {
            System.out.print("Ingresa tu intento: ");
            intentoUsuario = scanner.nextInt();
            intentos++;

            if(intentoUsuario < numeroAleatorio) {
                System.out.println("El número es mayor.");
            } else if(intentoUsuario > numeroAleatorio) {
                System.out.println("El número es menor.");
            }
        } while(intentoUsuario != numeroAleatorio);

        System.out.println("¡Correcto! Adivinaste el número " + numeroAleatorio + " en " + intentos + " intentos.");
    }
    public static void convertirCelsiusFahrenheit(Scanner scanner) {
        System.out.print("Ingrese la temperatura en grados Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9/5) + 32;
        System.out.printf("%.2f°C equivalen a %.2f°F", celsius, fahrenheit);
    }
}
