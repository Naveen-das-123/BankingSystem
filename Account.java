package Projects;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Account {
    String FullName;
    double InitialAmount;
    String SecurityPin;


    // create default constructor
    public Account() {
        this.FullName = "";
        this.InitialAmount = 0;
        this.SecurityPin = "";
    }

    // create method for Account opening
    public void OpenAccount(Scanner scanner, Connection connection, String name , String number) throws SQLException {
        // check , Does account exist already.
        String FetchName = "select FullName from account where FullName = ?";
        PreparedStatement pn = connection.prepareStatement(FetchName);
        pn.setString(1, name);
        ResultSet res = pn.executeQuery();
        String naam = "";
        while (res.next()) {
            naam = res.getString("FullName");
        }
        if (naam.equals(name)) {
            System.out.println("Account exist already..\n\n");
            return;
        }

        // Create an account
        String InsertData = "insert into Account (FullName , InitialAmount , SecurityPin) values (? , ? ,?)";
        PreparedStatement pr = connection.prepareStatement(InsertData);

        boolean flag = true;
        System.out.print("Enter name = ");
        this.FullName = scanner.next();
        if (name.equals(this.FullName)) {
            pr.setString(1, this.FullName);
        } else {
            System.out.println("Name is wrong. It does not match to Registration name..");
            while (flag) {
                System.out.print("Enter the correct name = ");
                this.FullName = scanner.next();

                if (name.equals(this.FullName)) {
                    pr.setString(1, this.FullName);
                    flag = false;
                } else System.out.println("Name is wrong. It does not match to Registration name..");

            }
        }

        System.out.print("Enter the initial amount = ");
        this.InitialAmount = scanner.nextDouble();
        pr.setDouble(2, this.InitialAmount);

        System.out.print("Enter four digit security pin = ");
        this.SecurityPin = scanner.next();
        pr.setString(3, this.SecurityPin);


        int RowData = pr.executeUpdate();
        if (RowData > 0) {
            connection.commit();

            String FetchAccountNumber = "select AccountNumber from Account where FullName = ?";
            PreparedStatement FetchPre = connection.prepareStatement(FetchAccountNumber);
            FetchPre.setString(1, this.FullName);
            ResultSet resultSet = FetchPre.executeQuery();

            while (resultSet.next()) {
                String AccountNumber = resultSet.getString("AccountNumber");
                System.out.println("Account created successfully..");
                System.out.println("Your AccountNumber is = " + AccountNumber);
                System.out.println("\n");
                // Object creation of new file.
                AccountDetail Detail = new AccountDetail(scanner, connection, name);

            }
        } else {
            connection.rollback();
            System.out.println("Something is wrong..");
        }


    }

    // crate method for exit
    public void Exit() throws InterruptedException {
        System.out.print("Successfully exit");
        for (int i = 1; i <= 3; i++) {
            Thread.sleep(450);
            System.out.print(".");
        }
        System.out.println("\n");
        return;
    }


}
