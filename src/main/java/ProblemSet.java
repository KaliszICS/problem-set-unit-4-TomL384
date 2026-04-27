
/**
 * File Name: Problem Set Unit4
 * Author: Tom Leung
 * Date Created: April 20, 2026
 * Date Last Edited: April 20, 2026
 */
import java.util.Scanner;
import java.util.Random;

public class ProblemSet {
	public static void main(String args[]) {

		Scanner ip = new Scanner(System.in);
		Random r = new Random();
		int score = 0;
		int rounds = 0;

		System.out.println("Welcome to the High Low Guessing Game.\n");

		System.out.print("Input a number of rounds to play: ");

		while (!(ip.hasNextInt())) {
			ip.nextLine();
			System.out.println("Invalid Input!");
			System.out.print("Input a number of rounds to play: ");
		}

		rounds = ip.nextInt();
		ip.nextLine();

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

		System.out.println("What Range would you like to play between (#-#)?");
		String range = ip.nextLine();
		boolean a = true ;
		String min = "" ;
		String max = "" ;

		while (a == true){
			range = range.replace(" ", "");
			String r2 = range.substring(1);	
			int mid = r2.indexOf("-");
			String dash = r2.substring(mid,mid+1);
			int dcount = dashcount(range);

			min = range.substring(0,mid+1);
			max = range.substring(mid + 2);
			boolean isInt1 =isInt(min);
			boolean isInt2 =isInt(max);
			System.out.println(range);
			System.out.println(r2);
			System.out.println(mid);
			System.out.println(dash);
			System.out.println(min);
			System.out.println(max); 
			System.out.println(isInt1);
			System.out.println(isInt2);


			if (!range.contains("-") || dcount > 3 || range.length() < 3 || min.length() < 1 || max.length() < 1 || 
			isInt1 == false || isInt2 == false || !dash.equals("-") || (Integer.parseInt(max) - Integer.parseInt(min)) < 2|| 
			min.indexOf("-") != min.lastIndexOf("-") || max.indexOf("-") != max.lastIndexOf("-")){
				System.out.println("\nInvalid Input!");
			    System.out.println("What Range would you like to play between (#-#)?");
			    range = ip.nextLine();
			}

			else{
				a = false;
			}

			
		}
		
	

		for (int i1 = 1; i1 <= rounds; i1++) {
			System.out.println("Round " + i1 + ":" + "\n");

			int high1 = 0;
			int high2 = Integer.parseInt(max) ;
			int low1 = Integer.parseInt(min) ;
			int low2 = 0;
			int even = 0;

			String opt1 = "11 to 20";
			String opt2 = "0 to 9";
			String opt3 = "10";

			System.out.println("Please select High, Low or Even:\r\n" + //
						"1. High (\"" + opt1 + "\")\r\n" + //
						"2. Low (\"" + opt2 + "\")\r\n" + //
						"3. Even(\"" + opt3 + "\")\r\n" + //
						"");

			while (!(ip.hasNextInt())) {
				ip.nextLine();
			    System.out.println("Invalid Input!");
			    System.out.println("Please select High, Low or Even:\r\n" + //
						"1. High (\"" + opt1 + "\")\r\n" + //
						"2. Low (\"" + opt2 + "\")\r\n" + //
						"3. Even(\"" + opt3 + "\")\r\n" + //
						"");
		        }

			int selection = ip.nextInt();
			ip.nextLine();

			while (selection < 1 || selection > 3) {
				System.out.println("Invalid Input!");
				System.out.println("Please select High, Low or Even:\r\n" + //
							"1. High (\"" + opt1 + "\")\r\n" + //
							"2. Low (\"" + opt2 + "\")\r\n" + //
							"3. Even(\"" + opt3 + "\")\r\n" + //
							"");
				selection = ip.nextInt();
				ip.nextLine();
				}

			int ans = r.nextInt(21);
			int min = 0;
			int max = 0;
			String status = "correct";
			if (selection == 1) {
				min = 11;
				max = 20;
				}
			if (selection == 2) {
				min = 0;
				max = 9;
				}
			if (selection == 3) {
				min = 10;
				max = 10;
				}

			if (min <= ans && ans <= max) {
				status = "correct";
				score = score + 1;
				} 
			else {
				status = "incorrect";
				}
			System.out.println("\nThe number was " + ans + ", You were " + status + "." + "\nCurrent Score: "
						+ score + "\n");

			}
		System.out.println("Total Score: " + score +
				"\nCongratulations you got " + score + " out of " + rounds + " rounds right!");

		if (score / rounds >= 0.5) {
			System.out.println("You have won the Game, you got a total ");
		}
	}

	public static boolean isInt (String s1){
		boolean b1 = true;
		for (int i1 =0; i1 < s1.length(); i1++){
			char c1 = s1.charAt(i1);
			int asc = (int)c1;
			if ((asc > 57 && asc != 45)|| (asc < 48 && asc != 45)){
				b1 = false;
			}
		}
		return b1;

	}

	public static int dashcount (String s1){
		int count = 0;
		for (int i1 =0; i1 < s1.length(); i1++){
			char c1 = s1.charAt(i1);
			int asc = (int)c1;
			if (asc == 45){
				count = count + 1;
			}
		}
		return count;

	}



}
