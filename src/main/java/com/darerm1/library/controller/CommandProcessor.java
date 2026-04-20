
package com.darerm1.library.controller;

import java.util.List;

import com.darerm1.library.model.Book;
import com.darerm1.library.service.Library;

public class CommandProcessor {
    private final Library library;

    public CommandProcessor(Library library) {
        this.library = library;
    }

    public String processCommand(String input) {
        if (input == null || input.isBlank()) return "";
        String[] parts = input.trim().split("\\s+", 2);
        String command = parts[0].toUpperCase();
        String args = parts.length > 1 ? parts[1] : "";

        return switch (command) {
            case "ADD" -> addBook(args);
            case "REMOVE" -> removeBook(args);
            case "LIST" -> listBooks(args);
            case "FIND" -> findBooks(args);
            case "STATS" -> library.getStats();
            case "EXIT" -> "exit";
            default -> "Ошибка: неизвестная команда. Доступные: ADD, REMOVE, LIST, FIND, STATS, EXIT";
        };
    }

    private String addBook(String args) {
        String[] bookData = args.split(";");
        if (bookData.length != 3) {
            return "Ошибка: неверный формат команды. Формат: ADD <название>;<автор>;<год>";
        }
        String title = bookData[0].trim();
        String author = bookData[1].trim();
        int year;
        try {
            year = Integer.parseInt(bookData[2].trim());
        } catch (NumberFormatException e) {
            return "Ошибка: год должен быть числом";
        }
        if (title.isEmpty() || author.isEmpty()) {
            return "Ошибка: название и автор не могут быть пустыми";
        }
        boolean added = library.addBook(title, author, year);
        if (added) {
            return "Книга успешно добавлена";
        } else {
            return "Ошибка: книга с таким названием и автором уже существует";
        }
    }

    private String removeBook(String args) {
        try {
            int id = Integer.parseInt(args.trim());
            Book removed = library.removeBook(id);
            if (removed != null) {
                return "Удалена книга: " + removed;
            } else {
                return "Ошибка: книга с ID " + id + " не найдена";
            }
        } catch (NumberFormatException e) {
            return "Ошибка: ID должен быть числом";
        }
    }

    private String listBooks(String args) {
        String sortBy = args.isBlank() ? null : args.trim();
        List<Book> books = library.listBooks(sortBy);
        if (books.isEmpty()) {
            return "Список книг пуст";
        }
        StringBuilder sb = new StringBuilder("");
        for (Book b : books) {
            sb.append(b).append("\n");
        }
        return sb.toString();
    }

    private String findBooks(String args) {
        if (args.isBlank()) {
            return "Ошибка: неверный формат команды. Формат: FIND <запрос>";
        }
        List<Book> found = library.findBooks(args.trim());
        if (found.isEmpty()) {
            return "По вашему запросу ничего не найдено.";
        }
        StringBuilder sb = new StringBuilder("Найденные книги:\n");
        for (Book b : found) {
            sb.append(b).append("\n");
        }
        return sb.toString();
    }
}
