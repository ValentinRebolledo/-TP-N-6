import java.util.Scanner;
public class cajeromain {
    public void abrircajero(){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese el nombre del titular:");
        String nom = sc.nextLine();
        System.out.println("ingrese el saldo inicial:");
        double saldo = sc.nextDouble();
        sistemacajero cuenta1 = new sistemacajero(nom, saldo);
        boolean wh = true;
        while(wh){
            System.out.println("Seleccione una opción:");
            System.out.println("1. Mostrar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");
            int opcion = sc.nextInt();
            switch(opcion){
                case 1:
                    cuenta1.mostrarsaldo();
                    break;
                case 2:
                    System.out.println("Ingrese el monto a depositar:");
                    double montodep = sc.nextDouble();
                    cuenta1.depositar(montodep);
                    break;
                case 3:
                    System.out.println("Ingrese el monto a retirar:");
                    double montoret = sc.nextDouble();
                    cuenta1.retirar(montoret);
                    break;
                case 4:
                    main m = new main();
                    m.abrirmenu();
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}