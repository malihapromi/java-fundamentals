import algorithms.NumberAndArrayTasks;
import algorithms.PalindromeStack;
import algorithms.Sorting;
import datastructures.LinkedNode;
import datastructures.MatrixGraph;
import datastructures.TreeNode;
import practice.GreatestCommonDivisor;
import shapes.Circle;
import vehicles.Bus;
import vehicles.Car;
import vehicles.Motorcycle;
import java.util.Arrays;
import java.util.Comparator;

public class AllTests {
    static int failed = 0;

    public static void check(String name, boolean result) {
        if (result) {
            System.out.println(name + ": ok");
        } else {
            System.out.println(name + ": FAILED");
            failed++;
        }
    }

    public static void main(String[] args) {
        //Testing numbers and arrays
        check("Armstrong 153", NumberAndArrayTasks.isArmstrongNumber(153));
        check("Armstrong 154", !NumberAndArrayTasks.isArmstrongNumber(154));
        check("GCD of 18 and 21", NumberAndArrayTasks.greatestCommonDivisor(18, 21) == 3);
        check("GCD with 0", NumberAndArrayTasks.greatestCommonDivisor(0, 2) == 0);
        check("GCD of 12 and 18", GreatestCommonDivisor.greatestCommonDivisor(12, 18) == 6);
        int[] numbers = {50, 10, 30, 10};
        check("Position of minimum", NumberAndArrayTasks.posMin(numbers) == 1);

        //Testing sorting
        Integer[] a = {90, 56, 67, 7, 89, 70, 7, 8};
        Integer[] b = {90, 56, 67, 7, 89, 70, 7, 8};
        Integer[] sorted = {7, 7, 8, 56, 67, 70, 89, 90};
        Sorting.quickSort(a);
        Sorting.mergeSort(b, Comparator.naturalOrder());
        check("QuickSort", Arrays.equals(a, sorted));
        check("MergeSort", Arrays.equals(b, sorted));

        //Testing palindrome
        check("Palindrome Hannah", PalindromeStack.isPalindrome("Hannah"));
        check("Palindrome Elevator", !PalindromeStack.isPalindrome("Elevator"));

        //Testing linked nodes, tree and graph
        LinkedNode<String> monday = new LinkedNode<String>("Monday");
        monday.setNextNode(new LinkedNode<String>("Tuesday"));
        check("Linked nodes", monday.toText().equals("Monday,Tuesday"));

        TreeNode<String> child = new TreeNode<String>("child");
        TreeNode<String> root = new TreeNode<String>("root", child, null);
        check("Root of the tree", child.getRoot() == root);

        int[][] matrix = {{1, 1, 0}, {0, 0, 1}, {0, 0, 0}};
        MatrixGraph graph = new MatrixGraph();
        check("In degree", graph.inDegree(1, matrix) == 1);
        check("Out degree", graph.outDegree(0, matrix) == 2);
        check("Adjacent vertices", graph.adjacent(0, matrix).equals(Arrays.asList(0, 1)));

        //Testing vehicles
        check("Doors of Bus", new Bus(false, false).getNumberOfDoors() == 2);
        check("Doors of Car", new Car(false, false).getNumberOfDoors() == 4);
        check("Doors of Motorcycle", new Motorcycle(false, false).getNumberOfDoors() == 0);

        //Testing circle
        Circle c = new Circle(2, "blue");
        check("Area of Circle", Math.abs(c.getArea() - 12.566) < 0.001);
        check("Color of Circle", c.getColor().equals("blue"));

        System.out.println("Failed tests: " + failed);
    }
}
