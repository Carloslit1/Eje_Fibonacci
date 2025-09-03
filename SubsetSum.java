/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SubsetSum {

    // Busca si existe un subconjunto que sume 'objetivo' (recursión + backtracking)
    public boolean existeSubconjunto(int[] nums, int objetivo, int idx, int suma, List<Integer> actual) {
        if (suma == objetivo) return true;        // Caso base: encontré la suma
        if (idx == nums.length) return false;     // Caso base: ya no hay números

        // Opción 1: incluir nums[idx]
        actual.add(nums[idx]);
        if (existeSubconjunto(nums, objetivo, idx + 1, suma + nums[idx], actual)) return true;
        actual.remove(actual.size() - 1); // backtrack: deshago

        // Opción 2: NO incluir nums[idx]
        return existeSubconjunto(nums, objetivo, idx + 1, suma, actual);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1) Leer k (tamaño del arreglo)
        int k = 0;
        while (k <= 0) {
            System.out.print("Tamaño del arreglo (k): ");
            if (sc.hasNextInt()) {
                k = sc.nextInt();
                if (k <= 0) System.out.println("k debe ser > 0.");
            } else {
                System.out.println("Entrada inválida. Escribe un número entero.");
                sc.next(); // limpia token inválido
            }
        }

        // 2) Leer los k enteros uno por uno
        int[] nums = new int[k];
        for (int i = 0; i < k; ) {
            int faltan = k - i - 1;
            System.out.print("Ingresa el entero #" + (i + 1) + " de " + k +
                             " (faltarán " + faltan + " por capturar): ");
            if (sc.hasNextInt()) {
                nums[i] = sc.nextInt();
                i++;
            } else {
                System.out.println("Entrada inválida. Escribe un número entero.");
                sc.next(); // limpia token inválido
            }
        }

        // 3) Leer objetivo
        int objetivoOk;
        while (true) {
            System.out.print("Objetivo (suma a buscar): ");
            if (sc.hasNextInt()) {
                objetivoOk = sc.nextInt();
                break;
            } else {
                System.out.println("Entrada inválida. Escribe un número entero.");
                sc.next();
            }
        }

        // 4) Ejecutar Subset Sum
        SubsetSum s = new SubsetSum();
        List<Integer> actual = new ArrayList<>();
        boolean ok = s.existeSubconjunto(nums, objetivoOk, 0, 0, actual);

        // 5) Resultado (ahora sin repetir el número del objetivo)
        if (ok) {
            System.out.println("Sí existe un subconjunto con esa suma.");
            System.out.println("Un subconjunto encontrado: " + actual);
        } else {
            System.out.println("No existe subconjunto con esa suma.");
        }

        sc.close();
    }
}
