package ru.aston.hometask;

import java.util.List;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        StudentFileReader.readResource("/students.json").stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted()
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("\nГод выпуска найденной книги: " + year),
                        () -> System.out.println("\nКнига, выпущенная после 2000 года, не найдена"));
    }
}
