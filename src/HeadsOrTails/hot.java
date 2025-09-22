/*=================================================
 FILE: hot.java
 AUTHOR: Axel Troy A. Carabio
 COPYRIGHT:09/22/2025
 DESCRIPTION: Coin flip simulation (heads or tails)
 ==================================================*/

package HeadsOrTails;

public class hot {
	    public static void main(String[] args) {
	        int heads = 0;
	        int tails = 0;

	        for (int i = 0; i < 2000000; i++) {
	            int flip = (int)(Math.random() * 2); //randomize 0 and 1 to simulate coin a coin flip
	            if (flip == 0) {
	                heads++; //giving the heads the value of 0
	            } else {
	                tails++; //giving the tails a value of 1
	            }
	        }

	        System.out.println("Number of heads: " + heads);
	        System.out.println("Number of tails: " + tails);
	    }
	}

