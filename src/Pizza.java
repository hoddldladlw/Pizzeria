public class Pizza {
    private String nombre;
    private String tamano;
    private double precio;
    public Pizza() {

    }
    public Pizza(String nombre, String tamano, double precio) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getTamano(){
        return tamano;
    }
    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public double getPrecio() {
        return precio;
    }
    public void setPrecio(Double precio){
        this.precio = precio;
    }
    public void mostrarInfo(){
        System.out.println("Pizza: " + nombre + "Tamano: " + tamano + " Precio:" + precio);
    }
}
