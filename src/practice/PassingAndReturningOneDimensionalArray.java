package practice;

public class PassingAndReturningOneDimensionalArray {
    public static void main(String[] args) {
        //I have given an array named marks with a list.
        int[] marks = {22, 66, 33, 99, 88, 77};
        display(marks);
        //create an integer array and declare it as revmarks
        //int[] revMarks; //the array returned by the reverse array method will be stored in this revMarks variable
        //revMarks[] = reverseArray(marks);
        System.out.println("Reversed array elements: ");
        //display(revMarks);
        //but we can directly call in the display method
        display(reverseArray(marks));
    }

    public static void display(int[] input) {
        for (int counter = 0; counter < input.length; counter++) {
            System.out.println(input[counter]);
        }
    }

    //We will reverse the numbers by creating another array and return it in m
    public static int[] reverseArray(int[] input) { // because we are going to reverse the elements of input array
        //create another array here because we dont want to reverse
        //the element in this input array.We want to reverse the element and then store it in another array
        //and return that array
        int[] reverse = new int[input.length]; // specify the length inside the bracket which is equal to the length of
        for (int i = 0, j = reverse.length - 1; i < input.length; i++, j--) { //use two variables,one for the input array and one for the reverse array
// j is gonna contain a value which will indicate the last position of the reverse array
            //inside the for loop store the elements in reverse array
            reverse[j] = input[i]; // after the for loop reverse array is going to coitain all the elements of input array in reverse order

        }
        return reverse;
    }
}
