package Factorial;

public class Factorial {
    public int factorial(int n) {
        int result = 1;

        // Loop dari 1 sampai n
        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}
