public class Main {
    public static void main(String[] args) {
        Pizza p1 = new Pizza("pp", "m", 1000);
        Pizza p2 = new Pizza("Napolitana", "Familiar",10000);
        Pizza p3 = new Pizza("Vegetariana", "Individual",3000);

        Pedido pedido1 = new Pedido ("Roberto");

        pedido1.agregarPizza(p1);
        pedido1.agregarPizza(p2);

        pedido1.mostrarPedido();
        System.out.println("Total a pagar");




    }

}