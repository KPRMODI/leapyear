import java.util.Scanner;

public class leapyear {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) { // Gets int input
        System.out.print(prompt); //Gets input
        return scanner.nextInt();
    }

    public static void main(String[] args){
        int year = getIntInput("Enter a year: "); // Input for year
        
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) { 
            // Checks if year is divisible by 4, checks if year divided by 100 isint 4 or else it is false, and then checks
            // If year is divisble by 400 with an or statement to see if it is true or not
            System.out.print(year + " is a Leap Year"); // Prints out leap year
        }
        else {
            System.out.print(year + " is not a Leap Year"); // Prints its not a leap year
        }
    }
}