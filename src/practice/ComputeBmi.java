package practice;

import java.util.Scanner;

public class ComputeBmi {

    //create a new method public static void decideShape(<DATA_TYPE> <NAME>).
    public static String DecideShape(double BMI) {
        if (BMI < 18.5)
            //System.out.println("Underweight");
            return "Underweight";
        else if (BMI < 25)
            //System.out.println("Normal Weight");
            return "Normal Weight";
        else if (BMI < 30)
            //System.out.println("Overweight");
            return "Overweight";
        else
            //System.out.println("Obese");
        return "Obese";

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Promt the user to put weight in pounds
        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        //Promt the user to put height in inches
        System.out.print("Enter the height in inches: ");
        double height = input.nextDouble();

        final double KILOGRAMS_PER_POUND = 0.45359237; // Constant
        final double METERS_PER_INCH = 0.0254; // Constant

        //ComputeBmi
        double weightInKilograms = weight * KILOGRAMS_PER_POUND;
        double heightInMeters = height * METERS_PER_INCH;
        double bmi = weightInKilograms / (heightInMeters * heightInMeters);

        //Display Result
        System.out.println(" BMI is " + bmi);
        String results = DecideShape(bmi);
        System.out.println(" You are " + results);

    }
}
// In the last step, I called a method decideshape to decide what the users shape is. Then put datatype and variables (BMI) which is why I had to change from bmi to BMI to all the if else statements.Otherwise it would show an error. But I didnt call this method from main.Which is why I wrote Decideshape(bmi) but the program would want Double BMI.The program will still run because i put system.out beforehand.Now i want to cansel out systemout from my method and i want to return values.I commented out sys out and returned result. But the results are in strings which is why i had to
//remove void and added Strings because the result will be in strings. Lastly, i have to put another sys out in main method.But before that i changed DecideShape (Bmi) to Strings results = DecideShape(bmi); from my method because i made changes in my method.
