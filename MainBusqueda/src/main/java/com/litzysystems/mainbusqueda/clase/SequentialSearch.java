
package com.litzysystems.mainbusqueda.clase;

import java.util.List;

public class SequentialSearch {

    public int search(List<Integer> numbers, int target) {

        for (int i = 0; i < numbers.size(); i++) {

            if (numbers.get(i) == target) {
                return i;
            }
        }

        return -1;
    }
}
