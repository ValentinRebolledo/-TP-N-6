import java.util.Scanner;
public class enemigomain{
    public void abrirenemigo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese la vida del enemigo:");
        int vida = sc.nextInt();
        enemigo e = new enemigo(vida);
        if(e.estaderrotado()){
            System.out.println("el enemigo esta derrotado.");
        } else {
            System.out.println("el enemigo esta vivo.");
        }
        main m = new main();
        m.abrirmenu();
    }
}