package UI;

import Model.Cuenta;
import Service.CuentaService;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CuentaService service = new CuentaService();
        int op;
        int numCuenta=0;
        String nombreTitular;
        double saldo;

        do {
            System.out.println("""
                    Cajero Automatico
                    ----------------------
                    1.Crear una cuenta.
                    2.Buscar una cuenta.
                    3.Consultar saldo.
                    4.Depositar dinero.
                    5.Retirar dinero.
                    6.Bloquear una cuenta.
                    7.Desbloquear una cuenta.
                    8.Listar todas las cuentas.
                    9.Salir del sistema.
                    """);
            System.out.print("Ingresar opcion: ");
            op = Integer.parseInt(scanner.nextLine());

            switch (op) {
                case 1 -> {
                    System.out.println("Crear Cuenta");
                    try {

                    numCuenta = CuentaService.ingresarNumCuenta(scanner,"Ingresar numero de cuenta");

                    nombreTitular = CuentaService.ingresaTitular(scanner,"Ingresar Titular de la cuenta");

                    saldo = CuentaService.ingresarMonto(scanner,"Ingresar saldo incial: ");

                    Cuenta cuenta = new Cuenta(numCuenta, nombreTitular, saldo,true);

                    service.crearCuenta(cuenta);

                    System.out.println("Cuenta creada con exito");

                    } catch (RuntimeException e) {
                        System.out.println("Error:"+e.getMessage());;
                    }
                }

                case 2 -> {
                    System.out.println("Buscar cuenta");

                    try{
                        numCuenta = CuentaService.ingresarNumCuenta(scanner,"Ingresar numero de cuenta");
                        Cuenta encontrada = service.buscarCuenta(numCuenta);
                            System.out.printf("""
                                Datos de la cuenta
                                ---------------------
                                N°Cuenta: %d
                                Nombre Del Titular: %s
                                Saldo de la cuenta: %.2f
                                Estado de la cuenta: %b\n
                                """,encontrada.getNumeroCuenta(),encontrada.getNombreTitular(),encontrada.getSaldo(),encontrada.isEstadoCuenta());
                    }catch (RuntimeException ex){
                        System.out.println("Error, "+ex.getMessage());
                    }
                }
                case 3 -> {
                    System.out.println("Consultar saldo");
                    try{
                        numCuenta = CuentaService.ingresarNumCuenta(scanner,"Ingresar numero de cuenta");
                        Cuenta encontrada = service.buscarCuenta(numCuenta);
                            System.out.printf("""
                                Datos del saldo
                                ---------------------
                                N°Cuenta: %d
                                Saldo de la cuenta: %.2f\n
                                """,encontrada.getNumeroCuenta(),encontrada.getSaldo());

                    }catch (RuntimeException ex){
                        System.out.println("Error, "+ex.getMessage());
                    }
                }
                case 4 -> {
                    System.out.println("Depositar dinero");
                    try{
                        numCuenta = CuentaService.ingresarNumCuenta(scanner,"Ingresar numero de cuenta");
                        Cuenta encontrada = service.buscarCuenta(numCuenta);
                        double monto = CuentaService.ingresarMonto(scanner,"Ingresar Monto a depositar");
                        double nuevoMonto = service.depositar(encontrada,monto);
                        System.out.printf("El nuevo saldo de la cuentas es: %.2f\n",nuevoMonto);
                    } catch (RuntimeException e) {
                        System.out.println("Error,"+e.getMessage());
                    }
                }

                case 5 -> {
                    System.out.println("Retirar dinero");
                    try{
                        numCuenta = CuentaService.ingresarNumCuenta(scanner,"Ingresar numero de cuenta");
                        Cuenta encontrada = service.buscarCuenta(numCuenta);
                        double monto = CuentaService.ingresarMonto(scanner,"Ingresar Monto a Retirar");
                        double nuevoMonto = service.girar(encontrada,monto);
                        System.out.printf("El monto que retiraste es: %.2f\n",monto);
                        System.out.printf("El nuevo saldo de la cuentas es: %.2f\n",nuevoMonto);
                    } catch (RuntimeException e) {
                        System.out.println("Error,"+e.getMessage());
                    }

                }

                case 6 -> {
                    System.out.println("Bloquear cuenta");
                    try {
                        numCuenta = CuentaService.ingresarNumCuenta(scanner,"Ingresar numero de cuenta");
                        Cuenta encontrada = service.buscarCuenta(numCuenta);
                        service.bloquearCuenta(encontrada);
                        System.out.println("Cuenta Bloqueada con exito");
                    }catch (RuntimeException e){
                        System.out.println("Error,"+e.getMessage());
                    }
                }
                case 7 -> {
                    System.out.println("Desbloquear cuenta");

                    try {
                        numCuenta = CuentaService.ingresarNumCuenta(scanner,"Ingresar numero de cuenta");
                        Cuenta encontrada = service.buscarCuenta(numCuenta);
                        service.desbloquearCuenta(encontrada);;
                        System.out.println("Cuenta Desbloqueada con exito");
                    }catch (RuntimeException e){
                        System.out.println("Error,"+e.getMessage());
                    }
                }
                case 8 -> {
                    System.out.println("Listar todas las cuentas");
                    System.out.println("----------------------------");

                    try{
                        List<Cuenta> cuentas = service.listarCuentas();
                        for (Cuenta cuenta : cuentas){
                            System.out.printf("""
                                N°Cuenta: %d - Nombre Del Titular: %s - Saldo de la cuenta: %.2f - Estado de la cuenta: %b\n
                                """,cuenta.getNumeroCuenta(),cuenta.getNombreTitular(),cuenta.getSaldo(),cuenta.isEstadoCuenta());
                        }
                    }catch (RuntimeException ex){
                        System.out.println("Error,"+ex.getMessage());
                    }
                }
                case 9 -> System.out.println("Saliendo del Sistema");
                default -> System.out.println("Opción inválida");
            }
        }while (op!=9);

    }
}