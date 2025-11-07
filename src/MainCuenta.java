public class MainCuenta  {
    public static void main(String[] args) {
        CuentaAhorros ahorros = new CuentaAhorros(4, 400, "Pepe", 4);
        CuentaCorriente corriente = new CuentaCorriente(1, 200, "Pepe", "NO");

        System.out.println("Informacion de las cuentas");
        System.out.println("=============================");
        System.out.println("Cuenta de ahorros");
        ahorros.mostrarCuenta();
        System.out.println("------------------------------");
        System.out.println("Cuenta corriente");
        corriente.mostrarCuenta();
    }
}
