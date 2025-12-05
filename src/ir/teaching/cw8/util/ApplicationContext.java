package ir.teaching.cw8.util;

import ir.teaching.cw8.domain.Address;
import ir.teaching.cw8.repository.AddressRepository;
import ir.teaching.cw8.repository.AddressRepositoryImpl;
import ir.teaching.cw8.repository.UserRepository;
import ir.teaching.cw8.repository.UserRepositoryImpl;
import ir.teaching.cw8.services.AddressService;
import ir.teaching.cw8.services.UserService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ApplicationContext {

    private static ApplicationContext CTX;

    private Connection connection;

    private UserRepository userRepository;

    private AddressRepository addressRepository;

    private UserService userService;

    private AddressService addressService;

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
    public AddressRepository getAddressRepository(){
        if (addressRepository==null){
            addressRepository=new AddressRepositoryImpl();
        }
        return addressRepository;
    }
    public AddressService addressService(){
        if(addressService==null){
            addressService=new AddressService(getAddressRepository());
        }
        return addressService;
    }

    private final static String URL = "jdbc:postgresql://localhost:5432/cw9";
    private final static String USERNAME = "postgres";
    private final static String PASSWORD = "12345678";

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
