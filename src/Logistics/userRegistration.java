package Logistics;
import java.sql.*;
import java.util.*;
import static Logistics.AnsiColors.*;
public class userRegistration {
    static Scanner sc = new Scanner(System.in);

    public static void registerUser(Connection con)throws SQLException {

            CallableStatement cs=con.prepareCall("{ call insertUser(?,?,?,?,?,?,?)}");
            String fname, lname, gender, email, password, confirmPassword;
            long mobile;
            int age = 0;
            while (true) {
            System.out.print(BLUE+"Enter First Name:");
            fname = sc.next();
            boolean valid = true;
            for (char ch : fname.toCharArray()) {
                if (!Character.isLetter(ch)) {
                    valid = false;
                    break;
                }
            }
            if (valid && fname.length() >= 2) break;
            else System.out.print(RED+"First name must have only letters and at least 2 characters.");
        }
            while (true) {
                System.out.print(BLUE+"Enter Last Name:");
                lname = sc.next();
                boolean valid = true;
                for (char ch : lname.toCharArray()) {
                    if (!Character.isLetter(ch)) {
                        valid = false;
                        break;
                    }
                }
                if (valid && lname.length() >= 2) break;
                else System.out.print(RED+"Last name must have only letters and at least 2 characters.");
            }
            while (true) {
                System.out.print(BLUE+"Enter Mobile number:");
                try {
                    mobile = sc.nextLong();
                    long temp = mobile;
                    int count = 0;
                    while (temp > 0) {
                        count++;
                        temp = temp / 10;
                    }
                    if (count == 10) break;
                    else System.out.print(RED+"Mobile number must be exactly 10 digits.");
                } catch (InputMismatchException e) {
                    System.out.println(RED+"Invalid mobile number.");
                }
            }
            sc.nextLine();
        while (true) {
            System.out.print(BLUE+"Enter User Age : ");
            String input = sc.nextLine().trim();
            try {
                age = Integer.parseInt(input);
                break;
            } catch (NumberFormatException e) {
                System.out.println(RED+"Invalid age. Enter a valid number.");
            }
        }
        while (true) {
            System.out.println(BLUE+"Enter Gender:");
            System.out.println("1. Male");
            System.out.println("2. Female");
            System.out.print(WHITE+"Enter Choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    gender = "Male";
                    break;
                case "2":
                    gender = "Female";
                    break;
                default:
                    System.out.println("Please enter only 1 or 2.");
                    continue;
            }
            break;
        }

        while (true) {
                System.out.print(WHITE+"Enter Email:");
                email = sc.next();
                if (email.endsWith("@gmail.com") && email.length() > 10) break;
                else System.out.print(RED+"Invalid email format.");
            }
            while (true) {
                System.out.print(BLUE+"Enter Password (minimum 8 characters):");
                password = sc.next();
                if (password.length() < 8) {
                    System.out.print(RED+"Password too short.");
                    continue;
                }

                System.out.print(BLUE+"Enter Password Again to Confirm:");
                confirmPassword = sc.next();

                if (password.equals(confirmPassword)) break;
                else System.out.print(RED+"Passwords do not match.");
            }
            try {
                cs.setString(1, fname);
                cs.setString(2, lname);
                cs.setLong(3, mobile);
                cs.setInt(5, age);
                cs.setString(4, gender);
                cs.setString(6, email);
                cs.setString(7, password);
                cs.execute();
                System.out.println(GREEN+"User successfully registered!");
            }
            catch(SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        }

