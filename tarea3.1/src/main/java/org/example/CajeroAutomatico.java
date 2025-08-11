package org.example;

import java.util.Scanner;

public class CajeroAutomatico {

    static double saldo = 1500.00;

    public static void mostrarMenu() {
        System.out.println("Bienvenido al Cajero Automatico");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Depositar dinero");
        System.out.println("3. Retirar dinero");
        System.out.println("4. Salir");
    }

    public static void consultarSaldo(double saldo) {
        System.out.println("Su saldo actual es: Q" + saldo);
    }

    public static void depositarDinero(double[] saldo) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese el monto a depositar: ");
        double deposito = input.nextDouble();
        saldo[0] = saldo[0] + deposito;
        System.out.println("Deposito realizado con exito. Su nuevo saldo es: Q" + saldo[0]);
    }

    public static void retirarDinero(double[] saldo) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese el monto a retirar: ");
        double retiro = input.nextDouble();

        if(retiro <= saldo[0]) {
            saldo[0] = saldo[0] - retiro;
            System.out.println("Retiro realizado con exito. Su nuevo saldo es: Q" + saldo[0]);
        }
        else {
            System.out.println("Fondos insuficientes. No se puede realizar la operacion.");
        }
    }

    public static void iniciarSesion() {
        Scanner input = new Scanner(System.in);
        double[] saldoArray = {saldo};
        int opcion = 0;

        while(opcion != 4) {
            mostrarMenu();
            System.out.print("Seleccione una opcion: ");
            opcion = input.nextInt();

            if(opcion == 1) {
                consultarSaldo(saldoArray[0]);
            }
            else if(opcion == 2) {
                depositarDinero(saldoArray);
            }
            else if(opcion == 3) {
                retirarDinero(saldoArray);
            }
            else if(opcion == 4) {
                System.out.println("Gracias por usar nuestro cajero automatico. Hasta luego!");
            }
            else {
                System.out.println("Opcion invalida. Por favor intente de nuevo.");
            }
            System.out.println();
        }

        input.close();
    }

    public static void main(String[] args) {
        iniciarSesion();
    }
}