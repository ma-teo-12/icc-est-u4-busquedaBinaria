import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese cantidad de Personas del listado: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // 

        Persona[] personas = new Persona[cantidad];

        // Captura de datos
        for (int i = 0; i < cantidad; i++) {
            System.out.println("Ingrese Persona:");
            System.out.print("    Nombre: ");
            String nombre = scanner.nextLine();
            
            int edad = -1;
            while (edad < 0) {
                System.out.print("    Edad: ");
                edad = scanner.nextInt();
                scanner.nextLine(); // 
                if (edad < 0) {
                    System.out.println("    [Error]: La edad no puede ser negativa.");
                }
            }
            personas[i] = new Persona(nombre, edad);
        }


        Busqueda.ordenarPorEdad(personas);

        System.out.print("\nEdad de la persona a buscar: ");
        int edadBuscada = scanner.nextInt();
        System.out.println();

        Busqueda.ejecutarBinaria(personas, edadBuscada);
    }
}
