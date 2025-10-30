package pruebaInicial;
import java.util.Scanner;

public class ejercicio02 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        String fullName = "";
        String birthDate = "";
        String[] fullNameSplit = new String[0];

        while (fullName == "") {
            System.out.println("INSTRUCCIÓN: Introduce el nombre y los apellidos");
            if(scanner.hasNextLine()) {
                fullName = scanner.nextLine().trim();
                if(fullName != "") {
                    fullNameSplit = new String[0];
                    fullNameSplit = fullName.split(" ");
                    if(fullNameSplit.length <= 2) {
                        System.out.println("ERROR: Debes introducir un nombre y apellido como mínimo.");
                    } else {
                        break;
                    }
                } else {
                    System.out.println("ERROR: Nombre vacio, debes introducir un nombre y apellidos.");
                }
            }
            scanner.nextLine();
        }
        
        System.out.println(fullNameSplit[0].toUpperCase().charAt(0) + fullNameSplit[1].toUpperCase().charAt(0));

    }
}
