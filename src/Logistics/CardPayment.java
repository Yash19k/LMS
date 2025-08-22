package Logistics;
import java.util.*;
import static Logistics.AnsiColors.*;
public class CardPayment implements Payment {
    private String cardNumber;
    private String cvv;
    private String expiryDate;
    @Override
    public boolean pay(double amount) {
        Scanner sc=new Scanner(System.in);

        while (true) {
            System.out.print(BLUE+"Enter 16 Digit Card Number: ");
            cardNumber = sc.nextLine().trim();
            if (cardNumber.length() == 16 && cardNumber.chars().allMatch(Character::isDigit)) {
                if (isValidLuhn(cardNumber)) {
                    System.out.println(BLUE+"Valid Card Number: " + cardNumber);
                    break;
                } else {
                    System.out.println(RED+"Invalid! Card number failed Luhn's algorithm check.");
                }
            } else {
                System.out.println(RED+"Invalid! Card number must be exactly 16 digits (0–9 only).");
            }
        }
        while (true) {
            System.out.println(BLUE+"Enter 3 Digit CVV:");
            cvv = sc.nextLine();

            if (cvv.length() == 3) {
                boolean isValid = true;
                for (int i = 0; i < cvv.length(); i++) {
                    if (!Character.isDigit(cvv.charAt(i))) {
                        isValid = false;
                        break;
                    }
                }
                if (isValid) {
                    System.out.println(BLUE+"Valid CVV: " + cvv);
                    break;
                } else {
                    System.out.println(RED+"Invalid! CVV must contain only digits.");
                }
            } else {
                System.out.println(RED+"Invalid! CVV must be exactly 3 digits.");
            }
        }
        while (true) {
            System.out.println(BLUE+"Enter Expiry Date (MM/YY):");
            expiryDate = sc.nextLine();

            if (expiryDate.length() == 5 && expiryDate.charAt(2) == '/') {
                String mm = expiryDate.substring(0, 2);
                String yy = expiryDate.substring(3, 5);

                boolean isValid = true;

                // check digits in MM
                for (int i = 0; i < 2; i++) {
                    if (!Character.isDigit(mm.charAt(i))) {
                        isValid = false;
                        break;
                    }
                }
                for (int i = 0; i < 2; i++) {
                    if (!Character.isDigit(yy.charAt(i))) {
                        isValid = false;
                        break;
                    }
                }
                if (isValid) {

                    int month = Integer.parseInt(mm);
                    if (month >= 1 && month <= 12) {
                        System.out.println(BLUE+"Valid Expiry Date: " + expiryDate);
                        break;
                    } else {
                        System.out.println(RED+"Invalid month! Must be 01–12.");
                    }
                } else {
                    System.out.println(RED+"Invalid expiry date! Use only digits.");
                }
            } else {
                System.out.println(RED+"Invalid format! Use MM/YY.");
            }
        }
        System.out.println(GREEN+"Paid Rs." + amount + " using Card: " + cardNumber);
        return true;
    }
        public static boolean isValidLuhn(String cardNumber) {
            int sum = 0;
            boolean alternate = false;

            for (int i = cardNumber.length() - 1; i >= 0; i--) {
                int n = cardNumber.charAt(i) - '0';

                if (alternate) {
                    n *= 2;
                    if (n > 9) {
                        n -= 9;
                    }
                }
                sum += n;
                alternate = !alternate;
            }
            return (sum % 10 == 0);
        }

    }
