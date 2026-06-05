import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Metodos m = new Metodos();
        int opcion = 0;
        ArrayList<Producto> productos = new ArrayList<>();
        do {

            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar todos los productos");
            System.out.println("3. Buscar producto por nombre");
            System.out.println("4. Mostrar producto por categoria");
            System.out.println("5. Mostrar el producto mas caro");
            System.out.println("6. Mostrar valor total del inventario");
            System.out.println("7. Para salir");
            System.out.println("Ingrese la opcion");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    m.agregarProducto(productos);
                    break;
                case 2:
                    m.mostrarProductos(productos);
                    break;
                case 3:
                    m.buscarProducto(productos);
                    break;
                case 4:
                    m.mostrarProductoCategoria(productos);
                    break;
                case 5:
                    m.mostrarMasCaro(productos);
                    break;
                case 6:
                    m.totalInventario(productos);
                    break;
                case 7:
                    System.out.println("Saliendo....");
                    break;

                default:
                    System.out.println("Opcion no valida intente de nuevo");
                    break;
            }

        } while (opcion != 7);
    }
}
