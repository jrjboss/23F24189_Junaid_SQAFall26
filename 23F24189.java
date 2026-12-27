package ar.garagebilling;

import java.math.BigDecimal;
import java.util.Scanner;
import java.util.NoSuchElementException;

class GarageBilling {

    static int readNumber(Scanner input, String prompt, int minimum) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                int number = Integer.parseInt(text);
                if (number >= minimum) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // Use the same message for text and fractional numbers.
            }
            System.out.println("Enter a whole number of at least " + minimum + ".");
        }
    }

    static BigDecimal readMoney(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.matches("[0-9]+([.][0-9]{1,3})?")) {
                return new BigDecimal(text);
            } else {
                System.out.println("Enter a non-negative amount with up to 3 decimal places, for example 2.500.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            calculateBill(input);
        } catch (NoSuchElementException ex) {
            System.out.println("Input closed. Bill cancelled.");
        }
    }

    static void calculateBill(Scanner input) {
        int count = readNumber(input, "Number of different parts: ", 0);
        BigDecimal partsTotal = BigDecimal.ZERO;

        for (int i = 0; i < count; i++) {
            System.out.println("Part " + (i + 1));
            BigDecimal price = readMoney(input, "Unit price in OMR: ");
            int quantity = readNumber(input, "Quantity: ", 1);
            BigDecimal cost = price.multiply(BigDecimal.valueOf(quantity));
            partsTotal = partsTotal.add(cost);
        }

        BigDecimal labour = readMoney(input, "Labour in OMR: ");
        BigDecimal bill = partsTotal.add(labour);
        System.out.println("Total bill: " + bill.setScale(3) + " OMR");
    }
}
