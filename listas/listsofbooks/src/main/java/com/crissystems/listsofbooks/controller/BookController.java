package com.crissystems.listsofbooks.controller;


import com.crissystems.listsofbooks.entity.Book;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.util.ArrayList;
import java.util.List;

public class BookController {

    @FXML
    private Label welcomeText;

    @FXML
    private ListView<String> bookListView;

    @FXML
    private Button helloButton;

    // Método que se ejecuta cuando se hace clic en el botón
    @FXML
    private void onHelloButtonClick() {
        // Crear la lista de libros
        List<Book> books = new ArrayList<>();
        books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction"));
        books.add(new Book("1984", "George Orwell", "Dystopian"));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "Fiction"));

        // Mostrar los libros en el ListView
        for (Book book : books) {
            bookListView.getItems().add(book.getTitle() + " - " + book.getAuthor() + " (" + book.getGenre() + ")");
        }

        // Cambiar el texto de bienvenida
        welcomeText.setText("Books Loaded!");
    }
}