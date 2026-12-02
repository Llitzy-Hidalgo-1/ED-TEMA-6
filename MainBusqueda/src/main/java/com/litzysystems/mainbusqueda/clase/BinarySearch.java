
package com.litzysystems.mainbusqueda.clase;

import java.util.List;

public class BinarySearch {

    public int search(List<Integer> numbers, int target) {

        int inicio = 0;
        int fin = numbers.size() - 1;

        while (inicio <= fin) {

            int medio = inicio + (fin - inicio) / 2;

            int valor = numbers.get(medio);

            if (valor == target) {
                return medio;
            }

            if (valor < target) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return -1;
    }
}
