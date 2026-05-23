package Projects;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

// create user define data type
public class user {
    String Full_Name;
    String Email;
    String PhoneNumber;
    String password;

    // create default constructor
    public user() {
        this.Full_Name = "";
        this.Email = "";
        this.PhoneNumber = "";
        this.password = "";
    }

    // create method for Register
    public void Register(Scanner scanner, PreparedStatement preparedStatement, Connection connection) throws Exception {

        try {
            System.out.print("Enter the name = ");
            this.Full_Name = scanner.next();
            preparedStatement.setString(1, this.Full_Name);

            System.out.print("Enter email = ");
            this.Email = scanner.next();
            preparedStatement.setString(2, this.Email);

            System.out.print("Enter PhoneNumber = ");
            this.PhoneNumber = scanner.next();
            preparedStatement.setString(3, this.PhoneNumber);

            System.out.print("Enter password = ");
            this.password = scanner.next();
            preparedStatement.setString(4, this.password);
            int row = preparedStatement.executeUpdate();

            if (row > 0) {
                connection.commit();
                System.out.println("Registration successfully..");
                System.out.println("*** Welcome to banking system ***");
                System.out.println("\n");
            } else {
                connection.rollback();
                System.out.println("\n");
            }
        } catch (SQLException e) {
            throw new Exception("Already exists.");
        }

    }


    // create method for Login
    public void Login(Scanner scanner, Connection connection) throws SQLException, InterruptedException {
        // sql query
        String fetch = "select PhoneNumber , Email from user where PhoneNumber = ? and Email = ?";
        PreparedStatement pre = connection.prepareStatement(fetch);

        System.out.print("Enter PhoneNumber = ");
        this.PhoneNumber = scanner.next();
        pre.setString(1, this.PhoneNumber);

        System.out.print("Enter email = ");
        this.Email = scanner.next();
        pre.setString(2, this.Email);

        ResultSet rs = pre.executeQuery();

        // taking name from user table
        String FetchName = "select Full_Name from user where PhoneNumber = ?";
        PreparedStatement p = connection.prepareStatement(FetchName);
        p.setString(1, this.PhoneNumber);
        ResultSet rss = p.executeQuery();
        String name = "";
        while (rss.next()) {
            name = rss.getString("Full_Name");
        }

        String Number = "";
        while (rs.next()) {
            Number = rs.getString("PhoneNumber");
            String e = rs.getString("Email");
        }

        if (this.PhoneNumber.equals(Number)) {
            System.out.println("Successfully login..");
            System.out.println("\n");

            System.out.println("1. Open a new bank account");
            System.out.println("2 More detail");
            System.out.println("3. Exit");

            System.out.print("Enter choice = ");
            int choice = scanner.nextInt();

            // create an object of Account
            Account account = new Account();

            switch (choice) {
                case 1:
                    account.OpenAccount(scanner, connection, name , Number);
                    break;

                case 2:
                    AccountDetail Detail = new AccountDetail(scanner, connection, name);
                    break;

                case 3:
                    account.Exit();
                    break;

                default:
                    System.out.println("Invalid choice...");
                    break;
            }

        } else System.out.println("\n* User is not register with this data..\n * Please first register then LogIn..");

    }

    // create method for exit
    public void Exit() throws InterruptedException {
        try {
            System.out.print("Successfully exit");
            for (int i = 0; i < 3; i++) {
                System.out.print(".");
                Thread.sleep(450);
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
