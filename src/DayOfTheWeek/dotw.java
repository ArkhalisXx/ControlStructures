/*=================================================
 FILE: dotw.java
 AUTHOR: Axel Troy A. Carabio
 COPYRIGHT:09/22/2025
 DESCRIPTION: Tells the user the day of the week of 
 the inputed date
 ==================================================*/

package DayOfTheWeek;
import java.util.Scanner;

public class dotw {
	public static void main(String[] args) {
		
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter year (e.g., 2012): ");
        if(scan.hasNextInt()) { //so the input that is accepted are integers only
        int year = scan.nextInt();

        System.out.print("Enter month (1-12): ");
        if(scan.hasNextInt()) { //so the input that is accepted are integers only
        int month = scan.nextInt();
        if(month > 0 && month < 13) { //to accept within the bounded parameters
        
        System.out.print("Enter the day of the month (1-31): ");
        if(scan.hasNextInt()) { //so the input that is accepted are integers only
        int day = scan.nextInt();
        if(day > 0 && day < 32) { //to accept within the bounded parameters

        // Adjust for January and February
        if (month == 1) {
            month = 13;
            year -= 1;
        } else if (month == 2) {
            month = 14;
            year -= 1;
        }

        int q = day;
        int m = month;
        int k = year % 100;      // Year of the century
        int j = year / 100;      // Zero-based century

        // Zeller's formula
        int h = (q + (26 * (m + 1)) / 10 + k + (k / 4) + (j / 4) + (5 * j)) % 7;

        // Day names
        String[] days = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};

        // Output
        System.out.println("Day of the week is " + days[h]);
        }else
        	System.out.println("Enter only in the accepted parameters");
        }else
        	System.out.println("Enter Integers only!");
        }else
        	System.out.println("Enter only in the accepted parameters");
        }else
        	System.out.println("Enter Integers only!");
       
        }else
        	System.out.println("Enter Integers only!");
    }

}
