package Logistics;
import java.util.*;
import java.sql.*;
import static Logistics.AnsiColors.*;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        boolean flag1 = true;
        System.out.println();
        System.out.println(CYAN + "=======================================================" + RESET);
        System.out.println(BLUE + "      🚚  WELCOME TO LOGISTICS MANAGEMENT SYSTEM   " + RESET);
        System.out.println(CYAN + "=======================================================" + RESET);
        while (flag1) {

            System.out.println();
            System.out.println(CYAN+"Your Choices ");
            System.out.println(BLUE+"1.Admin Login");
            System.out.println("2.User Registration");
            System.out.println("3.User Login");
            System.out.println("4.Exit");
            System.out.print(WHITE+"Enter choice : "+RESET);
            String  n = sc.nextLine().trim();
            switch (n) {
                case "1" :{
                    System.out.println();
                    System.out.println(YELLOW+"-----Admin Login-----");
                    System.out.print(BLUE+"Enter UserName : ");
                    String userName = sc.nextLine();
                    System.out.print("Enter Password : "+RESET);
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
                        System.out.print(GREEN + "Logging in" + RESET);
                        for (int i = 0; i < 4; i++) {
                            Thread.sleep(500);
                            System.out.print(".");
                        }
                        System.out.println();

                        admin admin = new admin(con,userName,password);
                        admin.menu();
                    } else {
                        System.out.println(RED+"Wrong UserName or Password"+RESET);
                    }
                    break;
                }
                case "2":{
                    System.out.println();
                    System.out.println(CYAN+"----User Registrations----"+RESET);
                    userRegistration.registerUser(con);
                    break;
                }
                case "3": {
                    boolean flag2=true;
                    System.out.println();
                    System.out.println(YELLOW+"-----User Login-----");
                    System.out.print(BLUE+"Enter email : ");
                    String email=sc.nextLine();
                    System.out.print("Enter Password : "+RESET);
                    String pass=sc.nextLine();
                    ResultSet rs = con.createStatement().executeQuery("Select email,password from user");
                    while (rs.next()) {
                        String email1 = rs.getString("email");
                        String pass1 = rs.getString("password");
                        if (email1.equals(email) && pass1.equals(pass)) {
                            flag2=false;
                            System.out.print(GREEN + "Logging in" + RESET);
                            for (int i = 0; i < 4; i++) {
                                Thread.sleep(500);
                                System.out.print(".");
                            }
                            System.out.println();
                            System.out.println();
                            user usr = new user(con,rs.getString("email"));
                            user.userMenu(rs.getString("email"));
                            break;
                        }
                    }
                    if(flag2){
                        System.out.println(RED+"Invalid UserName or Password"+RESET);
                    }
                    break;

                }
                case "4":{
                    System.out.println(GREEN+"Thanks for visiting us"+RESET);
                    flag1 = false;
                    break;
                }
                default:{
                    System.out.println(RED+"Enter valid Choice"+RESET);
                    break;
                }
            }
        }
    }
}






