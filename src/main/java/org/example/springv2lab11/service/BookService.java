package org.example.springv2lab11.service;

import lombok.RequiredArgsConstructor;
import org.example.springv2lab11.entity.Book;
import org.example.springv2lab11.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    public boolean addBook(Book book) {
        if (book.getPrice() < 0) {
            return false;
        }
        repository.save(book);
        return true;
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public boolean deleteBook(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Book> getBooksByAuthor(String author) {
        return repository.findByAuthorIgnoreCase(author);
    }

    public List<Book> getBooksByPublisher(String publisher) {
        return repository.findByPublisherIgnoreCase(publisher);
    }

    public List<Book> getBooksByYearAndPages(int year, int minPages) {
        return repository.findByYearAndPageCountGreaterThan(year, minPages);
    }

    public List<Book> getMostExpensiveBooks() {
        return repository.findMostExpensiveBooks();
    }

    public List<Book> getBooksByGenreSorted(String genre) {
        return repository.findByGenreIgnoreCaseOrderByYearAscTitleAsc(genre);
    }

    public List<Book> checkBook(String title) {
        return repository.findByTitleIgnoreCase(title);
    }

    public Map<String, List<Book>> getBooksByGenre() {
        return repository.findAll().stream()
                .sorted(Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.groupingBy(Book::getGenre));
    }

    public Map<String, Long> getCountBooksByPublisher() {
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(Book::getPublisher, Collectors.counting()));
    }
}