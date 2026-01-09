package java20Peaksoft.service;

import java20Peaksoft.models.Author;

import java.util.List;

public interface AuthorService {
    // TODO Method for table
    boolean createTable();
    void dropTable();
    void clearTable();

    // TODO CRUD
    String createAuthor(Author author);
    List<Author> getAllAuthors();
    Author getAuthorById(Long id);
    String updateAuthor(Long id,Author author);
    String deleteAuthor(Long id);

    List<Author> sortByBirthDate(String order);
    List<Author> groupByCountry();
}
