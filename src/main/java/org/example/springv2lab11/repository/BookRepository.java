package org.example.springv2lab11.repository;

import org.example.springv2lab11.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByTitleIgnoreCase(String title);
    List<Book> findByAuthorIgnoreCase(String author);
    List<Book> findByPublisherIgnoreCase(String publisher);

    List<Book> findByYearAndPageCountGreaterThan(int year, int pageCount);

    @Query("SELECT b FROM Book b WHERE b.price = (SELECT MAX(b2.price) FROM Book b2)")
    List<Book> findMostExpensiveBooks();

    List<Book> findByGenreIgnoreCaseOrderByYearAscTitleAsc(String genre);
}