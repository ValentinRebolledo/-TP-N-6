import java.util.Scanner;
public class personaje {
    public void abrirpersonaje(){
        boolean wh=true;
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Atacar");
        System.out.println("2. Curar");
        System.out.println("3. Salir");
        do{
            int me = sc.nextInt();
            switch(me){
                case 1:
                    System.out.println("has lanzado un ataque");
                    break;
                case 2:
                    System.out.println("has recuperado vida");
                    break;
                case 3:
                    System.out.println("fin de la partida");
                    main m = new main();
                    m.abrirmenu();
                    break;            
                default:
                    System.out.println("Opción no válida.");
                }
        }while(wh);
    }
}