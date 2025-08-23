package Logistics;
import static Logistics.AnsiColors.*;
import java.util.*;
import java.sql.*;
import java.io.*;
import java.nio.file.*;
public class admin {
    static ds normal;
    static ds express;
    static  CustomLinkedList ll    = new CustomLinkedList();
    static Scanner sc = new Scanner(System.in);
    static Connection con;
    static String userName;
    static String password;

    public admin(Connection con, String userName, String password) {
        this.con = con;
        this.userName = userName;
        this.password = password;
    }

    public static void menu() throws Exception {
        System.out.println();
        System.out.println(CYAN+"========Welcome to Admin Portal========"+RESET);
        System.out.println(BLUE+"1.Manage Vehicle");
        System.out.println("2.Manage Driver");
        System.out.println("3.View Customer");
        System.out.println("4.Manage Deliveries");
        System.out.println("5.View Report");
        System.out.println("6.Manage Admin Details");
        System.out.println("7.Back"+RESET);
        System.out.print(WHITE+"Enter your choice : "+RESET);
        String choice = sc.nextLine().trim();
        switch (choice) {
            case "1": {
                Vehicle();
                break;
            }
            case "2": {
                Driver();
                break;
            }
            case "3": {
                viewCustomer();
                break;
            }
            case "4": {
                manageDeliveries();
                break;
            }
            case "5": {
                viewreport();
                break;
            }
            case "6": {
                manageDetails();
                break;
            }
            case "7": {
                Main.main(null);
            }
            default: {
                System.out.println(RED+"Invalid choice."+RESET);
                menu();
                break;
            }
        }
    }

