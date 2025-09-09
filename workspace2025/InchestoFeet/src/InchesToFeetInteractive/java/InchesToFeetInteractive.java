package InchesToFeetInteractive.java;

import java.util.Scanner;

public class InchesToFeetInteractive {
    public static void main(String[] args) {
        final int INCHES_IN_FOOT = 12;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number of inches: ");
        int inches = scanner.nextInt();

        int feet = inches / INCHES_IN_FOOT;
        int remainingInches = inches % INCHES_IN_FOOT;

        System.out.println(inches + " inches is " + feet + " feet and " + remainingInches + " inches.");

        scanner.close();
    }
}
