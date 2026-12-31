package practice;

import java.util.Scanner;

public class LeapYear {
    public static void main (String[] args) {

        //Create a Scanner
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year");

        //Input
        int year = input.nextInt();

        //Check if it is a leap year

        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || ( year % 400 == 0);

        //Display the Result
        System.out.println(year + " is a leap year? " + isLeapYear);

    }

}