    static void Vehicle() throws Exception {
        boolean flag1 = true;
        while (flag1) {
            System.out.println();
            System.out.println(CYAN+"--------Manage Vehicle--------"+RESET);
            System.out.println(BLUE+"1.Enter Vehicle Details");
            System.out.println("2.Delete Vehicle Details");
            System.out.println("3.View Vehicle Details");
            System.out.println("4.Assign Vehicle to Driver");
            System.out.println("5.Back"+RESET);
            System.out.print(WHITE+"Enter your choice : "+RESET);
            String n = sc.nextLine().trim();
            switch (n) {
                case "1": {
                    CallableStatement cs = con.prepareCall("{ call insertVehicle(?,?,?,?,?,?)}");
                    String reg = "", cname = "", mname = "", fueltype = "", chassis = "", insurance = "";
                    while (true) {
                        System.out.print(BLUE+"Enter Registration Number : "+RESET);
                        reg = sc.nextLine().trim();
                        if (reg.length() == 10) {
                            break;
                        }
                        else {
                            System.out.println(RED+"Enter a valid registration number."+RESET);
                        }
                    }
                    while (true) {
                        System.out.print(BLUE+"Enter Company Name : "+RESET);
                        cname = sc.nextLine().trim();
                        boolean valid = true;
                        for (char ch : cname.toCharArray()) {
                            if (!Character.isLetter(ch) && ch != ' ') {
                                valid = false;
                                break;
                            }
                        }
                        if (valid && cname.length() > 1) break;
                        else System.out.println(RED+"Company name must contain only letters."+RESET);
                    }
                    while (true) {
                        System.out.print(BLUE+"Enter Vehicle Model : "+RESET);
                        mname = sc.nextLine().trim();
                        if (mname.length() > 1) break;
                        else System.out.println(RED+"Invalid vehicle model ."+RESET);
                    }
                    while (true) {
                        System.out.print(BLUE+"Enter Fuel Type (1 : Petrol, 2 : Diesel, 3 : Electric): "+RESET);
                        String choice = sc.nextLine().trim();
                        if (choice.equalsIgnoreCase("1")) {
                            fueltype = "petrol";
                            break;
                        } else if (choice.equalsIgnoreCase("2")) {
                            fueltype = "diesel";
                            break;
                        } else if (choice.equalsIgnoreCase("3")) {
                            fueltype = "electric";
                            break;
                        } else {
                            System.out.println(RED+"Invalid choice! Please enter 1, 2, or 3."+RESET);
                        }
                    }

                    while (true) {
                        System.out.print(BLUE+"Enter Chassis Number : "+RESET);
                        chassis = sc.nextLine().trim();
                        if (chassis.length() == 17){
                            break;
                        }
                        else{
                            System.out.println(RED+"Chassis number must have 17 characters."+RESET);
                        }
                    }
                    while (true) {
                        System.out.print(BLUE+"Enter Insurance Number : "+RESET);
                        insurance = sc.nextLine().trim();
                        if (insurance.length() == 10) break;
                        else System.out.println(RED+"Enter correct insurance number."+RESET);
                    }
                    System.out.println(GREEN+"\nVehicle registered successfully with following details:"+RESET);
                    System.out.println(WHITE+"Registration Number: " + reg);
                    System.out.println("Company Name: " + cname);
                    System.out.println("Vehicle Model: " + mname);
                    System.out.println("Fuel Type: " + fueltype);
                    System.out.println("Chassis Number: " + chassis);
                    System.out.println("Insurance Number: " + insurance+RESET);
                    cs.setString(1, reg);
                    cs.setString(2, cname);
                    cs.setString(3, mname);
                    cs.setString(4, fueltype);
                    cs.setString(5, chassis);
                    cs.setString(6, insurance);
                    cs.execute();
                    Vehicle();
                    System.out.println();
                    break;
                }
                case "2": {
                    boolean flag = true;
                    String cNumber = "";
                    while (flag) {
                        System.out.print(BLUE+"Enter Chassis Number : "+RESET);
                        cNumber = sc.nextLine().trim();
                        if (cNumber.length() == 17) break;
                        else System.out.println(RED+"Invalid Chassis Number"+RESET);
                    }
                    String delete = "Delete from vehicle where chassisno=?";
                    PreparedStatement ps = con.prepareStatement(delete);
                    ps.setString(1, cNumber);
                    int r = ps.executeUpdate();
                    if (r > 0){
                        System.out.println(GREEN+"The vehicle has been deleted successfully"+RESET);
                    }
                    else{
                        System.out.println(RED+"The vehicle has not been deleted"+RESET);
                    }
                    Vehicle();
                    break;
                }
                case "3": {
                    ResultSet rs = con.createStatement().executeQuery("select * from vehicle");
                    System.out.println(WHITE+"---------------------------------------Vehicle Details-----------------------------------------");
                    System.out.println("-----------------------------------------------------------------------------------------------");
                    System.out.printf("%-20s %-15s %-15s %-10s %-20s %-20s%n",
                            "Registration No", "Manufacturer", "Model", "Fuel Type", "Chassis No", "Insurance No");
                    System.out.println("-----------------------------------------------------------------------------------------------");
                    while (rs.next()) {
                        String regNo = rs.getString(2);
                        String manufacturer = rs.getString(3);
                        String model = rs.getString(4);
                        String fuelType = rs.getString(5);
                        String chassisNo = rs.getString(6);
                        String insurance = rs.getString(7);

                        System.out.printf("%-20s %-15s %-15s %-10s %-20s  %-20s%n",
                                regNo, manufacturer, model, fuelType, chassisNo, insurance);
                    }
                    System.out.println("-----------------------------------------------------------------------------------------------");
                    Vehicle();
                    break;
                }
                case "4": {
                    System.out.print(BLUE+"Enter Vehicle id : ");
                    String id = sc.nextLine();

                    System.out.print("Enter Driver id : "+RESET);
                    String did = sc.nextLine();

                    String checkVehicle = "SELECT vid FROM vehicle WHERE vid=?";
                    PreparedStatement checkPs = con.prepareStatement(checkVehicle);
                    checkPs.setString(1, id);
                    ResultSet rs = checkPs.executeQuery();

                    if (rs.next()) {
                        String update = "UPDATE driver SET vid=? WHERE did=?";
                        PreparedStatement ps = con.prepareStatement(update);
                        ps.setString(1, id);
                        ps.setString(2, did);

                        int r = ps.executeUpdate();
                        if (r > 0) {
                            System.out.println(GREEN+"Vehicle Assigned Successfully."+RESET);
                        } else {
                            System.out.println(RED+"Driver ID not found."+RESET);
                        }
                    } else {
                        System.out.println(RED+"Vehicle ID does not exist."+RESET);
                    }
                    Vehicle();
                    break;
                }
                case "5": {
                    flag1 = false;
                    admin.menu();
                    break;
                }
                default: {
                    System.out.println(RED+"Invalid choice."+RESET);
                    Vehicle();
                }
            }
        }
    }

