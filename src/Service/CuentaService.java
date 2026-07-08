package Service;

import Model.Cuenta;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CuentaService {

    private final List<Cuenta> cuentas = new ArrayList<>();

    public void crearCuenta(Cuenta cuenta){

        boolean existe = cuentas.stream().anyMatch(p->p.getNumeroCuenta() == cuenta.getNumeroCuenta());

        if (existe)
            throw new IllegalArgumentException("El numero de cuenta ya se encuntra registrado");

        if (cuenta.getNumeroCuenta()==0){
            throw new IllegalArgumentException("El numero de cuenta no puede ser igual a 0");
        }
        if (cuenta.getSaldo() < 0){
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }
        if (!cuenta.getNombreTitular().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            throw new IllegalArgumentException("El nombre solo puede contener letras y espacios.");
        }
        cuentas.add(cuenta);

    }

    public Cuenta buscarCuenta(int numCuenta){

        return cuentas.stream()
                .filter(c-> c.getNumeroCuenta()==numCuenta)
                .findFirst()
                .orElseThrow(()->new RuntimeException("La cuenta que busca no existe"));
    }

    public boolean verificarEstadoCuenta(Cuenta cuenta){
        if(!cuenta.isEstadoCuenta()){
            throw new RuntimeException("Cuenta bloqueada");
        }
        return true;
    }

    public double depositar(Cuenta cuenta,double monto){

        if (monto == 0){
            throw new IllegalArgumentException("El monto deber ser mayor a 0");
        }
        verificarEstadoCuenta(cuenta);
        double nuevoSaldo = cuenta.getSaldo() + monto;
        cuenta.setSaldo(nuevoSaldo);
        return nuevoSaldo;
    }

    public double girar(Cuenta cuenta, double monto){

        if (monto == 0){
            throw new IllegalArgumentException("El monto deber ser mayor a 0");
        } else if (monto > cuenta.getSaldo()) {
            throw new IllegalArgumentException("Saldo insuficiente, tu saldo es: "+cuenta.getSaldo());
        }
        verificarEstadoCuenta(cuenta);
        double nuevoSaldo = cuenta.getSaldo() - monto;
        cuenta.setSaldo(nuevoSaldo);
        return nuevoSaldo;
    }

    public void bloquearCuenta(Cuenta cuenta){

        Cuenta encontrada = buscarCuenta(cuenta.getNumeroCuenta());
            if (encontrada.isEstadoCuenta()){
                encontrada.setEstadoCuenta(false);
            }
            else
                throw new RuntimeException("La cuenta ya se encuentra bloqueada");
    }

    public void desbloquearCuenta(Cuenta cuenta){
        Cuenta encontrada = buscarCuenta(cuenta.getNumeroCuenta());
        if (!encontrada.isEstadoCuenta()){
            encontrada.setEstadoCuenta(true);
        }
        else
            throw new RuntimeException("La cuenta ya se encuentra desbloqueada");
    }

    public List<Cuenta> listarCuentas(){
        if (cuentas.isEmpty()){
            throw new RuntimeException("No hay cuentas registradas");
        }
        return cuentas.stream().toList();
    }

    //INGRESOS
    public static String ingresaTitular(Scanner scanner, String mensaje){
        while (true) {
            try {
                System.out.println(mensaje);
                return scanner.nextLine();
            } catch (Exception ex) {
                System.out.println("Error, El titula no debe ir vacio");
            }
        }
    }

    public static double ingresarMonto(Scanner scanner, String mensaje){
        while (true) {
            try {
                System.out.println(mensaje);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException ex) {
                System.out.println("Error, Deber ingresar un monto valido");
            }
        }
    }

    public static int ingresarNumCuenta(Scanner scanner, String mensaje){
        while (true){
            try {
                System.out.println(mensaje);
                return Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException ex){
                System.out.println("Error, Debe ingresar un numero de cuenta valido");
            }
        }
    }
}
