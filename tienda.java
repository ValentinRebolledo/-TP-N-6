import java.util.Scanner;
public class tienda{
    public void abrirTienda(){
        Scanner sc = new Scanner(System.in);
        boolean wh = true;
        System.out.println("nombre del producto");
        String nombre = sc.nextLine();
        System.out.println("cantidad del producto");
        int cantidad = sc.nextInt();
        producto prod = new producto(nombre, cantidad);
        while(wh){
            System.out.println("1. Agregar stock");
            System.out.println("2. Mostrar información del producto");
            System.out.println("3. Salir");
            int me = sc.nextInt();
            switch(me){
                case 1:
                    System.out.println("Cantidad a agregar");
                    int monto = sc.nextInt();
                    prod.agregarstock(monto);
                    break;
                case 2:
                    prod.mostrarinfo();
                    break;
                case 3:
                    wh = false;
                    main m = new main();
                    m.abrirmenu();
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}