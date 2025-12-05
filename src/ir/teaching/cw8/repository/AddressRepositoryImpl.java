package ir.teaching.cw8.repository;

import ir.teaching.cw8.domain.Address;
import ir.teaching.cw8.domain.User;
import ir.teaching.cw8.exceptions.DataNotFoundException;
import ir.teaching.cw8.util.ApplicationContext;

import java.sql.*;

public class AddressRepositoryImpl implements AddressRepository {

    private final Connection connection = ApplicationContext.getInstance().getConnection();

    @Override
    public void save(Address address) {

        String sql = "INSERT INTO address (city, postal_code, neighborhood , user_id) VALUES (? , ?, ? , ?)";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            preparedStatement.setString(1, address.getCity());
            preparedStatement.setString(2, address.getPostalCode());
            preparedStatement.setString(3, address.getNeighborhood());
            preparedStatement.setInt(4, address.getUser().getId());

            preparedStatement.executeUpdate();

            ResultSet result = preparedStatement.getGeneratedKeys();
            if (result.next()) {
                address.setId(result.getInt(1));
            }

        } catch (SQLException e) {
            //throw new RuntimeException("Can not save new user: " , e);
            System.out.println("Error in Inserting Address! " + e.getMessage());
        }

    }

    @Override
    public Address findById(Integer id) {
        String sql = "select * from address join users on users.id = address.user_id where address.id=?";
        try {
            PreparedStatement pr = connection.prepareStatement(sql);
            pr.setInt(1, id);
            ResultSet rs = pr.executeQuery();

            if (rs.next()) {
                User user = new User(
                        rs.getInt("id"),
                        rs.getString("firstname"),
                        rs.getString("lastname")
                );
                return new Address(rs.getInt("id"),
                        rs.getString("city"),
                        rs.getString("postal_code"),
                        rs.getString("neighborhood")
                        , user);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        throw new DataNotFoundException("No address found with id:" + id);
    }
}
