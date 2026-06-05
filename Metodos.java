import java.util.ArrayList;
import java.util.Scanner;

public class Metodos {
    Scanner sc = new Scanner(System.in);
    ArrayList<Producto> productos = new ArrayList<>();

    public void agregarProducto(ArrayList<Producto> lista) {
        System.out.println("Ingrese el nombre de el producto");
        String nombre = sc.next();
        System.out.println("Ingrese el precio de el producto");
        int precio = sc.nextInt();
        System.out.println("Ingrese la cantidad de el producto");
        int cantidad = sc.nextInt();
        System.out.println("Ingrese la categoria de el producto");
        String categoria = sc.next();

        lista.add(new Producto(nombre, precio, cantidad, categoria));
        System.out.println("Producto agregado exitosamente ");
    }

    public void mostrarProductos (ArrayList <Producto> lista){
         if(lista.isEmpty()){
            System.out.println("No hay productos registrados ");
            return;
        }
        for (Producto producto : lista) {
            producto.mostrarInfo();
        }
    }
    public void buscarProducto(ArrayList<Producto> lista){
         if(lista.isEmpty()){
            System.out.println("No hay productos registrados ");
            return;
        }
        System.out.println("Ingrese el nombre de el producto a buscar");
        String nombre = sc.next();
        boolean encontrado = false;

        for (Producto producto : lista) {
            if(producto.getNombre().equalsIgnoreCase(nombre)){
                System.out.println("Producto encontrado ");
                producto.mostrarInfo();
                encontrado = true;
            }
        }
        if(!encontrado){
                System.out.println("Producto no encontrado");
            }

    }
public void mostrarProductoCategoria(ArrayList<Producto> lista){
     if(lista.isEmpty()){
            System.out.println("No hay productos registrados ");
            return;
        }
        boolean encontrado = false;
    String categoria;
    System.out.println("Ingrese la categoria a buscar");
    categoria = sc.next();
        for (Producto producto : lista) {
            if(producto.getCategoria().equalsIgnoreCase(categoria)){
                producto.mostrarInfo();
                encontrado = true;
            }
        }
        if(!encontrado){
            System.out.println("No existen productos con esa categoria");
        }
    }

    public void mostrarMasCaro(ArrayList<Producto> lista){
        if(lista.isEmpty()){
            System.out.println("No hay productos registrados ");
            return;
        }
        Producto caro = lista.get(0);
        for (Producto producto : lista) {
            if(producto.getPrecio()> caro.getPrecio()){
                caro = producto;
            }
                         
        }
        caro.mostrarInfo();
    }

    public void totalInventario(ArrayList<Producto> lista){
         if(lista.isEmpty()){
            System.out.println("No hay productos registrados ");
            return;
        }
        float total = 0;    
        for (Producto producto : lista) {
            total += producto.valorTotal();
        }
        System.out.println("Valor total de el inventario " + total);
    }

}
