package ru.aston.hometask;

import java.util.List;
import java.util.Objects;

public final class Student {

    private static final int MIN_BOOKS = 5;

    private final String name;
    private final List<Book> books;

    public Student(String name, List<Book> books) {
        this.name = Objects.requireNonNull(name, "name не может быть null");
        this.books = List.copyOf(Objects.requireNonNull(books, "books не может быть null"));
        if (this.books.size() < MIN_BOOKS) {
            throw new IllegalArgumentException(
                    "У студента " + name + " должно быть минимум " + MIN_BOOKS
                            + " книг, а передано " + this.books.size());
        }
    }

    public String getName() {
        return name;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("Студент: ").append(name);
        for (Book book : books) {
            text.append("\n    • ").append(book);
        }
        return text.toString();
    }
}
