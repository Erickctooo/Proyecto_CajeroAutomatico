package Model;

public class Cuenta {

    private int numeroCuenta;
    private String nombreTitular;
    private double saldo;
    private boolean estadoCuenta ;

    public Cuenta(int numeroCuenta, String nombreTitular, double saldo, boolean estadoCuenta) {

        validarNumeroCuenta(numeroCuenta);
        validarNombreTitular(nombreTitular);
        validarSaldo(saldo);

        this.numeroCuenta = numeroCuenta;
        this.nombreTitular = nombreTitular;
        this.saldo = saldo;
        this.estadoCuenta = estadoCuenta;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean isEstadoCuenta() {
        return estadoCuenta;
    }

    public void setEstadoCuenta(boolean estadoCuenta) {
        this.estadoCuenta = estadoCuenta;
    }

    public void validarNumeroCuenta(int numeroCuenta){
        if (numeroCuenta<=0)
            throw new IllegalArgumentException("Numero de cuenta debe ser mayor que 0");
    }

    public void validarNombreTitular(String nombreTitular){
        if (nombreTitular==null || nombreTitular.isBlank()) {
            throw new IllegalArgumentException("Nombre titular es obligatorio");
        }

        if (!nombreTitular.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            throw new IllegalArgumentException("El nombre solo puede contener letras y espacios.");
        }
    }

    public void validarSaldo(double saldo){
        if (saldo < 0) {
            throw new IllegalArgumentException("No se puede crear una cuenta con saldo negativo");
        }
    }

}
