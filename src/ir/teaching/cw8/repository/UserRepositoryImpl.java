package ir.teaching.cw8.repository;

import ir.teaching.cw8.domain.User;
import ir.teaching.cw8.exceptions.DataNotFoundException;
import ir.teaching.cw8.util.ApplicationContext;

import java.sql.*;

public class UserRepositoryImpl implements UserRepository {

    private final Connection connection = ApplicationContext.getInstance().getConnection();


    @Override
    public void save(User user) {

        String sql = "INSERT INTO users (firstname, lastname) VALUES (? , ?)";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, user.getFirstName());
            preparedStatement.setString(2, user.getLastName());

            preparedStatement.executeUpdate();

            ResultSet result = preparedStatement.getGeneratedKeys();
            if (result.next()) {
                user.setId(result.getInt(1));
            }

        } catch (SQLException e) {
            //throw new RuntimeException("Can not save new user: " , e);
            System.out.println("Error in Inserting user! " + e.getMessage());
        }

    }

    @Override
    public User findUserById(Integer id) {
        String sql = "select * from users where id = ?";
        try {
            PreparedStatement pr = connection.prepareStatement(sql);
            pr.setInt(1, id);
            ResultSet rs = pr.executeQuery();
            if (rs.next()) {
                return new User(rs.getInt("id"),
                        rs.getString("firstname"),
                        rs.getString("lastname"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        throw new DataNotFoundException("No user found with id:" + id);
    }
}
