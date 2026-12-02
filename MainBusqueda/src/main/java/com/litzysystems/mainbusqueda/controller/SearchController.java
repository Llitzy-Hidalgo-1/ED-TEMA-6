
package com.litzysystems.mainbusqueda.controller;

import com.litzysystems.mainbusqueda.clase.NumberManager;
import com.litzysystems.mainbusqueda.clase.SequentialSearch;
import com.litzysystems.mainbusqueda.clase.BinarySearch;
import com.litzysystems.mainbusqueda.clase.HashSearch;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SearchController {

    @FXML private TextField numberInput;
    @FXML private TextField searchInput;
    @FXML private ListView<Integer> numberList;

    @FXML private Label totalLabel;
    @FXML private Label statusLabel;
    @FXML private Label algorithmResultLabel;

    @FXML private Label sequentialCountLabel;
    @FXML private Label binaryCountLabel;
    @FXML private Label hashCountLabel;

    private final NumberManager numberManager = new NumberManager();
    private final SequentialSearch sequentialSearch = new SequentialSearch();
    private final BinarySearch binarySearch = new BinarySearch();
    private final HashSearch hashSearch = new HashSearch();

    private int sequentialRuns = 0;
    private int binaryRuns = 0;
    private int hashRuns = 0;

    @FXML
    public void initialize() {
        numberList.setItems(numberManager.getNumbers());
        numberList.setPlaceholder(new Label("Todavía no hay números."));

        refreshStatistics();

        sequentialCountLabel.setText("0");
        binaryCountLabel.setText("0");
        hashCountLabel.setText("0");

        statusLabel.setText("Sistema activo");
        algorithmResultLabel.setText("Selecciona un método para comenzar.");
    }

    @FXML
    private void addNumber() {
        try {
            int number = Integer.parseInt(numberInput.getText().trim());

            numberManager.addNumber(number);
            numberInput.clear();

            refreshStatistics();

            statusLabel.setText("Número agregado correctamente");
            algorithmResultLabel.setText("Se agregó el número: " + number);

        } catch (NumberFormatException e) {
            showAlert("Dato incorrecto", "Ingresa un número entero válido.");
        }
    }

    @FXML
    private void generateRandom() {
        numberManager.generateRandomNumbers(100);

        refreshStatistics();

        statusLabel.setText("100 números aleatorios generados");
        algorithmResultLabel.setText(
                "Se generaron 100 números aleatorios correctamente."
        );
    }

    @FXML
    private void removeSelected() {
        Integer selected = numberList.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Selecciona un número",
                    "Selecciona un elemento de la lista.");
            return;
        }

        numberManager.removeNumber(selected);

        refreshStatistics();

        statusLabel.setText("Número eliminado");
        algorithmResultLabel.setText("Se eliminó el número " + selected);
    }

    @FXML
    private void clearNumbers() {
        numberManager.clearNumbers();

        refreshStatistics();

        statusLabel.setText("Lista limpia");
        algorithmResultLabel.setText("Agrega números para comenzar.");
    }

    @FXML
    private void searchSequential() {
        Integer target = getSearchNumber();

        if (target == null) {
            return;
        }

        List<Integer> data = new ArrayList<>(numberManager.getNumbers());

        if (data.isEmpty()) {
            showAlert("Lista vacía", "Agrega números antes de buscar.");
            return;
        }

        long start = System.nanoTime();
        int position = sequentialSearch.search(data, target);
        long elapsed = System.nanoTime() - start;

        sequentialRuns++;
        sequentialCountLabel.setText(String.valueOf(sequentialRuns));

        showResult("BÚSQUEDA SECUENCIAL", target, position, elapsed);
    }

    @FXML
    private void searchBinary() {
        Integer target = getSearchNumber();

        if (target == null) {
            return;
        }

        if (numberManager.getNumbers().isEmpty()) {
            showAlert("Lista vacía", "Agrega números antes de buscar.");
            return;
        }

        Collections.sort(numberManager.getNumbers());

        List<Integer> data = new ArrayList<>(numberManager.getNumbers());

        long start = System.nanoTime();
        int position = binarySearch.search(data, target);
        long elapsed = System.nanoTime() - start;

        binaryRuns++;
        binaryCountLabel.setText(String.valueOf(binaryRuns));

        showResult("BÚSQUEDA BINARIA", target, position, elapsed);
    }

    @FXML
    private void searchHash() {
        Integer target = getSearchNumber();

        if (target == null) {
            return;
        }

        List<Integer> data = new ArrayList<>(numberManager.getNumbers());

        if (data.isEmpty()) {
            showAlert("Lista vacía", "Agrega números antes de buscar.");
            return;
        }

        long start = System.nanoTime();
        int position = hashSearch.search(data, target);
        long elapsed = System.nanoTime() - start;

        hashRuns++;
        hashCountLabel.setText(String.valueOf(hashRuns));

        showResult("BÚSQUEDA HASH", target, position, elapsed);
    }

    private Integer getSearchNumber() {
        try {
            return Integer.parseInt(searchInput.getText().trim());

        } catch (NumberFormatException e) {
            showAlert("Dato incorrecto",
                    "Escribe un número entero válido para buscar.");
            return null;
        }
    }

    private void showResult(String name, int target,
                            int position, long elapsed) {

        if (position >= 0) {
            algorithmResultLabel.setText(
                    name + ": número " + target
                            + " encontrado en la posición " + (position + 1)
                            + ". Tiempo: " + elapsed + " ns."
            );

            algorithmResultLabel.setStyle(
                    "-fx-text-fill: #15803D; " +
                            "-fx-font-weight: bold; " +
                            "-fx-font-size: 14px;"
            );

        } else {
            algorithmResultLabel.setText(
                    name + ": número " + target
                            + " no encontrado. Tiempo: " + elapsed + " ns."
            );

            algorithmResultLabel.setStyle(
                    "-fx-text-fill: #B91C1C; " +
                            "-fx-font-weight: bold; " +
                            "-fx-font-size: 14px;"
            );
        }

        statusLabel.setText(name + " completada");
    }

    private void refreshStatistics() {
        totalLabel.setText(
                String.valueOf(numberManager.getTotalNumbers())
        );
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
