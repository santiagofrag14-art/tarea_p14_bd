import java.util.Scanner;

// Se encarga exclusivamente de solicitar y validar datos desde la consola
public class LectorConsola {
    private final Scanner teclado;

    public LectorConsola(Scanner teclado) {
        this.teclado = teclado;
    }

    // Pide un número entero y un texto al usuario y devuelve un Registro
    public Registro pedirRegistro() {
        int numero = leerEntero("Ingresa un número entero: ");

        // Limpia el salto de línea pendiente tras leer el entero
        teclado.nextLine();

        System.out.print("Ingresa un texto (String): ");
        String texto = teclado.nextLine();

        System.out.println("Ingresa una cantidad (int): ");
        int cantidad = teclado.nextInt();

        System.out.println("Ingresa una edad (int): ");
        int edad = teclado.nextInt();

        System.out.println("Ingresa unas cantidades (int): ");
        int cantidades = teclado.nextInt();

        return new Registro(numero, texto, cantidad, edad, cantidades);
    }

    // Metodo auxiliar privado para asegurar que el usuario escriba un entero válido
    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!teclado.hasNextInt()) {
            System.out.print("Entrada no válida. " + mensaje);
            teclado.next(); // Descarta lo que no sea entero
        }
        return teclado.nextInt();
    }
}