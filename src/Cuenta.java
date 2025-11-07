public class Cuenta {
    protected int numCuenta;
    protected double saldo;
    protected String titular;

    public Cuenta(int numCuenta, double saldo, String titular) {
        this.numCuenta = numCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void mostrarCuenta(){
        System.out.println("Numero de cuenta: " + numCuenta);
        System.out.println("Saldo: " + saldo);
        System.out.println("Titular: " + titular);
    }
}
