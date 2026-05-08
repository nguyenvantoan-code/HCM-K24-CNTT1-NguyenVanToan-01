package com.re.hackathong.repository;

import com.re.hackathong.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {

    private final List<Book> books = new ArrayList<>();
    private Long idAuto = 1L;

    public List<Book> findAll() {
        return books;
    }

    public void save(Book book) {
        if (book.getId() == null) {
            book.setId(idAuto++);
            books.add(book);
        } else {
            boolean found = false;
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getId().equals(book.getId())) {
                    books.set(i, book);
                    found = true;
                    break;
                }
            }
            if (!found) {
                books.add(book);
                if (book.getId() >= idAuto) {
                    idAuto = book.getId() + 1;
                }
            }
        }
    }

    public Book findById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void delete(Long id) {
        books.removeIf(b -> b.getId().equals(id));
    }

    public List<Book> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return books;

        String key = keyword.toLowerCase();

        return books.stream()
                .filter(b ->
                        b.getTitle().toLowerCase().contains(key)
                                || b.getAuthor().toLowerCase().contains(key)
                )
                .toList();
    }
}