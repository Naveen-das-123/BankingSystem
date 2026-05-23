package Projects;

import java.security.Security;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.PropertyResourceBundle;
import java.util.Scanner;

public class AccountDetail {

    // parameter constructor
    public AccountDetail(Scanner scanner, Connection connection, String name) throws SQLException {
        // find out authentic SecurityPin
        String FetchSecurityPin = "select SecurityPin from Account where FullName = ?";
        PreparedStatement preSec = connection.prepareStatement(FetchSecurityPin);
        preSec.setString(1, name);
        ResultSet ResultSet = preSec.executeQuery();
        String securityPin = "";
        while (ResultSet.next()) {
            securityPin = ResultSet.getString("SecurityPin");
        }

        boolean flag = true;
        while (flag) {

            System.out.println("1. Debit money");
            System.out.println("2. Credit money");
            System.out.println("3. Transfer money");
            System.out.println("4. Check balance");
            System.out.println("5. Log out");
            System.out.print("Enter your choice = ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    DebitMoney(scanner, connection, name, securityPin);
                    break;

                case 2:
                    CreditMoney(scanner, connection, name, securityPin);
                    break;

                case 3:
                    TransferMoney(scanner, connection, name, securityPin);
                    break;

                case 4:
                    CheckBalance(scanner, connection, name, securityPin);
                    break;

                case 5:
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid choice..");
                    break;
            }
        }
    }
    // Create function
    void DebitMoney(Scanner scanner, Connection connection, String name, String securityPin) throws SQLException {
        System.out.print("Enter the amount = ");
        double amount = scanner.nextDouble();

        String debitmoney = "update  account set InitialAmount = InitialAmount -? where SecurityPin = ?";
        PreparedStatement p = connection.prepareStatement(debitmoney);
        System.out.print("Enter the SecurityPin = ");
        String Secure = scanner.next();

        if (securityPin.equals(Secure)) {
            p.setDouble(1, amount);
            p.setString(2, Secure);
            int row = p.executeUpdate();
            if (row > 0) {
                connection.commit();
                System.out.println("Successfully DebitMoney = " + amount + " rupay");
            } else {
                connection.rollback();
                System.out.println("Not DebitMoney..");
                System.out.println("Please check data and try again..");
            }
        } else {
            System.out.println("Invalid SecurityPin..");
        }

    }

    void CreditMoney(Scanner scanner, Connection connection, String name, String securityPin) throws SQLException {
        System.out.print("Enter the amount = ");
        double amount = scanner.nextDouble();

        String creditmoney = "update  account set InitialAmount = InitialAmount +? where SecurityPin = ?";
        PreparedStatement pp = connection.prepareStatement(creditmoney);
        System.out.print("Enter the SecurityPin = ");
        String Secure = scanner.next();

        if (securityPin.equals(Secure)) {
            pp.setDouble(1, amount);
            pp.setString(2, Secure);
            int row = pp.executeUpdate();
            if (row > 0) {
                connection.commit();
                System.out.println("Successfully CreditMoney = " + amount + " rupay");
            } else {
                connection.rollback();
                System.out.println("Not CredittMoney..");
                System.out.println("Please check data and try again..");
            }
        } else {
            System.out.println("Invalid SecurityPin..");
        }
    }

    void TransferMoney(Scanner scanner, Connection connection, String name, String securityPin) throws SQLException {

        String debitmoney = "update  account set InitialAmount = InitialAmount - ? where AccountNumber = ?";
        String creditmoney = "update  account set InitialAmount = InitialAmount + ? where AccountNumber = ?";

       String FetchInitialBalance = "select InitialAmount from Account where FullName = ?";
       PreparedStatement prer = connection.prepareStatement(FetchInitialBalance);
       prer.setString(1, name);
       ResultSet resultSet = prer.executeQuery();
       double fetchBalance=0;
       while (resultSet.next()){
           fetchBalance = resultSet.getDouble("InitialAmount");
       }

        String FetchAccountNumber = "select AccountNumber from Account where FullName = ?";
        PreparedStatement pree = connection.prepareStatement(FetchAccountNumber);
        pree.setString(1, name);
        ResultSet ree = pree.executeQuery();
        long AcNumber=0;
        while (ree.next()){
            AcNumber = ree.getLong("AccountNumber");
        }


        System.out.print("Enter the Amount = ");
        double amount = scanner.nextDouble();

        System.out.print("Enter your AccountNumber = ");
        long AccountNumber1 = scanner.nextLong();

        if (AcNumber == AccountNumber1) {
            // For DebitMoney
            PreparedStatement s = connection.prepareStatement(debitmoney);
            s.setDouble(1, amount);
            s.setLong(2, AccountNumber1);
            int RowAffected1 = s.executeUpdate();

            System.out.print("Enter send AccountNumber = ");
            long AccountNumber2 = scanner.nextLong();

            // For CreditMoney
            PreparedStatement ss = connection.prepareStatement(creditmoney);
            ss.setDouble(1, amount);
            ss.setLong(2, AccountNumber2);
            int RowAffected2 = ss.executeUpdate();

            if (RowAffected1 > 0 && RowAffected2 > 0){
                if (amount <= fetchBalance){
                    connection.commit();
                    System.out.println("Successfully Money Transfer..");
                }

                else {
                    System.out.println("Insufficient balance. Please check balance..");
                    connection.rollback();
                }

            }

            else {
                connection.rollback();
                System.out.println("Money not Transfer. Please check AccountNumber..");
            }
        }

        else {
            System.out.println("Invalid AccountNumber..");
        }


    }

    void CheckBalance(Scanner scanner, Connection connection, String name, String securityPin) throws SQLException {
        System.out.print("Enter the SecurityPin = ");
        String Secure = scanner.next();
        // check SecurityPin
        if (securityPin.equals(Secure)) {
            String fetchBalance = "select InitialAmount from Account where SecurityPin = ?";
            PreparedStatement prefetchBalance = connection.prepareStatement(fetchBalance);
            prefetchBalance.setString(1, securityPin);
            ResultSet Rr = prefetchBalance.executeQuery();
            while (Rr.next()) {
                String Amount = Rr.getString("InitialAmount");
                System.out.print("\n|------------------------|");
                System.out.print("\n|  User balance = " + Amount +"|");
                System.out.print("\n|------------------------|\n");
            }
        } else {
            System.out.println("Invalid SecurityPin..");
        }
    }

}
