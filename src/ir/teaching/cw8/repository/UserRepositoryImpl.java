package ir.teaching.cw8.repository;

import ir.teaching.cw8.domain.User;
import ir.teaching.cw8.util.ApplicationContext;

import java.sql.*;

public class UserRepositoryImpl implements UserRepository{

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
            if (result.next())
            {
                user.setId(result.getLong(1));
            }

        } catch (SQLException e) {
            //throw new RuntimeException("Can not save new user: " , e);
            System.out.println("Error in Inserting user! " + e.getMessage() );
        }

    }
}
