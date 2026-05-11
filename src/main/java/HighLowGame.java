/**
 * File Name: Problem Set Unit4
 * Author: Tom Leung
 * Date Created: April 20, 2026
 * Date Last Edited: April 20, 2026
 */
import java.util.Scanner;
import java.util.Random;

public class HighLowGame {
	public static void main(String args[]) {

		Scanner ip = new Scanner(System.in);
		Random r = new Random();
		int score = 0;    // Tracks player's score
		int rounds = 0;   // Number of rounds to play

		System.out.println("Welcome to the High Low Guessing Game.\n");

		// INPUT: Number of rounds
		System.out.print("Input a number of rounds to play: ");

		// Validate integer input
		while (!(ip.hasNextInt())) {
			ip.nextLine();
			System.out.println("Invalid Input!");
			System.out.print("Input a number of rounds to play: ");
		}

		rounds = ip.nextInt();
		ip.nextLine();

		// Ensure rounds >= 1
		while (rounds < 1) {
			System.out.println("Invalid Input!");
			System.out.print("Input a number of rounds to play: ");
			while (!(ip.hasNextInt())) {
				ip.nextLine();
				System.out.println("Invalid Input!");
				System.out.print("Input a number of rounds to play: ");
			}
			rounds = ip.nextInt();
			ip.nextLine();
		}

		System.out.println("");


		// INPUT: Range (min-max)
		System.out.println("What Range would you like to play between (#-#)?");
		String range = ip.nextLine();
		boolean a = true ;
		String min = "" ;
		String max = "" ;

		// Validate range format
		while (a == true) {
			// set up variables for later checking
			range = range.replace(" ", "");
			String r2 = range.substring(1);
			int middle = r2.indexOf("-");
			String dash = r2.substring(middle,middle+1);
			int dcount = dashcount(range);

			min = range.substring(0,middle+1);
			max = range.substring(middle + 2);
			boolean isInt1 =isInt(min);
			boolean isInt2 =isInt(max);

			// Check all invalid conditions
			if (dcount == 0 || dcount > 3 || range.length() < 3 || min.length() < 1 || max.length() < 1 ||
			        isInt1 == false || isInt2 == false || !dash.equals("-") || (Integer.parseInt(max) - Integer.parseInt(min)) < 2||
			        min.indexOf("-") != min.lastIndexOf("-") || max.indexOf("-") != max.lastIndexOf("-")) {
				System.out.println("\nInvalid Input!");
				System.out.println("What Range would you like to play between (#-#)?");
				range = ip.nextLine();
			}

			else {
				a = false;
			}

		}

		// Convert validated range into integers
		int min1 = Integer.parseInt(min);
		int max1 = Integer.parseInt(max);

		// Caculate midpoint
		double mid = (min1 + max1) / 2.0;

		int evenLow, evenHigh;

		// If midpoint is whole number → single even value
		if (mid % 1 == 0) {
			evenLow = (int) mid;
			evenHigh = (int) mid;
		}
		// If midpoint is decimal → two "even" values
		else {
			evenLow = (int) Math.floor(mid);
			evenHigh = (int) Math.ceil(mid);
		}

		int highStart = evenHigh + 1;   // start of high range
		int lowEnd = evenLow - 1;      // end of low range


		// GAME LOOP
		for (int i1 = 1; i1 <= rounds; i1++) {
			System.out.println("Round " + i1 + ":" + "\n");

			// Display options
			System.out.println("Please select High, Low or Even:");
			System.out.println("1. High (" + highStart + " to " + max1 + ")");
			System.out.println("2. Low (" + min1 + " to " + lowEnd + ")");
			System.out.println("3. Even (" + (evenLow == evenHigh ? evenLow : evenLow + " & " + evenHigh) + ")");

			// Validate choice input
			while (!(ip.hasNextInt())) {
				ip.nextLine();
				System.out.println("Invalid Input!");
				System.out.println("Please select High, Low or Even:");
				System.out.println("1. High (" + highStart + " to " + max1 + ")");
				System.out.println("2. Low (" + min1 + " to " + lowEnd + ")");
				System.out.println("3. Even (" + (evenLow == evenHigh ? evenLow : evenLow + " & " + evenHigh) + ")");
			}

			int choice = ip.nextInt();
			ip.nextLine();

			while (choice < 1 || choice > 3) {
				System.out.println("Invalid Input!");
				System.out.println("Please select High, Low or Even:");
				System.out.println("1. High (" + highStart + " to " + max1 + ")");
				System.out.println("2. Low (" + min1 + " to " + lowEnd + ")");
				System.out.println("3. Even (" + (evenLow == evenHigh ? evenLow : evenLow + " & " + evenHigh) + ")");

				choice = ip.nextInt();
				ip.nextLine();
			}

			// Generate random number within range
			int number = r.nextInt(max1 - min1 + 1) + min1;

			String status = "incorrect";

			// Check correctness
			if (choice == 1 && number >= highStart && number <= max1) {
				status = "correct";
				score = score + 1;
			}
			else if (choice == 2 && number >= min1 && number <= lowEnd) {
				status = "correct";
				score = score + 1;
			}
			else if ((choice == 3 && number == evenLow) || (choice == 3 && number == evenHigh)) {
				status = "correct";
				score = score + 1;
			}

			// Display result
			System.out.println("\nThe number was " + number + ", You were " + status + "." + "\nCurrent Score: "
			                   + score + "\n");
		}

		// FINAL RESULT
		System.out.println("Total Score: " + score);

		if (score >= rounds / 2.0) {
			System.out.println("Congratulations you got " + score + " out of " + rounds + " rounds right!");
		}
		else {
			System.out.println("You got " + score + " out of " + rounds + " correct. Better Luck next time.");
		}

	}

// Helper: Check if string is integer
	public static boolean isInt (String s1) {
		boolean b1 = true;
		for (int i1 =0; i1 < s1.length(); i1++) {
			char c1 = s1.charAt(i1);
			int asc = (int)c1;
			if ((asc > 57 && asc != 45)|| (asc < 48 && asc != 45)) {
				b1 = false;
			}
		}
		return b1;

	}

// Helper: Count dashes (-)
	public static int dashcount (String s1) {
		int count = 0;
		for (int i1 =0; i1 < s1.length(); i1++) {
			char c1 = s1.charAt(i1);
			int asc = (int)c1;
			if (asc == 45) {
				count = count + 1;
			}
		}
		return count;

	}



}
