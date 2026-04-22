package org.example.springv2lab11.view;

import org.example.springv2lab11.entity.Book;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class Printer {

    public List<Book> printBooks(List<Book> books) {
        for (Book book : books) {
            System.out.println(book);
        }
        return books;
    }

    public void printGenreAndYear(List<Book> books) {
        if (books.isEmpty()) {
            printMessage("Книг з такою назвою не знайдено.");
            return;
        }
        for (Book book : books) {
            System.out.println("Назва: '" + book.getTitle() +
                    "' | Жанр: " + book.getGenre() +
                    " | Рік видання: " + book.getYear());
        }
    }

    public void printBookMapByGenre(Map<String, List<Book>> books) {
        for (Map.Entry<String, List<Book>> entry : books.entrySet()) {
            System.out.println(entry.getKey());
            for (Book book : entry.getValue()) {
                System.out.println("    " + book);
            }
        }
    }

    public void printCountBooksMapByPublisher(Map<String, Long> books) {
        for (Map.Entry<String, Long> entry : books.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printPrompt(String message) {
        System.out.print(message);
    }

    public void printError(String errorMessage) {
        System.err.println("ПОМИЛКА: " + errorMessage);
    }

    public void printMenu() {
        System.out.print("""
                
                --- ГОЛОВНЕ МЕНЮ ---
                1. Знайти книги за автором
                2. Знайти книги за видавництвом
                3. Знайти книги (до року X та >= Y сторінок)
                4. Показати найдорожчі книги
                5. Показати всі книги
                10. Показати список книг указаного жанру, упорядкований за роком видання
                11. Перевірити, чи є задана книга у списку
                12. Додати нову книгу
                13. Видалити книгу за ID
                14. Вивести список книг за жанрами (Map)
                15. Вивести кількість книг за видавництвами (Map)
                0. Вихід
                Введіть номер дії:\s""");
    }
}