    static void Driver() throws Exception {
        System.out.println();
        System.out.println(CYAN+"--------Manage Driver--------"+RESET);
        System.out.println(BLUE+"1.Enter driver details ");
        System.out.println("2.Delete driver details");
        System.out.println("3.View driver details");
        System.out.println("4.Back"+RESET);
        System.out.print(WHITE+"Enter Choice : "+RESET);
        String dChoice = sc.nextLine().trim();

        switch (dChoice) {
            case "1": {
                String fname, lname, mobile, gender, lnumber;
                int age=0;
                while (true) {
                    System.out.print(BLUE+"Enter Driver First Name : ");
                    fname = sc.nextLine().trim();

                    boolean valid = true;
                    if (fname.isEmpty()||fname.length()<=1) {
                        valid = false;
                    } else {
                        for (char c : fname.toCharArray()) {
                            if (!Character.isLetter(c)) {
                                valid = false;
                                break;
                            }
                        }
                    }

                    if (valid) break;
                    else System.out.println(RED+"Invalid first name. Only alphabets allowed."+RESET);
                }
                while (true) {
                    System.out.print(BLUE+"Enter Driver Last Name : ");
                    lname = sc.nextLine().trim();

                    boolean valid = true;
                    if (lname.isEmpty()||lname.length()<=1) {
                        valid = false;
                    } else {
                        for (char c : lname.toCharArray()) {
                            if (!Character.isLetter(c)) {
                                valid = false;
                                break;
                            }
                        }
                    }

                    if (valid) break;
                    else System.out.println(RED+"Invalid last name. Only alphabets allowed.");
                }


                while (true) {
                    System.out.print(BLUE+"Enter Driver Mobile Number : ");
                    mobile = sc.nextLine().trim();

                    boolean valid = mobile.length() == 10;
                    if (valid) {
                        for (char c : mobile.toCharArray()) {
                            if (!Character.isDigit(c)) {
                                valid = false;
                                break;
                            }
                        }
                    }

                    if (valid) break;
                    else System.out.println(RED+"Invalid mobile number.Must be a 10 digit number.");
                }


                while (true) {
                    System.out.print(BLUE+"Enter Driver Age : ");
                    String input = sc.nextLine().trim();
                    try {
                        age = Integer.parseInt(input);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println(RED+"Invalid age. Enter a valid number.");
                    }
                }


                while (true) {
                    System.out.println(BLUE+"Enter Driver Gender (1:Male,2:Female) ");
                    System.out.print("Enter Choice : ");
                    String choice = sc.nextLine().trim();

                    switch (choice) {
                        case "1":
                            gender = "Male";
                            break;
                        case "2":
                            gender = "Female";
                            break;
                        default:
                            System.out.println("Invalid choice. Please enter 1 or 2.");
                            continue;
                    }
                    break;
                }


                boolean flagl = false;
                while (true) {
                    System.out.print(BLUE+"Enter Driving License Number : ");
                    lnumber = sc.nextLine();
                    if (lnumber == null || lnumber.length() != 15) {
                        flagl = true;
                    } else {
                        for (int i = 0; i < 2; i++) {
                            if (!Character.isLetter(lnumber.charAt(i))) {
                                flagl = true;
                            }
                        }
                        for (int i = 2; i < 15; i++) {
                            if (!Character.isDigit(lnumber.charAt(i))) {
                                flagl = true;
                            }
                        }
                    }
                    if (flagl) {
                        System.out.println(RED+"Invalid License Number! Try again.");
                    } else {
                        break;
                    }
                }
                CallableStatement cs1 = con.prepareCall("{call insertDriver(?, ?, ?, ?, ?, ?)}");
                cs1.setString(1, fname);
                cs1.setString(2, lname);
                cs1.setString(3, mobile);
                cs1.setString(4, gender);
                cs1.setInt(5, age);
                cs1.setString(6, lnumber);
                try {
                    cs1.executeUpdate();
                    System.out.println(GREEN+"Driver added successfully!");
                    System.out.println(WHITE+"Following driver details have been inserted:");
                    System.out.println("Name: " + fname + " " + lname);
                    System.out.println("Mobile: " + mobile);
                    System.out.println("Age: " + age);
                    System.out.println("Gender: " + gender);
                } catch (SQLException e) {
                    System.out.println(RED+"Validation Error: " + e.getMessage());
                }
                Driver();
                break;
            }
            case "2": {
                System.out.print(BLUE+"Enter driver license number : ");
                String lnum = sc.nextLine();
                String delete = "delete from driver where licenseNumber=?";
                PreparedStatement ps = con.prepareStatement(delete);
                ps.setString(1, lnum);
                int r = ps.executeUpdate();
                if (r > 0) {
                    System.out.println(GREEN+"Driver Deleted Successfully!");
                } else {
                    System.out.println(RED+"Driver Delete Failed!");
                }
                Driver();
                break;
            }
            case "3": {
                ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Driver");
                System.out.println(CYAN+"-----------------------------Driver Details-------------------------------");
                System.out.println("--------------------------------------------------------------------------");
                System.out.printf(WHITE+"%-5s %-15s %-15s %-15s %-10s %-5s\n",
                        "ID", "First Name", "Last Name", "Mobile", "Gender", "Age");
                System.out.println(CYAN+"--------------------------------------------------------------------------");
                while (rs.next()) {
                    String id = rs.getString(1);
                    String fname = rs.getString(2);
                    String lname = rs.getString(3);
                    String mobile = rs.getString(4);
                    String gender = rs.getString(5);
                    int age = rs.getInt(6);

                    System.out.printf(WHITE+"%-5s %-15s %-15s %-15s %-10s %-5d\n",
                            id, fname, lname, mobile, gender, age);
                }
                System.out.println(CYAN+"--------------------------------------------------------------------------");
                Driver();
                break;
            }
            case "4": {
                menu();
                break;
            }
            default: {
                System.out.println(RED+"Enter a choice between 1-4");
                Driver();
            }

        }
    }

