package org.example;

import java.util.Scanner;


public class EvaluacionAcademica  {

    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for(int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }
        return suma / notas.length;
    }

    public static char obtenerLiteral(double promedio) {
        if(promedio >= 90 && promedio <= 100) {
            return 'A';
        }
        else if(promedio >= 80 && promedio <= 89) {
            return 'B';
        }
        else if(promedio >= 70 && promedio <= 79) {
            return 'C';
        }
        else if(promedio >= 60 && promedio <= 69) {
            return 'D';
        }
        else {
            return 'F';
        }
    }

    public static boolean estaAprobado(char literal) {
        if(literal == 'A' || literal == 'B' || literal == 'C') {
            return true;
        }
        else {
            return false;
        }
    }

    public static void mostrarResultado(String nombre, double[] notas) {
        double promedio = calcularPromedio(notas);
        char literal = obtenerLiteral(promedio);
        boolean aprobado = estaAprobado(literal);

        System.out.println("Estudiante: " + nombre);
        System.out.print("Notas: [");
        for(int i = 0; i < notas.length; i++) {
            System.out.print(notas[i]);
            if(i < notas.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println("Promedio: " + promedio);
        System.out.println("Literal: " + literal);
        if(aprobado) {
            System.out.println("Resultado: Aprobado");
        }
        else {
            System.out.println("Resultado: Reprobado");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = input.nextLine();

        System.out.print("Cuantas notas tiene el estudiante? ");
        int cantidad = input.nextInt();

        double[] notas = new double[cantidad];

        for(int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = input.nextDouble();
        }

        mostrarResultado(nombre, notas);

        input.close();
    }
}