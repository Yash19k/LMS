package Logistics;

import java.util.Random;
import java.util.Scanner;

public class UpiPayment implements Payment {
    private String upiId;



    @Override
    public boolean pay(double amount) {
        Scanner sc=new Scanner(System.in);
        String upiId = "";
        while (true) {
            System.out.println("Enter your UPI ID ");
            upiId = sc.nextLine();

            if (upiId.contains("@") && upiId.length() > 5) {
                System.out.println("UPI ID accepted: " + upiId);
                break;
            } else {
                System.out.println("Invalid UPI ID! Try again.");
            }
        }
        Random rand = new Random();
        int otp = 1000 + rand.nextInt(9000);
        System.out.println("Your OTP is: " + otp);
        while (true) {
            System.out.println("Enter the 4-digit OTP:");
            String userOtp = sc.nextLine();

            if (userOtp.length() == 4) {
                boolean isValid = true;
                for (int i = 0; i < 4; i++) {
                    if (!Character.isDigit(userOtp.charAt(i))) {
                        isValid = false;
                        break;
                    }
                }

                if (isValid) {
                    if (Integer.parseInt(userOtp) == otp) {
                        break;
                    } else {
                        System.out.println(" Wrong OTP! Try again.");
                    }
                } else {
                    System.out.println("Invalid input! Enter only digits.");
                }
            } else {
                System.out.println("OTP must be exactly 4 digits.");
            }
        }

        System.out.println("Paid Rs." + amount + " using UPI: " + upiId);
        return true;
    }
}
