package pruebaInicial;

import java.util.Scanner;

public class ejercicio01 {
    public static void main(String[] args) {
        
        // Iniciamos entrada de datos
        Scanner scanner = new Scanner(System.in);

        int nrows = 0; // Variable para almacenar la altura

        // Instrucciones al usuario
        System.out.println("INSTRUCCIÓN: Introduce el número de columnas del triángulo.");

        // Bucle para recoger el número de filas
        while(nrows <= 0) {
            if(scanner.hasNextInt()) { // Si es un entero
                nrows = scanner.nextInt(); // Asignamos el balor
                if(nrows<=0) { // Si es menor que 0 error, necesitamos una altura
                    System.out.println("ERROR: La altura tiene que ser un número entero mayor que cero.");
                } else { // Si es mayor que 0 salimos del bucle
                    break;
                }
            } else { // Si no es un número entero, error
                System.out.println("ERROR: No has introducido un número entero.");
            }
            // Volvemos a dar la instrucción al usuario
            System.out.println("INSTRUCCIÓN: Introduce el número de columnas del triángulo."); 
            // Limpiamos Buffer
            scanner.nextLine();
        }

        String simbol = "";

        // Bucle para recoger el símbolo a reproducir
        while(simbol == "") {
            System.out.println("INSTRUCCIÓN: Introduce algún caracter."); // Instrucción al usuario
            if(scanner.hasNext()) { // Si hay nueva entrada
                simbol = scanner.nextLine(); // Registramos la entrada
                if(simbol == "") { // Si es vacío, erro
                    System.out.println("ERROR: tienes que introducir algún caracter.");
                }
            }
        }

        // Llamamos a la función con los parámetros
        leftTriangle(nrows, simbol);
        
        // Cerramos entrada de datos
        scanner.close();

    }

    public static void leftTriangle(int nrows, String simbol) {
        System.out.println("------------ Triangulo de " +  nrows + " filas -------------");
        // Bucle por cada fila
        for (int r = 1; r <= nrows; r++) {
            // Bucle número de colunmnas igual a la fila que estamos.
            for (int c = 1; c <= r; c++) {
                System.out.print(simbol);
            }
            System.out.print("\n");
        }
    }
}
