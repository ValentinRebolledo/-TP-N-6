public class enemigo {
    private int vida;
    public enemigo(int vida) {
        this.vida = vida;
    }
    public boolean estaderrotado() {
        return vida <= 0;
    }
}