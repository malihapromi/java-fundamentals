package practice;

class Collatz{

    public static void main(String [] args){
        System.out.println("Collatz (recursive) with 15 returns: " + collatzRecursive(15));
        System.out.println("Collatz (iterative) with 15 returns: " + collatzIterative(15));
        System.out.println("Collatz (recursive) with 23 returns: " + collatzRecursive(23));
        System.out.println("Collatz (iterative) with 23 returns: " + collatzIterative(23));
    }

    public static int collatzRecursive(int num){
        System.out.println("----Collatz (Recursive)----");
        return collatzRecursiveHelper(num, 1);

    }

    public static int collatzRecursiveHelper(int num, int count){
        System.out.println("Recursive call " + count++ + " starts with num = " + num);
        if(num == 1)                // base case
            return 1;
        else if(num % 2 == 0)       // num is even
            return 1 + collatzRecursiveHelper(num / 2, count++);
        else if(num % 2 == 1)       // num is odd
            return 1 + collatzRecursiveHelper(3*num + 1, count++);
        return 0;
    }

    public static int collatzIterative(int num){
        System.out.println("----Collatz (Iterative)----");
        int result = 0;
        int count = 1; // counting the number of iterations
        while(true){
            System.out.println("Iteration " + count++ + " starts with num = " + num);
            if(num == 1){
                return result + 1;
            }
            else if(num % 2 == 0){  // num is even
                num = num / 2;
                result = result + 1;
            }
            else if(num % 2 == 1){  // num is odd
                result = result + 1;
                num = num * 3 + 1;
            }
            else                    //
                return result;
        }
    }

}
