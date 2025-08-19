/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiempolineallogaritmico;

/**
 *
 * @author Lenovo
 */
import java.util.Arrays;

public class TiempoLinealLogaritmico {

    public static void main(String[] args) {
        int[] numeros = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Arreglo original: " + Arrays.toString(numeros));

        // Ordenamiento O(n log n)
        Arrays.sort(numeros);

        System.out.println("Arreglo ordenado (O(n log n)): " + Arrays.toString(numeros));
    }
}
