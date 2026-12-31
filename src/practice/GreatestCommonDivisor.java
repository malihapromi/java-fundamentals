package practice;

import java.util.Scanner;

public class GreatestCommonDivisor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first integer : " );
        int num1 = input.nextInt();
        System.out.println("Enter the second integer : " );
        int num2 = input.nextInt();
        System.out.println("The Greatest Common Divisor for  " + num1 + " and " + num2 + " is " + greatestCommonDivisor(num1, num2));

        greatestCommonDivisor(num1,num2);

    }
    public static int greatestCommonDivisor(int num1, int num2){
        int GCD = 0; int i;
        if (num1<= 0 || num2 <= 0){
            return 0;
        }
        else if (num1 == num2){
            return num1;
        }
        else {
            for ( i = 1; i <= num1 && i <= num2; i++) {
                if ( num1 % i == 0 &&  num2 % i == 0) {
                    GCD = i;
            }

            }
            return GCD;
        }

    }
}
