import java.util.Scanner;
public class main {
    public static void main(String[] args) {        
        main m = new main();        //abre el menu
        m.abrirmenu();
    }
    public void abrirmenu(){
        Scanner sc = new Scanner(System.in); //es un metodo para abrir el menu desde otras clases
        System.out.println("elija un ejercicio:");
        System.out.println("1. calculadora de edad");
        System.out.println("2. personaje");
        System.out.println("3. conversor de pesos a dolares");
        System.out.println("4. tienda");
        System.out.println("5. enemigo");
        System.out.println("6. cajero");
        System.out.println("7. salir");
        boolean wh = true;
        while(wh){
            int me = sc.nextInt();
            switch(me){
                case 1:
                    calculadoraedad calc = new calculadoraedad();
                    calc.abrirejecicio1();
                    break;
                case 2:
                    personaje per = new personaje();
                    per.abrirpersonaje();
                    break;
                case 3:
                    mainconversor mc = new mainconversor();
                    mc.abrirconversor();
                    break;
                case 4:                    
                    tienda t = new tienda();
                    t.abrirTienda();
                    break;
                case 5:
                    enemigomain em = new enemigomain();
                    em.abrirenemigo();
                    break;
                case 6:
                    cajeromain cm = new cajeromain();
                    cm.abrircajero();
                    break;
                case 7:
                    wh = false;
                    System.out.println("programa cerrado.");
                    break;
                default:
                    System.out.println("opcion no valida.");
            }
        }
    }
}
    
