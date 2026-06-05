public class sistemacajero {
    private String titular;
    private double saldo;
    public sistemacajero(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }
    public double getsaldo() {
        return saldo;
    }
    public void setsaldo(double saldo) {
        if(saldo >= 0){
            this.saldo = saldo;
        } else {
            System.out.println("el saldo no puede ser negativo");
        }
    }
    public void mostrarsaldo(){
        System.out.println("saldo:" + saldo);
    }
    public void depositar(double monto) {
       saldo += monto;
    }
    public void retirar(double monto) {
        if(monto <= saldo){
            saldo -= monto;
        } else {
            System.out.println("saldo insuficiente");
        }
    }
}