    public static void viewreport() throws Exception {
        System.out.println();
        File file = new File("invoice.txt");
        if (!file.exists()) {
            System.out.println("invoice.txt not found at: " + file.getAbsolutePath());
            return;
        }
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        System.out.println(CYAN+"---------------- Invoice Report ----------------");
        while ((line = br.readLine()) != null) {
            System.out.println(WHITE+line);

        }
        System.out.println(CYAN+"-------------------------------------------------");
        menu();
    }

    public static void manageDetails() throws Exception {
        System.out.println();
        System.out.println(CYAN+"--------Manage Details--------");
        System.out.println(BLUE+"1.Add Admin");
        System.out.println("2.Remove Admin");
        System.out.println("3.Update Password");
        System.out.println("4.Back");
        System.out.print(WHITE+"Enter Choice : ");
        String choice = sc.nextLine().trim();
        if (choice.equalsIgnoreCase("1")) {
            String username = "";
            String password = "";
            while (true) {
                System.out.println(BLUE+"Enter Admin User Name : ");
                username = sc.nextLine();
                System.out.println("Enter Admin Password : ");
                password = sc.nextLine();
                if (username.length() == 0 || password.length() == 0) {
                    System.out.println(RED+"Username and Password cannot be empty");
                } else if (password.length() < 8) {
                    System.out.println(RED+"Password must be at least 8 characters");
                } else {
                    break;
                }
            }
            String add = "Insert into admin(username,password) values(?,?)";
            PreparedStatement ps = con.prepareStatement(add);
            ps.setString(1, username);
            ps.setString(2, password);
            int r = ps.executeUpdate();
            if (r > 0) {
                System.out.println(GREEN+"Admin Added Successfully!");
            } else {
                System.out.println(RED+"Admin Added Failed!");
            }
            manageDetails();
        }
        if (choice.equalsIgnoreCase("2")) {
            String username = "";
            while (true) {
                System.out.println(BLUE+"Enter Admin Id : ");
                username = sc.nextLine();
                if (username.length() == 0) {
                    System.out.println(RED+"Username cannot be empty");
                } else {
                    break;
                }
            }
            String delete = "Delete from admin where aID=? ";
            PreparedStatement ps = con.prepareStatement(delete);
            ps.setString(1, username);
            int r = ps.executeUpdate();
            if (r > 0) {
                System.out.println(GREEN+"Admin Deleted Successfully!");
            } else {
                System.out.println(RED+"Admin Deleted Failed!");
            }
            manageDetails();
        }
        if (choice.equalsIgnoreCase("3")) {
            String password = "";
            while (true) {
                System.out.println(BLUE+"Enter Password : ");
                password = sc.nextLine();
                if (password.length() == 0) {
                    System.out.println(RED+"Password cannot be empty");
                } else {
                    break;
                }
            }
            String update = "Update admin set password=? where username=?";
            PreparedStatement ps = con.prepareStatement(update);
            ps.setString(1, password);
            ps.setString(2, userName);
            int r = ps.executeUpdate();
            if (r > 0) {
                System.out.println(GREEN+"Admin Password Updated Successfully!");
            } else if (password.length() < 8) {
                System.out.println(RED+"Password must be at least 8 characters");
            } else {
                System.out.println(RED+"Admin Password Updated Failed!");
            }
            manageDetails();
        }
        if (choice.equalsIgnoreCase("4")) {
            menu();
        } else {
            System.out.println("Invalid choice");
            manageDetails();
        }
    }

