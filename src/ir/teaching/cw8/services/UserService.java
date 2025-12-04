package ir.teaching.cw8.services;

import ir.teaching.cw8.domain.User;
import ir.teaching.cw8.repository.UserRepository;
import ir.teaching.cw8.repository.UserRepositoryImpl;
import ir.teaching.cw8.util.ApplicationContext;

public class UserService {

    private UserRepository userRepository; // = ApplicationContext.getInstance().getUserRepository();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void addNewUser(String firstName, String lastName) {
        User user = new User(firstName, lastName);
        userRepository.save(user);
        //System.out.println(user.getId());
    }

}
