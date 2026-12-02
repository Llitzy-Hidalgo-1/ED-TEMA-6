
package com.litzysystems.mainbusqueda.clase;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashSearch {

    public int search(List<Integer> numbers, int target) {

        Map<Integer, Integer> tablaHash = new HashMap<>();

        for (int i = 0; i < numbers.size(); i++) {

            tablaHash.putIfAbsent(numbers.get(i), i);
        }

        return tablaHash.getOrDefault(target, -1);
    }
}
