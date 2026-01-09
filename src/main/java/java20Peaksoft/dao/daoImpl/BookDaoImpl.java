package java20Peaksoft.dao.daoImpl;

import java20Peaksoft.config.JdbcConfig;
import java20Peaksoft.dao.BookDao;
import java20Peaksoft.models.Author;
import java20Peaksoft.models.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {
    private final Connection connection = JdbcConfig.getConnection();

    @Override
    public void createBook() {
        String sql = """
                create table if not exists books
                (id serial primary key,
                name varchar(255),
                published_year int,
                price int,
                author_id int references authors(id))
                """;
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String saveBook(Book book) {
        String sql = """
                insert into books (name, published_year, price, author_id)
                values(?,?,?,?)
                """;
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, book.getName());
            preparedStatement.setInt(2,book.getPublishedYear() );
            preparedStatement.setInt(3, book.getPrice());
            preparedStatement.setLong(4, book.getAuthorId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return "";
    }

    @Override
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = """
        select * from books
        """;
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            while (resultSet.next()) {
                Book book = new Book();
                book.setId(resultSet.getLong("id"));
                book.setName(resultSet.getString("name"));
                book.setPublishedYear(resultSet.getInt("published_year"));
                book.setPrice(resultSet.getInt("price"));
                book.setAuthorId(resultSet.getLong("author_id"));
                books.add(book);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return books;
    }

    @Override
    public Book getBookById(Long id) {
        Book book = new Book();
        String sql = """
        select * from books
        where id = ?
        """;
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                book = new Book();
                book.setId(resultSet.getLong("id"));
                book.setName(resultSet.getString("name"));
                book.setPublishedYear(resultSet.getInt("published_year"));
                book.setPrice(resultSet.getInt("price"));
                book.setAuthorId(resultSet.getLong("author_id"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return book;
    }

    @Override
    public String updateBook(Long id, Book book) {
        String sql = """
        update books
        set name = ?, published_year = ?, price = ?
        where id = ?
        """;

        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setString(1, book.getName());
            preparedStatement.setInt(2, book.getPublishedYear());
            preparedStatement.setInt(3, book.getPrice());
            preparedStatement.setLong(4, id);
            preparedStatement.executeUpdate();
            return "Book updated successfully";

        } catch (SQLException e) {
            return e.getMessage();
        }
    }

    @Override
    public String deleteBook(Long id) {
        String sql = """
        delete from books
        where id = ?
        """;
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
            return "Book deleted successfully";

        } catch (SQLException e) {
            return e.getMessage();
        }    }

    @Override
    public List<Book> getBooksByAuthorId(Long id) {
        String sql = """
        select * from books
        where author_id = ?
        """;
        List<Book> books = new ArrayList<>();
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) { preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Book book = new Book();
                book.setId(resultSet.getLong("id"));
                book.setName(resultSet.getString("name"));
                book.setPublishedYear(resultSet.getInt("published_year"));
                book.setPrice(resultSet.getInt("price"));
                book.setAuthorId(resultSet.getLong("author_id"));

                books.add(book);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return books;
    }

    @Override
    public List<Book> getBooksByCountry(String country) {
        List<Book> books = new ArrayList<>();
        String sql = """
    select b.id,
           b.name,
           b.published_year,
           b.price,
           b.author_id
    from books b
    join authors a on b.author_id = a.id
    where a.country = ?
""";
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setString(1, country);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Book book = new Book();
                book.setId(resultSet.getLong("id"));
                book.setName(resultSet.getString("name"));
                book.setPublishedYear(resultSet.getInt("published_year"));
                book.setPrice(resultSet.getInt("price"));
                book.setAuthorId(resultSet.getLong("author_id"));

                books.add(book);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return books;
    }
    @Override
    public Book getExpensiveBookByAuthor(Long authorId) {
        Book book = null;
        String sql = """
        select * from books
        where author_id = ?
          and price = (
              select max(price)
              from books
              where author_id = ?
          )
    """;
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setLong(1, authorId);
            preparedStatement.setLong(2, authorId);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                book = new Book();
                book.setId(resultSet.getLong("id"));
                book.setName(resultSet.getString("name"));
                book.setPublishedYear(resultSet.getInt("published_year"));
                book.setPrice(resultSet.getInt("price"));
                book.setAuthorId(resultSet.getLong("author_id"));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return book;
    }


    public int sumPriceAllBooksByAuthor(Long authorId) {
        int summ = 0;

        String sql = """
        select sum(price)
        from books
        where author_id = ?
    """;
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setLong(1, authorId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                summ = resultSet.getInt(1);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return summ;
    }
}
