public class CuentaBancaria {

    private String cuentaBancaria;
    private String titularDeCuenta;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.cuentaBancaria = numeroCuenta;
        this.titularDeCuenta = titular;    
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setTitularDeCuenta(String titular) {
        this.titularDeCuenta = titular;
    }

    public String getCuentaBancaria() {
        return cuentaBancaria;
    }

    public void setCuentaBancaria(String numeroCuenta) {
        this.cuentaBancaria = numeroCuenta;
    }
    
    public String getTitularDeCuenta() {
        return titularDeCuenta;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo = this.saldo + monto; 
            System.out.println("Deposito finalizado, saldo actual: " + this.saldo);
        } else {
            System.out.println("El monto debe ser mayor a cero.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo = this.saldo - monto;
            System.out.println("Retiro finalizado, saldo actual: " + this.saldo);
        } else if (this.saldo < monto) {
            System.out.println("No tienes suficiente saldo.");
        } else {
            System.out.println("El monto debe ser mayor a cero.");
        }
    }

    public void mostrarDatos() {
        System.out.println("Número de Cuenta: " + this.cuentaBancaria);
        System.out.println("Titular: " + this.titularDeCuenta);
        System.out.println("Saldo: " + this.saldo);
    }

    public static void main(String[] args) {
        CuentaBancaria miCuenta = new CuentaBancaria("2009", "Santiago Tovar", 1000);

        miCuenta.mostrarDatos();
        miCuenta.depositar(50.0);
        miCuenta.retirar(25.0);
        miCuenta.retirar(200.0); 
        miCuenta.setTitularDeCuenta("Santiago Tovar Zambrano");  
        miCuenta.mostrarDatos();

    }
}