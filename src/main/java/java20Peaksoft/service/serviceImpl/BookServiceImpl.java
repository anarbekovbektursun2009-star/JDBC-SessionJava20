package java20Peaksoft.service.serviceImpl;

import java20Peaksoft.dao.BookDao;
import java20Peaksoft.dao.daoImpl.BookDaoImpl;
import java20Peaksoft.models.Book;
import java20Peaksoft.service.BookService;

import java.util.List;

public class BookServiceImpl implements BookService {
    private final BookDao bookDao = new BookDaoImpl();

    @Override
    public void createBook() {
        bookDao.createBook();
    }

    @Override
    public String saveBook(Book book) {
        return bookDao.saveBook(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookDao.getAllBooks();
    }

    @Override
    public Book getBookById(Long id) {
        return bookDao.getBookById(id);
    }

    @Override
    public String updateBook(Long id, Book book) {
        return bookDao.updateBook(id, book);
    }

    @Override
    public String deleteBook(Long id) {
        return bookDao.deleteBook(id);
    }

    @Override
    public List<Book> getBooksByAuthorId(Long id) {
        return bookDao.getBooksByAuthorId(id);
    }

    @Override
    public List<Book> getBooksByCountry(String country) {
        return bookDao.getBooksByCountry(country);
    }

    @Override
    public Book getExpensiveBookByAuthor(Long authorId) {
        return bookDao.getExpensiveBookByAuthor(authorId);
    }

    @Override
    public int sumPriceAllBooksByAuthor(Long authorId) {
        return bookDao.sumPriceAllBooksByAuthor(authorId);
    }
}
