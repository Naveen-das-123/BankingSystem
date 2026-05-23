package Projects;

import java.sql.*;
import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Banking_System {
    public static void main(String[] args) throws Exception {
        final String url = "jdbc:mysql://127.0.0.1:3306/Banking_System";
        final String name = "root";
        final String password = "naveen@123";

        // load driver class
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // load connection
        try {
            Scanner scanner = new Scanner(System.in);
            Connection connection = DriverManager.getConnection(url, name, password);
            // remove automatic save
            connection.setAutoCommit(false);
            // sql query
            String query = "insert into user (Full_Name , Email, PhoneNumber, UserPassword) values (? , ? , ? , ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            // create object of user class
            user user = new user();
            while (true) {
                System.out.println("1 Register");
                System.out.println("2 Login");
                System.out.println("3 Exit");

                System.out.print("Enter your choice = ");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        user.Register(scanner, preparedStatement, connection);
                        break;

                    case 2:
                        user.Login(scanner, connection);
                        break;

                    case 3:
                        user.Exit();
                        preparedStatement.close();
                        connection.close();
                        return;

                    default:
                        System.out.println("Invalid choice..");
                        break;
                }
            }


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


    }
}
