package ru.aston.hometask;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class StudentFileReader {

    private static final Gson GSON = new Gson();

    private StudentFileReader() {
    }

    public static List<Student> read(Path file) {
        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            return parse(reader, "файл " + file.toAbsolutePath());
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать файл: " + file.toAbsolutePath(), e);
        }
    }

    public static List<Student> readResource(String resource) {
        try (InputStream in = StudentFileReader.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalArgumentException("Ресурс не найден в classpath: " + resource);
            }
            return parse(new InputStreamReader(in, StandardCharsets.UTF_8), "ресурс " + resource);
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать ресурс: " + resource, e);
        }
    }

    public static List<Student> read(Reader reader) {
        return parse(reader, "поток символов");
    }

    private static List<Student> parse(Reader reader, String source) {
        try {
            StudentDto[] dtos = GSON.fromJson(reader, StudentDto[].class);
            if (dtos == null) {
                throw new IllegalArgumentException("Пустой JSON в " + source);
            }
            List<Student> students = new ArrayList<>(dtos.length);
            for (StudentDto dto : dtos) {
                students.add(dto.toStudent());
            }
            return students;
        } catch (JsonParseException e) {
            throw new IllegalArgumentException(
                    "Некорректный JSON (" + source + "): " + e.getMessage(), e);
        }
    }

    private record StudentDto(String name, List<BookDto> books) {
        private Student toStudent() {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("У студента не указано имя");
            }
            if (books == null) {
                throw new IllegalArgumentException("У студента " + name + " отсутствует список книг");
            }
            List<Book> parsedBooks = new ArrayList<>(books.size());
            for (BookDto book : books) {
                parsedBooks.add(book.toBook());
            }
            return new Student(name, parsedBooks);
        }
    }

    private record BookDto(String title, String author, int pages, int year) {
        private Book toBook() {
            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("У книги не указано название");
            }
            if (author == null || author.isBlank()) {
                throw new IllegalArgumentException("У книги \"" + title + "\" не указан автор");
            }
            return new Book(title, author, pages, year);
        }
    }
}