    public static void manageDeliveries() throws Exception {
        System.out.println();
        System.out.println(CYAN+"--------Manage Deliveries--------");
        System.out.println(BLUE+"1.Assign a delivery");
        System.out.println("2.View Pending deliveries");
        System.out.println("3.View all Deliveries");
        System.out.println("4.Back");
        System.out.print(WHITE+"Enter Choice : ");
        String  dChoice = sc.nextLine().trim();
        switch (dChoice) {
            case "1": {
                System.out.println();
                ResultSet rs = con.createStatement().executeQuery("Select * from booking");
                CustomQueue cqN = new CustomQueue();
                CustomQueue cqE = new CustomQueue();
                while (rs.next()) {
                    String bid = rs.getString(1);
                    String dType = rs.getString("deliveryType");
                    String status = rs.getString("status");
                    if (dType.equalsIgnoreCase("Normal") && status.equalsIgnoreCase("pending")) {
                        normal = new ds(bid, dType, status);
                        cqN.enqueue(normal);
                    } else if (dType.equalsIgnoreCase("Express") && status.equalsIgnoreCase("pending")) {
                        express = new ds(bid, dType, status);
                        cqE.enqueue(express);
                    }
                }
                System.out.println(CYAN+"--------Choose Delivery Type--------");
                System.out.println(BLUE+"1.Choose a order from normal queue");
                System.out.println("2.Choose a order from express queue ");
                System.out.print(WHITE+"Enter Choice");
                String choice = sc.nextLine().trim();
                if (choice.equalsIgnoreCase("1")) {
                    if (cqN.isEmpty()) {
                        System.out.println(RED+"There no pending normal deliveries left.");

                    } else {
                        ds n = cqN.dequeue();
                        String bid = n.bookingid;
                        String status = n.status;
                        String update = "Update booking set status='Delivered' where bookingid=?";
                        PreparedStatement ps = con.prepareStatement(update);
                        ps.setString(1, bid);
                        int r = ps.executeUpdate();
                        if (r > 0) {
                            System.out.println(GREEN+"Booking Updated Successfully!");
                        } else {
                            System.out.println(RED+"Booking Update Failed!");
                        }
                    }
                } else if (choice.equalsIgnoreCase("2")) {
                    if (cqE.isEmpty()) {
                        System.out.println(RED+"There no pending express deliveries left.");

                    } else {
                        ds n = cqE.dequeue();
                        String bid = n.bookingid;
                        String status = n.status;
                        String update = "Update booking set status='Delivered' where bookingid=?";
                        PreparedStatement ps = con.prepareStatement(update);
                        ps.setString(1, bid);
                        int r = ps.executeUpdate();
                        if (r > 0) {
                            System.out.println(GREEN+"Booking Updated Successfully!");
                        } else {
                            System.out.println(RED+"Booking Updated Failed!");
                        }
                    }
                } else {
                    System.out.println(RED+"Invalid choice.");
                    manageDeliveries();
                }
                manageDeliveries();
                break;
            }
            case "2": {
                System.out.println();
                String view = "Select * from booking where status='pending'";
                ResultSet rs = con.createStatement().executeQuery(view);
                 System.out.printf(WHITE+"%-10s %-15s %-25s %-20s %-20s %-15s %-10sn",
                        "BID", "Date", "Email", "Pickup", "Destination", "Type", "Amount");
                System.out.println("-------------------------------------------------------------------------------------------------------------------");
                while (rs.next()) {
                    String bid = rs.getString(1);
                    String email = rs.getString("email");
                    String pickup = rs.getString("pickupcity");
                    String destination = rs.getString("destinationcity");
                    String type = rs.getString("deliverytype");
                    double amount = rs.getDouble("fare");
                    String date = rs.getString("date");

                    System.out.printf(WHITE+"%-10s %-15s %-25s %-20s %-20s %-15s %-10.2f%n",
                            bid, date, email, pickup, destination, type, amount);
                }
                manageDeliveries();
                break;
            }
            case "3": {
                System.out.println();
                String select = "Select * from booking";
                ResultSet rs = con.createStatement().executeQuery(select);

                System.out.printf(WHITE+"%-10s %-15s %-25s %-20s %-20s %-15s %-10s %-10s%n",
                        "BID", "Date", "Email", "Pickup", "Destination", "Type", "Amount", "Status");
                System.out.println("-------------------------------------------------------------------------------------------------------------------");
                while (rs.next()) {
                    String bid = rs.getString(1);
                    String date = rs.getString("date");
                    String email = rs.getString("email");
                    String pickup = rs.getString("pickupcity");
                    String destination = rs.getString("destinationcity");
                    String type = rs.getString("deliverytype");
                    double amount = rs.getDouble("fare");
                    String status = rs.getString("status");
                    System.out.printf("%-10s %-15s %-25s %-20s %-20s %-15s %-10.2f %-10s%n",
                            bid, date, email, pickup, destination, type, amount, status);
                }
                manageDeliveries();
                break;
            }
            case "4": {
                menu();
                break;
            }
            default: {
                System.out.println(RED+"Invalid choice.");
                manageDeliveries();
                break;
            }
        }
    }

