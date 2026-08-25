// kth permutation sequence of numbers from 1 to n
import java.util.*;

public class acp {

    public static String getPermutation(int n, int k) {
        List<Integer> numbers = new ArrayList<>();

        // Store numbers 1 to n
        for (int i = 1; i <= n; i++) {
            numbers.add(i);
        }

        // Calculate (n-1)!
        int factorial = 1;
        for (int i = 1; i < n; i++) {
            factorial *= i;
        }

        // Convert k to 0-based indexing
        k--;

        StringBuilder result = new StringBuilder();

        for (int i = n; i > 0; i--) {

            // Find which block k belongs to
            int index = k / factorial;

            result.append(numbers.get(index));
            numbers.remove(index);

            // Update k
            k = k % factorial;

            // Calculate next factorial
            if (i > 1) {
                factorial /= (i - 1);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        System.out.println("The " + k + "th permutation is: "
                + getPermutation(n, k));

        sc.close();
    }
}