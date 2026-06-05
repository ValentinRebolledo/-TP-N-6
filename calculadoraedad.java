import java.util.Scanner;
public class calculadoraedad {
    public void abrirejecicio1(){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese su nombre:");
        String nom = sc.nextLine();
        System.out.println("Ingrese su año de nacimiento: ");
        int añona = sc.nextInt();
        int añoac = 2026;
        int edad = añoac - añona;
        System.out.println("hola " + nom + ", este año cumples " + edad + " años.");
        main m = new main();
        m.abrirmenu();
    }
}