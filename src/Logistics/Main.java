package Logistics;
import java.util.*;
import java.sql.*;


public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        boolean flag1 = true;
        while (flag1) {
            System.out.println("Welcome to logistics management app");
            System.out.println("1.Admin Login");
            System.out.println("2.User Registration");
            System.out.println("3.User Login");
            System.out.println("4.Exit");
            System.out.print("Enter your choice : ");
            String  n = sc.nextLine().trim();
            switch (n) {
                case "1" :{
                    System.out.print("Enter UserName :");
                    String userName = sc.nextLine();
                    System.out.print("Enter Password :");
                    String password = sc.nextLine();
                    boolean flag = false;
                    ResultSet rs = con.createStatement().executeQuery("Select * from admin");
                    while (rs.next()) {
                        String userName1 = rs.getString("userName");
                        String password1 = rs.getString("password");
                        if (userName1.equals(userName) && password1.equals(password)) {
                            flag = true;
                            break;
                        }
                    }
                    if (flag == true) {
                        admin admin = new admin(con,userName,password);
                        admin.menu();
                    } else {
                        System.out.println("Wrong UserName or Password");
                    }
                    break;
                }
                case "2":{
                    userRegistration.registerUser(con);
                    break;
                }
                case "3": {
                    boolean flag2=true;
                    System.out.print("Enter email : ");
                    String email=sc.nextLine();
                    System.out.print("Enter Password : ");
                    String pass=sc.nextLine();
                    System.out.println();
                    ResultSet rs = con.createStatement().executeQuery("Select email,password from user");
                    while (rs.next()) {
                        String email1 = rs.getString("email");
                        String pass1 = rs.getString("password");
                        if (email1.equals(email) && pass1.equals(pass)) {
                            flag2=false;
                            user usr = new user(con,rs.getString("email"));
                        user.userMenu(rs.getString("email"));
                        break;
                        }
                    }
                    if(flag2){
                        System.out.println("Invalid UserName or Password");
                    }
                    break;

                }
                case "4":{
                    System.out.println("Thanks for visiting us");
                    flag1 = false;
                    break;
                }
                default:{
                    System.out.println("Enter valid Choice");
                    break;
                }
            }
        }
    }
}






