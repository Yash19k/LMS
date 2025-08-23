package Logistics;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.*;
import java.util.*;
import java.sql.*;
import org.json.*;
import static Logistics.AnsiColors.*;
public class user {
    static Connection con;
    static String email;
    public user(Connection con, String email) {
        this.con = con;
        this.email = email;
    }


    static Scanner sc = new Scanner(System.in);

    public static void userMenu(String uName) throws Exception {

        System.out.println(CYAN+"==========Welcome to user portal==========");
        System.out.println(BLUE+"1.Book a delivery ");
        System.out.println("2.View Bookings");
        System.out.println("3.Cancel Booking");
        System.out.println("4.Track Delivery");
        System.out.println("5.Manage Personal Details");
        System.out.println("6.Exit");
        System.out.print(WHITE+"Enter Choice : ");
        String choice = sc.nextLine();
        switch (choice) {
            case "1": {
                bookDelivery();
                break;
            }
            case "2": {
                viewBooking();
                break;
            }
            case "3": {
                cancelBooking();
                break;
            }
            case "4": {
                trackBooking();
                break;
            }
            case "5": {
                managePersonalDetails();
                break;
            }
            case "6":{
                Main.main(null);
                break;
            }
            default: {
                System.out.println(RED+"Invalid Choice");
            }
        }
    }

    static void bookDelivery() throws Exception {
        System.out.println();
        System.out.print(BLUE+"Enter PickUp Address : ");
        String pLocation = sc.nextLine();
        System.out.print("Enter Destination Address : ");
        String dLocation = sc.nextLine();
        System.out.print("Enter Sender Name : ");
        String sName = sc.nextLine();
        while (!isValidName(sName)) {
            System.out.print(RED+"Invalid sender name! Only letters allowed. Re-enter : ");
            sName = sc.nextLine();
        }


        System.out.print(BLUE+"Enter Receiver Name : ");
        String rName = sc.nextLine();
        while (!isValidName(rName)) {
            System.out.print(RED+"Invalid receiver name! Only letters allowed. Re-enter : ");
            rName = sc.nextLine();
        }
        String vType = "";
        while(true){
            System.out.println(BLUE+"Enter type of Vehicle (Truck, Car,  Tempo)");
            System.out.println("1.Truck \n2.Car\n3.Tempo");
            System.out.print(WHITE+"Enter Choice : ");
            vType = " ";
            String i=sc.nextLine();

            if (i.equalsIgnoreCase("1")) {
                vType = "Truck";
                break;
            } else if (i.equalsIgnoreCase("2")) {
                vType = "Car";
                break;
            } else if (i.equalsIgnoreCase("3")) {
                vType = "Tempo";
                break;
            }
            else{
                System.out.println(RED+"Enter valid Input");
            }
        }
        String dType;
        while (true) {
            System.out.println(BLUE+"Enter Type of Delivery:");
            System.out.println("1. Express");
            System.out.println("2. Normal");
            System.out.print(WHITE+"Enter Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    dType = "Express";
                    break;
                case "2":
                    dType = "Normal";
                    break;
                default:
                    System.out.println(RED+"Please enter only 1 or 2.");
                    continue;
            }
            break;
        }

        double weight=0;
        while (true) {
            System.out.print(BLUE+"Enter Weight (in kilograms): ");
            String input = sc.nextLine().trim();
            try {
                weight = Double.parseDouble(input);
                if (weight > 0 && weight <= 10000) {
                    break;
                } else {
                    System.out.println(RED+"Invalid weight. Please enter a value greater than 0 and less than 10,000.");
                }
            } catch (NumberFormatException e) {
                System.out.println(RED+"Please enter a valid numeric value.");
            }
        }
        double distance = getDistanceInKm(pLocation, dLocation, "AIzaSyDzjN-ADp_DyF9crTyZjR-mp6ZQ7m3ryfk");
        double fare = getFare(weight, distance);
        if (dType.equalsIgnoreCase("Express")) {
            fare = fare + (fare * 0.30);
        }
        String currentDate = LocalDate.now().toString();
        int bookingId = generateBookingId();
        System.out.println("\n========= Booking Summary =========");
        System.out.printf("%-25s: %s\n", "Booking ID", bookingId);
        System.out.printf("%-25s: %s\n", "Pickup Address", pLocation);
        System.out.printf("%-25s: %s\n", "Destination Address", dLocation);
        System.out.printf("%-25s: %s\n", "Sender Name", sName);
        System.out.printf("%-25s: %s\n", "Receiver Name", rName);
        System.out.printf("%-25s: %s\n", "Vehicle Type", vType);
        System.out.printf("%-25s: %.2f kg\n", "Weight", weight);
        System.out.printf("%-25s: %.2f km\n", "Estimated Distance", distance);
        System.out.printf("%-25s: %s\n", "Delivery Type", dType);
        System.out.printf("%-25s: ₹%.2f\n", "Fare", fare);
        System.out.println("===================================");
        generateInvoice(bookingId, currentDate, pLocation, dLocation, sName, rName, vType, weight, distance, dType, fare);
        boolean flag=true;
        String pMode="";
        while(flag) {
            System.out.println(BLUE+"Following Payment Option are available");
            System.out.println("1.Credit Card");
            System.out.println("2.UPI");
            String choice=sc.nextLine();
            switch(choice){
                case "1":{
                    pMode="Card";
                    Payment payment1 = new CardPayment();
                     boolean pay=payment1.pay(fare);
                     if(pay){
                         flag=false;
                     }
                     else{
                         System.out.println(RED+"Payment Failed");
                     }
                    break;
                }
                case "2":{
                    pMode="UPI";
                    Payment payment1 = new UpiPayment();
                    boolean pay=payment1.pay(fare);
                    if(pay){
                        flag=false;
                    }
                    else{
                        System.out.println(RED+"Payment Failed");
                    }

                    break;
                }
                default:{
                    System.out.println(RED+"Enter valid choice");
                }
            }
        }
        CallableStatement cs = con.prepareCall("{call insertBooking(?, ?,?, ?, ?, ?, ?, ?, ?, ?,?,?)}");
        cs.setInt(1, bookingId);
        cs.setString(2, currentDate);
        cs.setString(3, email);
        cs.setString(4, sName);
        cs.setString(5, rName);
        cs.setString(6, pLocation);
        cs.setString(7, dLocation);
        cs.setDouble(8, weight);
        cs.setString(9, dType);
        cs.setDouble(10, fare);
        cs.setString(11, "pending");
        cs.setString(12, pMode);
        cs.execute();
        userMenu(email);
    }

