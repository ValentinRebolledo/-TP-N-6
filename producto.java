public class producto {
    private String nombre;
    private int cantidad;
    public producto(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }
    public void agregarstock(int monto) {
        this.cantidad += monto;
    }
    public void mostrarinfo() {
        System.out.println("Producto: " + nombre);
        System.out.println("Cantidad: " + cantidad);
    }
}