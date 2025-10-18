package com.crissystems.listofcomplexobjects.controller;

import com.crissystems.listofcomplexobjects.entity.Book;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;


import java.util.ArrayList;
import java.util.List;

public class BookTableController {

    @FXML
    private TableView<Book> bookTableView;

    @FXML
    private TableColumn<Book, String> titleColumn;

    @FXML
    private TableColumn<Book, String> authorColumn;

    @FXML
    private TableColumn<Book, String> genreColumn;

    // Método que se ejecuta cuando se inicia la vista
    @FXML
    private void initialize() {
        // Inicializar las columnas de la tabla
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));

        // Llenar la tabla con los libros
        List<Book> books = new ArrayList<>();
        books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction"));
        books.add(new Book("1984", "George Orwell", "Dystopian"));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "Fiction"));

        bookTableView.getItems().addAll(books);
    }
}
