import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Carro carrito = new Carro();

        int opcion;

        do {
            System.out.println("=== Menu ===");
            System.out.println("1. Encender carro");
            System.out.println("2. Apagar carro");
            System.out.println("3. Marcha adelante");
            System.out.println("4. Marcha atrás");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    carrito.encender();
                    break;

                case 2:
                    carrito.apagar();
                    break;

                case 3:
                    carrito.marchaAdelante();
                    break;

                case 4:
                    carrito.marchaAtras();
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
            }

        } while (opcion != 0);
    }
}
