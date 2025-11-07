public class CuentaCorriente extends Cuenta {
    private String sobregiro;

    public CuentaCorriente(int numCuenta, double saldo, String titular, String sobregiro) {
        super(numCuenta, saldo, titular);
        this.sobregiro = sobregiro;
    }

    @Override
    public void mostrarCuenta() {
        super.mostrarCuenta();
        System.out.println("Sobregiro: " + this.sobregiro);
    }
}
