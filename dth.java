/*=================================================
 FILE: dth.java
 AUTHOR: Axel Troy A. Carabio
 COPYRIGHT:09/22/2025
 DESCRIPTION: A program that computes decimal number 
 into hexadecimal number
 ==================================================*/

package DecToHex;
import java.util.Scanner;

public class dth {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        if(scan.hasNextInt()) { //so the input that is accepted are integers only
        int decimal = scan.nextInt();

        String hex = "";

        int number = decimal;
        while (number > 0) {
            int remainder = number % 16;
            char hexChar;

            if (remainder < 10) {
                hexChar = (char) ('0' + remainder); // 0-9
            } else {
                hexChar = (char) ('A' + (remainder - 10)); // A-F
            }

            hex = hexChar + hex; // prepend to result
            number = number / 16;
        }

        System.out.println("Hexadecimal number: " + hex);

       
        }else 
        	System.out.println("Enter Integers only!");
    }
}