package ir.teaching.cw8.repository;

import ir.teaching.cw8.domain.User;

import java.sql.SQLException;

public interface UserRepository {

    void save (User user);

    User findUserById(Integer id) ;



}
