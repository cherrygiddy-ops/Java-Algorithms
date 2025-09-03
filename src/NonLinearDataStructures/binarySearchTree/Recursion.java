package NonLinearDataStructures.binarySearchTree;

public class Recursion {
    //Recursion is a technique for implementing repetition
    public static int factorial(int number){
        if (number==0)
            return 1;
        return number * factorial(number-1) ;
    }
}
