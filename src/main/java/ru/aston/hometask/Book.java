package ru.aston.hometask;

import java.util.Objects;

public final class Book implements Comparable<Book> {

    private final String title;
    private final String author;
    private final int pages;
    private final int year;

    public Book(String title, String author, int pages, int year) {
        this.title = Objects.requireNonNull(title, "title не может быть null");
        this.author = Objects.requireNonNull(author, "author не может быть null");
        if (pages <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть положительным: " + pages);
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Год выпуска должен быть положительным: " + year);
        }
        this.pages = pages;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public int getYear() {
        return year;
    }

    @Override
    public int compareTo(Book other) {
        int byPages = Integer.compare(pages, other.pages);
        return byPages != 0 ? byPages : title.compareTo(other.title);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Book book)) {
            return false;
        }
        return pages == book.pages
                && year == book.year
                && title.equals(book.title)
                && author.equals(book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, pages, year);
    }

    @Override
    public String toString() {
        return "%s — %s, %d стр., %d г.".formatted(title, author, pages, year);
    }
}
