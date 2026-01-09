package java20Peaksoft.dao;

import java20Peaksoft.models.Book;

import java.util.List;

public interface BookDao {
    void createBook();
    //    CRUD
    String saveBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(Long id);
    String updateBook(Long id,Book book);
    String deleteBook(Long id);
//    Dop methods
    List<Book> getBooksByAuthorId(Long id);
//    country KG ga barabar bolgon authorlordyn kitepterin alyp chykkyla
    List<Book> getBooksByCountry(String country);
//    en kymbat kitepti authorynyn aty menen chygar
    Book getExpensiveBookByAuthor(Long authorId);
//    authordun kitepterinin obshii summasyn chygar
    int sumPriceAllBooksByAuthor(Long authorId);
}
