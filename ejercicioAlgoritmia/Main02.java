package ejercicioAlgoritmia;
import java.util.Scanner; 

import java.util.Stack;
public class Main02 {
    public static void main(String[] args) {
        Stack<String> camion = new Stack<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Ingrese el nombre del pack, tambien puede eliminar el ultimo pack agregado o salir para terminar:\n ");
            String input = sc.nextLine();

            if (input.equals("salir")) {
                break; 
            } else if (input.equals("eliminar")) {
                // ESTO ES O(1)
                if (!camion.isEmpty()) {
                    camion.pop(); 
                    System.out.println("Última carga deshecha.");
                } else {
                    System.out.println("No hay nada para eliminar.");
                }
            } else {
                // Si no es salir ni eliminar, es un paquete nuevo
                camion.push(input);
            }

        }
        sc.close();
        System.out.println("Contenido del camión:");
        for (String pack : camion) {
            System.out.println("- " + pack);
        }
    }


}