    static void viewBooking() throws Exception {
        System.out.println();
        String query = "SELECT bookingid, date, email, senderName, recieverName, pickupCity, destinationCity, weigth, deliveryType, fare FROM booking WHERE email = ? ORDER BY date DESC";
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n========= Your Bookings =========");
                if (!rs.isBeforeFirst()) {
                    System.out.println(RED+"No bookings found.");
                    return;
                }
                System.out.printf("%-12s %-12s %-25s %-15s %-15s %-15s %-18s %-8s %-12s %-10s\n",
                        "BookingID", "Date", "Email", "Sender", "Receiver", "Pickup", "Destination", "Weight", "Type", "Fare");
                System.out.println("----------------------------------------------------------------------------------------------" +
                        "--------------------------------");
                while (rs.next()) {
                    String bookingId = rs.getString("bookingid");
                    String date = rs.getString("date");
                    String email = rs.getString("email");
                    String senderName = rs.getString("senderName");
                    String receiverName = rs.getString("recieverName");
                    String pickupCity = rs.getString("pickupCity");
                    String destinationCity = rs.getString("destinationCity");
                    double weight = rs.getDouble("weigth");
                    String deliveryType = rs.getString("deliveryType");
                    double fare = rs.getDouble("fare");

                    System.out.printf("%-12s %-12s %-25s %-15s %-15s %-15s %-18s %-8.0f %-12s %-10.2f\n",
                            bookingId, date, email, senderName, receiverName, pickupCity, destinationCity, weight, deliveryType, fare);
                }
                System.out.println("=================================\n");
            }
        } catch (SQLException e) {
            System.out.println(RED+"Error fetching bookings: " + e.getMessage());
        }
        userMenu(email);
    }

    static void cancelBooking() throws Exception {
        System.out.println();
        System.out.print(BLUE+"Enter Booking ID to cancel: ");
        String bookingId = sc.nextLine();
        String deleteSql = "DELETE FROM booking WHERE bookingid = ? and status='pending' and email=?";
        PreparedStatement ps = con.prepareStatement(deleteSql);
        ps.setString(1, bookingId);
        ps.setString(2, email);

        int affectedRows = ps.executeUpdate();
        if (affectedRows > 0) {
            System.out.println(GREEN+"Booking deleted successfully.");
        } else {
            System.out.println(RED+"Booking deletion Failed");
        }
        userMenu(email);
    }

    static void trackBooking() throws Exception {
        System.out.println();
        System.out.print(BLUE+"Enter Booking ID to track: ");
        String bookingId = sc.nextLine();
        String query = "SELECT bookingid, senderName, recieverName, status FROM booking WHERE bookingid = ? AND email = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, bookingId);
        ps.setString(2, email);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            long id = rs.getLong("bookingid");
            String senderName = rs.getString("senderName");
            String receiverName = rs.getString("recieverName");
            String status = rs.getString("status");
            System.out.println(CYAN+"\n========= Booking Status =========");
            System.out.printf(WHITE+"%-20s: %d\n", "Booking ID", id);
            System.out.printf("%-20s: %s\n", "Sender Name", senderName);
            System.out.printf("%-20s: %s\n", "Receiver Name", receiverName);
            System.out.printf("%-20s: %s\n", "Status", status);
            System.out.println(CYAN+"=================================\n");
        } else {
            System.out.println(RED+"Booking not found.");
        }
        userMenu(email);
    }

    static double getFare(double weight, double distance) {
        double wFare = 0.0;
        double dFare;

        if (weight <= 0.5) {
            wFare = 50;
        } else if (weight <= 1) {
            wFare = 70;
        } else if (weight <= 5) {
            wFare = 120;
        } else if (weight <= 10) {
            wFare = 170;
        } else if (weight <= 50) {
            wFare = 250;
        } else {
            wFare = 250 + (weight - 50) * 10;
        }


        dFare = distance * 10;

        return wFare + dFare;
    }

    public static void generateInvoice(int bookingId, String date, String pLocation, String dLocation,
                                       String sName, String rName, String vType,
                                       double weight, double distance, String dType, double fare) {
        try {
            String fileName = "invoice.txt";
            PrintWriter writer = new PrintWriter(new FileWriter(fileName,true));
            System.out.println();
            System.out.println(CYAN+"============ INVOICE ============");
            writer.printf(WHITE+"%-25s: %s\n", "Date", date);
            writer.printf("%-25s: %s\n", "Booking ID", bookingId);
            writer.printf("%-25s: %s\n", "Pickup Address", pLocation);
            writer.printf("%-25s: %s\n", "Destination Address", dLocation);
            writer.printf("%-25s: %s\n", "Sender Name", sName);
            writer.printf("%-25s: %s\n", "Receiver Name", rName);
            writer.printf("%-25s: %s\n", "Vehicle Type", vType);
            writer.printf("%-25s: %.2f kg\n", "Weight", weight);
            writer.printf("%-25s: %.2f km\n", "Estimated Distance", distance);
            writer.printf("%-25s: %s\n", "Delivery Type", dType);
            writer.printf("%-25s: ₹%.2f\n", "Fare", fare);
            writer.println(CYAN+"=================================");
            writer.close();
        } catch (IOException e) {
            System.out.println(RED+"Error writing invoice: " + e.getMessage());
        }
    }

    public static int generateBookingId() {
        return 100000 + new Random().nextInt(900000);
    }

    public static boolean isValidName(String name) {
        if (name == null) return false;
        name = name.trim();
        if (name.isEmpty()) return false;

        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);
            if (!Character.isLetter(ch) && ch != ' ') {
                return false;
            }
        }
        return true;
    }

    public static double getDistanceInKm(String origin, String destination, String apiKey) {
        try {
            origin = origin.trim().replace(" ", "+");
            destination = destination.trim().replace(" ", "+");


            String urlStr = "https://maps.googleapis.com/maps/api/distancematrix/json?origins="
                    + origin + "&destinations=" + destination + "&key=" + apiKey;

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");


            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
            JSONObject json = new JSONObject(response.toString());
            JSONArray rows = json.getJSONArray("rows");
            JSONObject elements = rows.getJSONObject(0).getJSONArray("elements").getJSONObject(0);

            if (elements.getString("status").equals("OK")) {
                JSONObject distance = elements.getJSONObject("distance");
                double distanceInMeters = distance.getDouble("value");
                return distanceInMeters / 1000.0;
            } else {
                System.out.println(RED+"Error fetching distance: " + elements.getString("status"));
                return -1;
            }

        } catch (Exception e) {
            System.out.println(RED+"Error in getDistanceInKm: " + e.getMessage());
            return -1;
        }
    }

    public static void managePersonalDetails() throws Exception {
        System.out.println();
        System.out.println(BLUE+"1.Update Password");
        System.out.println("2.Update Mobile Number");
        System.out.println("3.Back");
        System.out.print(WHITE+"Enter Choice : ");
        String choice = sc.nextLine();
        switch (choice) {
            case "1": {
                while (true) {
                    System.out.println();
                    System.out.println(BLUE+"Enter new Password");
                    String password = sc.nextLine();
                    System.out.println("Enter Confirm Password");
                    String confirmPassword = sc.nextLine();
                    if (password.length() == 0 || confirmPassword.length() == 0) {
                        System.out.println(RED+"Password or Confirm Password is empty");
                        continue;
                    }
                    if (password.equals(confirmPassword)) {
                        String update="Update user set password='"+password+"'"+"where email='"+email+"'";
                        Statement stmt = con.createStatement();
                        int r=stmt.executeUpdate(update);
                        if(r>0){
                            System.out.println(GREEN+"Password updated successfully");
                        }
                        else{
                            System.out.println(RED+"Password update failed");
                        }
                        break;
                    } else {
                        System.out.println(RED+"Passwords do not match");
                    }
                }
                managePersonalDetails();
                break;
            }
            case "2":{
                long mobile=0;
                System.out.println();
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
                        sc.next();
                    }
                }
                String update="update user set mobileNumber=? where email=?";
                PreparedStatement stmt = con.prepareStatement(update);
                stmt.setLong(1, mobile);
                stmt.setString(2, email);
                int r=stmt.executeUpdate();
                if(r>0){
                    System.out.println(BLUE+"Mobile number updated successfully");
                }
                else{
                    System.out.println(RED+"Mobile number update failed");
                }
                managePersonalDetails();
                break;
            }
            case "3":{
                System.out.println();
                userMenu(email);
                break;
            }
            default:
                System.out.println(RED+"Invalid choice");
                managePersonalDetails();
                break;

        }
    }
}