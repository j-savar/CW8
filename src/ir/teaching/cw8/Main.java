package ir.teaching.cw8;


import ir.teaching.cw8.domain.User;
import ir.teaching.cw8.repository.UserRepository;
import ir.teaching.cw8.services.AddressService;
import ir.teaching.cw8.services.UserService;
import ir.teaching.cw8.util.ApplicationContext;

import java.sql.Connection;
import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter firstname: ");
//        String firstname = scanner.nextLine();
//        System.out.println("Enter lastname: ");
//        String lastname = scanner.nextLine();

        //Connection con = ApplicationContext.getInstance().getConnection();

        UserService userService = ApplicationContext.getInstance().getUserService();
//
//        userService.addNewUser(firstname, lastname);



//       userService.addNewUser("Sahar","Salehi");
        AddressService addSc=ApplicationContext.getInstance().addressService();
       UserRepository userRepo= ApplicationContext.getInstance().getUserRepository();
//       User user2=userService.findUser(2);
//       System.out.println(user2);

//        addSc.addNewAddress("Tehran","13886","tehransar",userService.findUser(2));

        addSc.findAddressById(2);
       System.out.println( addSc.findAddressById(2));


    }
}
