package informe_3;



import java.util.Scanner;

// Clase principal con menú en consola que instancia las GUIs
public class Informe_3 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        System.out.println("=== Bienvenido Menú Principal Guia 3 ===");
        System.out.println("1. Impresora ");
        System.out.println("2. Robot ");
        System.out.println("3. Salir");
        
        do {
            System.out.print("\nElija una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();  // Limpiar buffer
            
            switch (opcion) {
                case 1:
                    System.out.println("Instanciando GUI de Impresora...");
                    Impresora objeto1 = new Impresora();
                    objeto1.setVisible(true);
                    break;
                case 2:
                    System.out.println("Instanciando GUI de Robot...");
                    Robot objeto2 = new Robot();
                    objeto2.setVisible(true);
                    break;
                case 3:
                    System.out.println("Saliendo del programa. ¡Gracias!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 3);
        
        scanner.close();
 }
} 