package ir.teaching.cw8.util;

import ir.teaching.cw8.repository.UserRepository;
import ir.teaching.cw8.repository.UserRepositoryImpl;
import ir.teaching.cw8.services.UserService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ApplicationContext {

    private static ApplicationContext CTX;

    private Connection connection;

    private UserRepository userRepository;

    private UserService userService;

    public UserService getUserService() {
        if (userService == null) {
            userService = new UserService(getUserRepository());
        }
        return userService;
    }

    public UserRepository getUserRepository() {
        if (userRepository == null) {
            userRepository = new UserRepositoryImpl();
        }
        return userRepository;
    }

    private final static String URL = "jdbc:postgresql://localhost:5432/postgres";
    private final static String USERNAME = "postgres";
    private final static String PASSWORD = "123";

    private ApplicationContext(){}

    public static ApplicationContext getInstance() {
        if (CTX == null) {
            CTX = new ApplicationContext();
        }
        return CTX;
    }

    public Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(
                        URL,
                        USERNAME,
                        PASSWORD
                );
            } catch (SQLException e) {
                System.out.println("Error in creating connection! " + e.getMessage() );
            }
        }
        return connection;
    }
}
