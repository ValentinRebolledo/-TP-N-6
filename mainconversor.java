import java.util.Scanner;
public class mainconversor {
 public void abrirconversor(){
    Scanner sc = new Scanner(System.in);
    System.out.println("monto a convertir:");
    double monto = sc.nextDouble();
    conversor c = new conversor();
    c.convertirDolares(monto);
    System.out.println("El resultado es: " + c.convertirDolares(monto) + " dólares.");
    main m = new main();
    m.abrirmenu();
 }   
}