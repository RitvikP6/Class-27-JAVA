// FIBONACCI SERIES...
// WITH THE HELP OF RECURSION...
// USING THE JAVA PROGRAMMING LANGUAGE...
// FORMULA: F(n) = F(n-1) + F(n-2)...

import java.util.Scanner;
 
public class act2 {
    static int n1 = 0, n2 = 1, n3 = 0;
    static void printFibonacci(int count) {
        if (count > 0) {
            n3 = n1 + n2;
            System.out.print(" " + n3);
            n1 = n2;
            n2 = n3;
            printFibonacci(count - 1);
        }
    }
    public static void main(String args[]) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number of Fibonacci numbers to print:");
        int count = scn.nextInt();

        System.out.print(n1 + "" + n2);
        printFibonacci(count - 2);
}
}
