package ir.teaching.cw8.repository;

import ir.teaching.cw8.domain.User;

import java.util.ArrayList;
import java.util.List;

public class InMemoryUserRepository implements  UserRepository {

    private List<User> users = new ArrayList<>();

    @Override
    public void save(User user) {
        users.add(user);
    }

    @Override
    public User findUserById(Integer id) {
        return null;
    }
}
