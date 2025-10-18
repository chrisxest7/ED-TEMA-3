package com.crissystems.listofstrings.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.List;

public class StringListController {

    @FXML
    private ListView<String> authorListView;

    @FXML
    private Button loadAuthorsButton;

    // Método que se ejecuta cuando se hace clic en el botón
    @FXML
    private void onLoadAuthorsClick() {
        // Lista de autores
        List<String> authors = new ArrayList<>();
        authors.add("F. Scott Fitzgerald");
        authors.add("George Orwell");
        authors.add("Harper Lee");

        // Llenar el ListView con los autores
        authorListView.getItems().clear();  // Limpiar la lista antes de agregar nuevos elementos
        authorListView.getItems().addAll(authors);
    }
}
