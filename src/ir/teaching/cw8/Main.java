package ir.teaching.cw8;


import ir.teaching.cw8.domain.User;
import ir.teaching.cw8.repository.UserRepository;
import ir.teaching.cw8.services.UserService;
import ir.teaching.cw8.util.ApplicationContext;

import java.sql.Connection;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter firstname: ");
        String firstname = scanner.nextLine();
        System.out.println("Enter lastname: ");
        String lastname = scanner.nextLine();

        //Connection con = ApplicationContext.getInstance().getConnection();

        UserService userService = ApplicationContext.getInstance().getUserService();

        userService.addNewUser(firstname, lastname);

    }
}
