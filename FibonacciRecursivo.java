/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import java.util.Scanner;

public class FibonacciRecursivo {
    // Caso base: fib(0)=0, fib(1)=1. Paso recursivo: fib(n)=fib(n-1)+fib(n-2)
    public int fib(int n) {
        if (n == 0) return 0;          // base
        if (n == 1) return 1;          // base
        return fib(n - 1) + fib(n - 2); // recursión
    }

    // Imprime los primeros n términos de la serie
    public void imprimirSerie(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + (i < n - 1 ? " " : "\n"));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n para Fibonacci: ");
        int n = sc.nextInt();
        FibonacciRecursivo f = new FibonacciRecursivo();
        System.out.println("Serie:");
        f.imprimirSerie(n);
        System.out.println("fib(" + n + ") = " + f.fib(n));
        sc.close();
    }
}

