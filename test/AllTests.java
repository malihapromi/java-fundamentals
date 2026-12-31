import algorithms.*;
import datastructures.*;
import practice.GreatestCommonDivisor;
import shapes.Circle;
import vehicles.*;
import java.util.*;

/** Small checks that need no external library. */
public class AllTests {
    static int passed = 0, failed = 0;

    static void check(String name, boolean ok) {
        if (ok) passed++; else { failed++; System.out.println("FAILED: " + name); }
    }

    public static void main(String[] args) {
        check("153 is Armstrong", NumberAndArrayTasks.isArmstrongNumber(153));
        check("154 is not Armstrong", !NumberAndArrayTasks.isArmstrongNumber(154));
        check("gcd(18,21)", NumberAndArrayTasks.greatestCommonDivisor(18, 21) == 3);
        check("gcd with zero", NumberAndArrayTasks.greatestCommonDivisor(0, 2) == 0);
        check("posMin returns first minimum", NumberAndArrayTasks.posMin(new int[]{50, 10, 30, 10}) == 1);
        check("posMin of empty array", NumberAndArrayTasks.posMin(new int[]{}) == -1);
        check("array to string", NumberAndArrayTasks.toString(new int[]{1, 2}).equals("[1, 2]"));
        check("practice gcd(12,18)", GreatestCommonDivisor.greatestCommonDivisor(12, 18) == 6);

        Random r = new Random(1);
        for (int run = 0; run < 200; run++) {
            Integer[] a = new Integer[r.nextInt(40)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(50);
            Integer[] expected = a.clone(), b = a.clone();
            Arrays.sort(expected);
            Sorting.quickSort(a);
            Sorting.mergeSort(b, Comparator.<Integer>naturalOrder());
            check("quickSort", Arrays.equals(a, expected));
            check("mergeSort", Arrays.equals(b, expected));
        }

        check("palindrome", PalindromeStack.isPalindrome("A man, a plan, a canal: Panama."));
        check("no palindrome", !PalindromeStack.isPalindrome("This is no palindrome"));

        LinkedNode<String> n = new LinkedNode<>("Monday");
        n.setNextNode(new LinkedNode<>("Tuesday"));
        check("linked nodes", n.toText().equals("Monday,Tuesday"));

        int[][] m = {{1, 1, 0}, {0, 0, 1}, {0, 0, 0}};
        MatrixGraph g = new MatrixGraph();
        check("inDegree", g.inDegree(1, m) == 1);
        check("outDegree", g.outDegree(0, m) == 2);
        check("adjacent", g.adjacent(0, m).equals(Arrays.asList(0, 1)));

        TreeNode<String> leaf = new TreeNode<>("leaf");
        TreeNode<String> root = new TreeNode<>("root", leaf, null);
        check("tree root", leaf.getRoot() == root);

        check("bus doors", new Bus(false, false).getNumberOfDoors() == 2);
        check("car doors", new Car(false, false).getNumberOfDoors() == 4);
        check("motorcycle doors", new Motorcycle(false, false).getNumberOfDoors() == 0);
        Bus bus = new Bus(false, false);
        bus.toggle_wiper(); bus.openTrunk(); bus.lockAllDoors();
        check("bus state", bus.getWiperState() && bus.getTrunkState() && bus.getDoorState(1));

        Circle c = new Circle(2, "blue");
        check("circle area", Math.abs(c.getArea() - 4 * Math.PI) < 1e-9);
        check("circle colour", c.getColor().equals("blue"));

        System.out.println("passed " + passed + ", failed " + failed);
        if (failed > 0) System.exit(1);
    }
}
