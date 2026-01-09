package java20Peaksoft.service.serviceImpl;

import java20Peaksoft.dao.AuthorDao;
import java20Peaksoft.dao.daoImpl.AuthorDaoImpl;
import java20Peaksoft.models.Author;
import java20Peaksoft.service.AuthorService;

import java.util.List;

public class AuthorServiceImpl implements AuthorService {
    private final AuthorDao authorDao = new AuthorDaoImpl();
    @Override
    public boolean createTable() {
        return authorDao.createTable();
    }

    @Override
    public void dropTable() {

    }

    @Override
    public void clearTable() {

    }

    @Override
    public String createAuthor(Author author) {
        return authorDao.createAuthor(author);
    }

    @Override
    public List<Author> getAllAuthors() {
        return authorDao.getAllAuthors();
    }

    @Override
    public Author getAuthorById(Long id) {
        return authorDao.getAuthorById(id);
    }

    @Override
    public String updateAuthor(Long id, Author author) {
        return authorDao.updateAuthor(id, author);
    }

    @Override
    public String deleteAuthor(Long id) {
        return authorDao.deleteAuthor(id);
    }

    @Override
    public List<Author> sortByBirthDate(String order) {
        return authorDao.sortByBirthDate(order);
    }

    @Override
    public List<Author> groupByCountry() {
        return authorDao.groupByCountry();
    }
}
