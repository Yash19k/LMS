package Logistics;

import java.util.Random;
import java.util.Scanner;
import static Logistics.AnsiColors.*;
public class UpiPayment implements Payment {
    private String upiId;



    @Override
    public boolean pay(double amount) {
        Scanner sc = new Scanner(System.in);
        String upiId = "";
        while (true) {
            System.out.println(BLUE+"Enter your UPI ID (example: name@upi):");
            upiId = sc.nextLine();

            if (upiId.contains("@") && upiId.length() > 5) {
                System.out.println(GREEN+"UPI ID accepted: " + upiId);
                break;
            } else {
                System.out.println(RED+"Invalid UPI ID! Try again.");
            }
        }


        Random rand = new Random();
        int otp = 1000 + rand.nextInt(9000);
        System.out.println(WHITE+"Your OTP is: " + otp);


        int attempts = 3;
        boolean success = false;

        while (attempts > 0) {
            System.out.println(WHITE+"Enter the 4-digit OTP (Attempts left: " + attempts + "):");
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
                        System.out.println(GREEN+"Payment Successful!");
                        success = true;
                        break;
                    } else {
                        System.out.println(RED+"Wrong OTP!");
                        attempts--;
                    }
                } else {
                    System.out.println(RED+"Invalid input! Enter only digits.");
                    attempts--;
                }
            } else {
                System.out.println(RED+"OTP must be exactly 4 digits.");
                attempts--;
            }
        }

        if (!success) {
            System.out.println(RED+"Payment Failed! Maximum attempts reached.");
            return false;
        }
        return  true;
    }
}
