import java.util.ArrayList;

public class Pedido {
    private String nombreCliente;
    private ArrayList<Pizza> pizzas;

    public Pedido(String nombreCliente) {
        this.nombreCliente = nombreCliente;
        this.pizzas = new ArrayList<>();
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    public void agregarPizza(Pizza pizza){
        pizzas.add(pizza);
    }
    public void mostrarPedido(){
        System.out.println("Nombre cliente: " + nombreCliente);
        for(int i = 0; i< pizzas.size(); i++ ){
            pizzas.get(i).mostrarInfo();
        }
    }

}
