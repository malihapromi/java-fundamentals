package practice;

import java.util.Scanner;
public class PassTwoDimensionalArrays {
    public static void main(String[] args){
        int[][] m = getArray(); //the statement getArray invokes getArray
        System.out.println("Sum of all elements is " + sum(m));

    }
    public static int[][] getArray() {
        //Create a scanner obje t and take user input
        Scanner input = new Scanner(System.in);
         //Enter Array values
        int [][] m = new int [3] [4]; // we created a Row 3 amd column 4 matrix or m
        System.out.println("Enter " + m.length + " rows and " + m[0].length + " columns: ");
        // create a outer for loop
        for (int i = 0; i < m.length; i++)
            //create an inner loop
            for (int j =0; j < m[i].length; j++)
                m [i][j] = input.nextInt();

            return m;
    }
    public static int sum(int[][] m) {
        int total =0;
        for (int row =0; row < m.length; row++) {
            for(int column = 0; column < m[row].length; column++) {
                total += m[row][column];
            }
        }
        return total;

    }

            }
