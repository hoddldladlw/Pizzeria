import java.util.Scanner;

public class Aplicacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese nombre el Cliente:");
        String nombre = scanner.nextLine();
        Pedido pedido =new Pedido (nombre);

        int opcion;

        do{
            System.out.println("\n ---Menú---");
            System.out.println("1. Agregar Pizza");
            System.out.println("2. Mostrar pedido");
            System.out.println("3. Ver total");
            System.out.println("4. Salir");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion){
                case 1:
                    System.out.println("Nombre Pizza: ");
                    String nombrePizza = scanner.nextLine();
                    System.out.println("Tamaño:");
                    String tamanoPizza = scanner.nextLine();
                    System.out.println("Precio: ");
                    double preciopizza = Double.parseDouble(scanner.nextLine());
                    Pizza pizza = new Pizza(nombrePizza, tamanoPizza, preciopizza);
                    pedido.agregarPizza(pizza);
                    System.out.println("Pizza Agregado!");
                    break;
                case 2:
                    pedido.mostrarPedido();
                    break;
                case 3:
                    break;
            }
        }
    }
}
