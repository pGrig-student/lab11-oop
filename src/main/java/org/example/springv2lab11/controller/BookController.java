package org.example.springv2lab11.controller;

import lombok.RequiredArgsConstructor;
import org.example.springv2lab11.entity.Book;
import org.example.springv2lab11.service.BookService;
import org.example.springv2lab11.view.Printer;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class BookController {

    private final BookService service;
    private final Printer printer;

    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printer.printMenu();

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch(NumberFormatException e) {
                printer.printError("Будь ласка, введіть число!");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    printer.printPrompt("Введіть ім'я або частину імені автора: ");
                    printer.printBooks(service.getBooksByAuthor(scanner.nextLine()));
                }
                case 2 -> {
                    printer.printPrompt("Введіть назву або частину назви видавництва: ");
                    printer.printBooks(service.getBooksByPublisher(scanner.nextLine()));
                }
                case 3 -> {
                    printer.printPrompt("Введіть граничний рік (точний збіг): ");
                    int year = Integer.parseInt(scanner.nextLine());
                    printer.printPrompt("Введіть мінімальну к-сть сторінок (більше за): ");
                    int pages = Integer.parseInt(scanner.nextLine());
                    printer.printBooks(service.getBooksByYearAndPages(year, pages));
                }
                case 4 -> {
                    printer.printMessage("Список найдорожчих книг:");
                    printer.printBooks(service.getMostExpensiveBooks());
                }
                case 5 -> printer.printBooks(service.getAllBooks());
                case 6, 7, 8, 9 ->
                        printer.printMessage("Ця функція вимкнена: дані тепер надійно зберігаються у базі даних H2.");
                case 10 -> {
                    printer.printPrompt("Введіть жанр: ");
                    printer.printMessage("Список книг указаного жанру, упорядкований за роком видання:");
                    printer.printBooks(service.getBooksByGenreSorted(scanner.nextLine()));
                }
                case 11 -> {
                    printer.printPrompt("Введіть назву книги рік якої та жанр ви хочете вивести: ");
                    printer.printGenreAndYear(service.checkBook(scanner.nextLine()));
                }
                case 12 -> addBook(scanner);
                case 13 -> deleteBook(scanner);
                case 14 -> {
                    printer.printMessage("Вивести за жанром відсортований по автору:");
                    printer.printBookMapByGenre(service.getBooksByGenre());
                }
                case 15 -> {
                    printer.printMessage("Вивести кількість книг за видавництвом:");
                    printer.printCountBooksMapByPublisher(service.getCountBooksByPublisher());
                }
                case 0 -> {
                    printer.printMessage("Роботу завершено.");
                    running = false;
                }
                default -> printer.printError("Невідома опція, спробуйте ще раз.");
            }
        }
    }

    private void addBook(Scanner scanner) {
        printer.printMessage("--- Додавання нової книги ---");
        try {
            Book b = new Book();
            printer.printPrompt("Назва: "); b.setTitle(scanner.nextLine());
            printer.printPrompt("Автор: "); b.setAuthor(scanner.nextLine());
            printer.printPrompt("Видавництво: "); b.setPublisher(scanner.nextLine());
            printer.printPrompt("Рік видання: "); b.setYear(Integer.parseInt(scanner.nextLine()));
            printer.printPrompt("Кількість сторінок: "); b.setPageCount(Integer.parseInt(scanner.nextLine()));
            printer.printPrompt("Ціна: "); b.setPrice(Double.parseDouble(scanner.nextLine()));
            printer.printPrompt("Жанр: "); b.setGenre(scanner.nextLine());

            if (service.addBook(b)) {
                printer.printMessage("✅ Книгу успішно додано в базу! (ID призначено автоматично)");
            } else {
                printer.printError("Ціна не може бути від'ємною!");
            }
        } catch (Exception e) {
            printer.printError("Помилка вводу даних. Перевірте типи даних (наприклад, ціна або сторінки)!");
        }
    }

    private void deleteBook(Scanner scanner) {
        printer.printPrompt("Введіть ID книги для видалення: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            if (service.deleteBook(id)) {
                printer.printMessage("✅ Книгу з ID " + id + " видалено.");
            } else {
                printer.printError("Книгу з таким ID не знайдено!");
            }
        } catch (NumberFormatException e) {
            printer.printError("Некоректний ID!");
        }
    }
}