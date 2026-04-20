package com.darerm1.library.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.darerm1.library.model.Book;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private int nextId = 1;

    public boolean addBook(String title, String author, int year) {
        boolean duplicate = books.stream()
                .anyMatch(b -> b.getTitle().equalsIgnoreCase(title) && b.getAuthor().equalsIgnoreCase(author));
        if (duplicate) {
            return false;
        }
        Book book = new Book(nextId++, title, author, year);
        books.add(book);
        return true;
    }

    public Book removeBook(int id) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getId() == id) {
                iterator.remove();
                return book;
            }
        }
        return null;
    }

    public List<Book> listBooks(String sortBy) {
        List<Book> sorted = new ArrayList<>(books);
        if (sortBy == null || sortBy.isBlank()) {
            return sorted;
        }
        switch (sortBy.toLowerCase()) {
            case "title" -> sorted.sort(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
            case "author" -> sorted.sort(Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER));
            case "year" -> sorted.sort(Comparator.comparingInt(Book::getYear));
            default -> { }
        }
        return sorted;
    }

    public List<Book> findBooks(String query) {
        String lowerQuery = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lowerQuery) ||
                             b.getAuthor().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    public String getStats() {
        if (books.isEmpty()) {
            return "Статистика: книги ещё не добавлены";
        }
        int total = books.size();
        int minYear = books.stream().mapToInt(Book::getYear).min().getAsInt();
        int maxYear = books.stream().mapToInt(Book::getYear).max().getAsInt();

        Map<String, Integer> authorCount = books.stream()
                .collect(Collectors.groupingBy(Book::getAuthor,
                        Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));
        List<Map.Entry<String, Integer>> topAuthors = authorCount.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .limit(3)
                .collect(Collectors.toList());

        StringBuilder sb = new StringBuilder();
        sb.append("Общее количество книг: ").append(total).append("\n");
        sb.append("Самая старая книга: ").append(minYear).append("\n");
        sb.append("Самая новая книга: ").append(maxYear).append("\n");
        sb.append("Топ-3 авторов:\n");
        for (Map.Entry<String, Integer> entry : topAuthors) {
            sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}
