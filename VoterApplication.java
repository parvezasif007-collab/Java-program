package Practise;
import java.util.Scanner;

	public class VoterApplication {

	    static String checkEligibility(String citizenship, int age) {
	        if (!citizenship.equals("Indian")) {
	            return "You are not eligible";
	        } else {
	            if (age >= 18) {
	                return "You are eligible for Voter ID";
	            } else {
	                return "You are not eligible for Voter ID";
	            }
	        }
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter your Citizenship:");
	        String citizenship = sc.next();

	       int age=0;

	        if (citizenship.equals("Indian")) {
	            System.out.println("Enter your Age:");
	            age = sc.nextInt();
	        }

	        System.out.println(checkEligibility(citizenship, age));
	    }
	}
	
