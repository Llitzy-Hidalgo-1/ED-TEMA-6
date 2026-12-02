
package com.litzysystems.mainbusqueda.clase;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Random;

public class NumberManager {

    private final ObservableList<Integer> numbers =
            FXCollections.observableArrayList();

    private final Random random = new Random();

    public ObservableList<Integer> getNumbers() {
        return numbers;
    }

    public void addNumber(int number) {
        numbers.add(number);
    }

    public void generateRandomNumbers(int quantity) {
        numbers.clear();

        for (int i = 0; i < quantity; i++) {
            numbers.add(random.nextInt(100) + 1);
        }
    }

    public void removeNumber(int number) {
        numbers.remove(Integer.valueOf(number));
    }

    public void clearNumbers() {
        numbers.clear();
    }

    public int getTotalNumbers() {
        return numbers.size();
    }
}
