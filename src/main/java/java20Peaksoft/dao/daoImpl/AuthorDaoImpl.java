package java20Peaksoft.dao.daoImpl;

import java20Peaksoft.config.JdbcConfig;
import java20Peaksoft.dao.AuthorDao;
import java20Peaksoft.models.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class AuthorDaoImpl implements AuthorDao {

    private final Connection connection= JdbcConfig.getConnection();

    @Override
    public boolean createTable() {
        String sql= """
         CREATE TABLE IF NOT EXISTS authors(
        id SERIAL PRIMARY KEY,
        first_name varchar(255),
        last_name varchar(255),
        email varchar(255),
        country varchar(255),
        date_of_birth date)
        """;

        try(Statement statement = connection.createStatement()){
            statement.executeUpdate(sql);
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public void dropTable() {

    }

    @Override
    public void clearTable() {

    }

    @Override
    public String createAuthor(Author author) {
        String sql = """
                insert into authors (first_name,last_name,email,country,date_of_birth)
                values (?,?,?,?,?)
                """;
        try{
            PreparedStatement preparedStatement = JdbcConfig.getConnection().prepareStatement(sql);
            preparedStatement.setString(1,author.getFirstName());
            preparedStatement.setString(2,author.getLastName());
            preparedStatement.setString(3,author.getEmail());
            preparedStatement.setString(4,author.getCountry());
            preparedStatement.setDate(5, Date.valueOf(author.getDateOfBirth()));
            preparedStatement.executeUpdate();
            return "Successfully saved!";
        }catch (SQLException e){
            return e.getMessage();
        }
    }

    @Override
    public List<Author> getAllAuthors() {

        String sql = """
            select * from authors
            """;

        List<Author> authors = new ArrayList<>();

        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet resultSet = ps.executeQuery()
        ) {
            while (resultSet.next()) {
                Author author = new Author();
                author.setId(resultSet.getLong("id"));
                author.setFirstName(resultSet.getString("first_name"));
                author.setLastName(resultSet.getString("last_name"));
                author.setEmail(resultSet.getString("email"));
                author.setCountry(resultSet.getString("country"));
                Date sqlDate = resultSet.getDate("date_of_birth");
                if (sqlDate!= null) {
                    author.setDateOfBirth(sqlDate.toLocalDate());
                }

                authors.add(author);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return authors;
    }

    @Override
    public Author getAuthorById(Long id) {
        String sql = "select * from authors where id = ?";
        Author author = new Author();
        try{
            PreparedStatement preparedStatement = JdbcConfig.getConnection().prepareStatement(sql);
            preparedStatement.setLong(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                author.setId(resultSet.getLong("id"));
                author.setFirstName(resultSet.getString("first_name"));
                author.setLastName(resultSet.getString("last_name"));
                author.setEmail(resultSet.getString("email"));
                author.setCountry(resultSet.getString("country"));
                author.setDateOfBirth(resultSet.getDate("date_of_birth").toLocalDate());
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return author;
    }

    @Override
    public String updateAuthor(Long id, Author author) {
        String sql = """
        update authors
        set first_name     = ?,
            last_name      = ?,
            email          = ?,
            country        = ?,
            date_of_birth  = ?
        where id = ?
        """;
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setString(1, author.getFirstName());
            preparedStatement.setString(2, author.getLastName());
            preparedStatement.setString(3, author.getEmail());
            preparedStatement.setString(4, author.getCountry());
            preparedStatement.setDate(5, Date.valueOf(author.getDateOfBirth()));
            preparedStatement.setLong(6, id);
            int updated = preparedStatement.executeUpdate();

            if (updated==0) {
                return "Author with id " + id + " not found";
            }
            return "Author updated successfully";

        } catch (SQLException e) {
            return e.getMessage();
        }
    }


    @Override
    public String deleteAuthor(Long id) {
        String sql = """
        delete from authors
        where id = ?
        """;
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
            return "Author deleted successfully";

        } catch (SQLException e) {
            return e.getMessage();
        }
    }

    @Override
    public List<Author> sortByBirthDate(String ascOrDesc) {
        List<Author> authors = new ArrayList<>();
        String order = "asc".equalsIgnoreCase(ascOrDesc) ? "ASC" : "DESC";

        String sql = """
        select * from authors
        order by date_of_birth""" +' '+ order;

        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            while (resultSet.next()) {
                Author author = new Author();
                author.setId(resultSet.getLong("id"));
                author.setFirstName(resultSet.getString("first_name"));
                author.setLastName(resultSet.getString("last_name"));
                author.setEmail(resultSet.getString("email"));
                author.setCountry(resultSet.getString("country"));
                Date date = resultSet.getDate("date_of_birth");
                if (date != null) author.setDateOfBirth(date.toLocalDate());
                authors.add(author);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return authors;
    }



    @Override
    public List<Author> groupByCountry() {
        List<Author> authors = new ArrayList<>();
        String sql = """
        select * from authors
        group by id, first_name, last_name, email, country, date_of_birth
        order by country
        """;
        try (
                Connection connection = JdbcConfig.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            while (resultSet.next()) {
                Author author = new Author();
                author.setId(resultSet.getLong("id"));
                author.setFirstName(resultSet.getString("first_name"));
                author.setLastName(resultSet.getString("last_name"));
                author.setEmail(resultSet.getString("email"));
                author.setCountry(resultSet.getString("country"));
                Date date = resultSet.getDate("date_of_birth");
                if (date != null) author.setDateOfBirth(date.toLocalDate());

                authors.add(author);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return authors;
    }


}
