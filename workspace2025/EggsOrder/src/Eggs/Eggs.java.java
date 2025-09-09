package Eggs;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Eggs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 final double DOZEN_PRICE = 3.25;
	        final double SINGLE_EGG_PRICE = 0.45;
	        final int EGGS_IN_DOZEN = 12;

	        Scanner input = new Scanner(System.in);

	        System.out.print("Enter the number of eggs you are ordering: ");
	        int totalEggs = input.nextInt();

	        int dozens = totalEggs / EGGS_IN_DOZEN;
	        int looseEggs = totalEggs % EGGS_IN_DOZEN;

	        double totalCost = (dozens * DOZEN_PRICE) + (looseEggs * SINGLE_EGG_PRICE);

	        DecimalFormat df = new DecimalFormat("0.00");

	        System.out.println("You ordered " + totalEggs + " eggs.");
	        System.out.println("That’s " + dozens + " dozen at $" + DOZEN_PRICE + " per dozen and " +
	                looseEggs + " loose eggs at 45 cents each for a total of $" + df.format(totalCost) + ".");

	        input.close();
	}

}