    public static void viewCustomer() throws Exception {
        System.out.println();
        System.out.println(CYAN+"--------View Customers--------");
        System.out.println(BLUE+"1.View all customer by fare");
        System.out.println("2.View all customer alphabetically");
        System.out.println("3.Back");
        System.out.print(WHITE+"Enter Choice : ");
        String choice = sc.nextLine();
        switch (choice) {
            case "1": {
                System.out.println();
                String select="SELECT  distinct u.firstName, u.lastName, u.mobilenumber, u.age, u.gender, u.email, b.fare,b.bookingid FROM user u JOIN booking b ON u.email = b.email;";
                ResultSet rs = con.createStatement().executeQuery(select);
                while (rs.next()) {
                        String firstName = rs.getString("firstName");
                        String lastName = rs.getString("lastName");
                        String mobile = rs.getString("mobilenumber");
                        String age = rs.getString("age");
                        String gender = rs.getString("gender");
                        String email = rs.getString("email");
                        double fare = rs.getDouble("fare");
                        String bookingId = rs.getString("bookingid");
                        linkedList node = new linkedList(firstName,lastName,mobile,age,gender,email,fare,bookingId);
                        ll.addLast(node);
                    }

                ll.sortByFare();
                ll.display();
                viewCustomer();
                break;
            }

            case "2":{
                System.out.println();
                String select="SELECT  distinct u.firstName, u.lastName, u.mobilenumber, u.age, u.gender, u.email, b.fare,b.bookingid FROM user u JOIN booking b ON u.email = b.email;";
                ResultSet rs = con.createStatement().executeQuery(select);
                while (rs.next()) {
                    String firstName = rs.getString("firstName");
                    String lastName  = rs.getString("lastName");
                    String mobile    = rs.getString("mobilenumber");
                    String age       = rs.getString("age");
                    String gender    = rs.getString("gender");
                    String email     = rs.getString("email");
                    double fare      = rs.getDouble("fare");
                    String bookingId= rs.getString("bookingid");
                    linkedList node = new linkedList(firstName,lastName,mobile,age,gender,email,fare,bookingId);
                    ll.addLast(node);
                }

                ll.sortByUserName();
                ll.display();
                viewCustomer();
                break;
            }

            case "3":{
                menu();
                break;
            }

            default:{
                System.out.println("Invalid Choice");
            }
        }
    }
}





