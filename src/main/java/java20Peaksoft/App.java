package java20Peaksoft;

import java20Peaksoft.models.Author;
import java20Peaksoft.models.Book;
import java20Peaksoft.service.AuthorService;
import java20Peaksoft.service.BookService;
import java20Peaksoft.service.serviceImpl.AuthorServiceImpl;
import java20Peaksoft.service.serviceImpl.BookServiceImpl;

import java.time.LocalDate;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ){
        AuthorService authorService = new AuthorServiceImpl();
        BookService bookService = new BookServiceImpl();
//        TODO AUTHOR
//        authorService.createTable();
//          TODO CREATE
//       authorService.createAuthor(new Author("J.Kkjndsfjklvfd","Rowlfdxvmcnvng","rowvfcdvcvcxvling@gmail.com","YZ",LocalDate.of(1965,2,7)));
//          TODO GET BY ID
//        System.out.println(authorService.getAuthorById(1L));
//          TODO GET ALL
//        System.out.println(authorService.getAllAuthors());
//          TODO UPDATE
//        authorService.updateAuthor(2L,new Author("Test","TestLastName","test@gmail.com","KG",LocalDate.of(2000,1,1)));
//          TODO DELETE
//        System.out.println(authorService.deleteAuthor(1L));
//          TODO GROUPBYAGE
//        System.out.println(authorService.sortByBirthDate("desc"));
//          TODO GROUPBYCOUNTRY
//        System.out.println(authorService.groupByCountry());


//        TODO BOOKS
//        TODO CREATE TABLE BOOKS
//        bookService.createBook();
//        TODO CREATE BOOK
//       System.out.println(bookService.saveBook(new Book("Harry Potter 3",2000,2313,5L)));
//        TODO GET ALL BOOKS
//        System.out.println(bookService.getAllBooks());
//        TODO GET BOOK BY ID
//        System.out.println(bookService.getBookById(5L));
//        TODO UPDATE BOOK BY ID
//        System.out.println(bookService.updateBook(1L, new Book("QSXA",2009,12432)));
//        TODO DELETE BOOK BY ID
//        System.out.println(bookService.deleteBook(1L));
//        TODO GET BY AUTHOR ID
//        System.out.println(bookService.getBooksByAuthorId(5L));
//        TODO GET BY AUTHOR COUNTRY
//        System.out.println(bookService.getBooksByCountry("KG"));
//        TODO GET EXPENSIVE BOOK BY AUTHOR ID
//        System.out.println(bookService.getExpensiveBookByAuthor(5L));
//        TODO GET MAX PRICE ALL BOOKS BY AUTHOR ID
//        System.out.println(bookService.sumPriceAllBooksByAuthor(5L));



    }
}
