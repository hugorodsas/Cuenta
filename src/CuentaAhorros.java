public class CuentaAhorros extends Cuenta {
    private int intereses;

    public CuentaAhorros(int numCuenta, double saldo, String titular, int intereses) {
        super(numCuenta, saldo, titular);
        this.intereses = intereses;
    }

    @Override
    public void mostrarCuenta() {
        super.mostrarCuenta();
        System.out.println("Intereses: " + this.intereses + "%");
    }
}
