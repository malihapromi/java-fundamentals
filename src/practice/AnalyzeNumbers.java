package practice;

public class AnalyzeNumbers {
    public static void main(String[] args) {
        // Scanner input
        java.util.Scanner input = new java.util.Scanner(System.in);
        // Promt the user to put the the number of elements in the array
        System.out.println("Enter the number of items : ");
        // the number of items will be denoted as n
        int n = input.nextInt();
        // the number of elements inside will be of double datatype and refVariable is numbers eg 1.2 , 3.6 etc
        double[] numbers = new double[n]; // double datatype elements inside the arraylist numbers
        //initializing double sum = 0
        double sum = 0;

        //Ask the user to put numbers of double data type
        System.out.println("Enter the numbers : ");

        for (int i = 0; i < n ; i++) {
            numbers[i] = input.nextDouble();
            sum += numbers[i];
        }
        double average = sum/n;     // get average

        int count = 0; // Number of elements above average
        for (int i = 0; i < n; i++)
            if (numbers[i] > average)
                count++;
        System.out.println("Average is " + average);
        System.out.println("Number of elements above the average is " + count);
        
    }
}
