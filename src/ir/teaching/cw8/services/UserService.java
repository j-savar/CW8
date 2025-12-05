package ir.teaching.cw8.services;

import ir.teaching.cw8.DTO.UserRegistrationDto;
import ir.teaching.cw8.domain.Address;
import ir.teaching.cw8.domain.User;
import ir.teaching.cw8.exceptions.DataNotFoundException;
import ir.teaching.cw8.repository.AddressRepository;
import ir.teaching.cw8.repository.UserRepository;
import ir.teaching.cw8.repository.UserRepositoryImpl;
import ir.teaching.cw8.util.ApplicationContext;

import java.sql.Connection;
import java.sql.SQLException;

public class UserService {


    private AddressRepository addRepo;
    private UserRepository userRepository; // = ApplicationContext.getInstance().getUserRepository();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public void addNewUser(UserRegistrationDto userDto) {
        Connection conn = ApplicationContext.getInstance().getConnection();
        try {
            conn.setAutoCommit(false);
            User user = new User(userDto.getFirstName(), userDto.getLastName());
            userRepository.save(user);
            Address address = new Address(userDto.getCity(), "postal", userDto.getNeighborhood(), user);
            addRepo.save(address);
            conn.commit();
        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            throw new RuntimeException(e);

        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }

        //System.out.println(user.getId());
    }

    public User findUser(Integer id) {
        return userRepository.findUserById(id);
    }


}
