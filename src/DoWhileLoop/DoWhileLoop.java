package DoWhileLoopNested;

public class DoWhileLoop {
    public int getOddNumbersAndSum(int max) {
        int i = 1;
        int sum = 0;

        // Jika max kurang dari 1, langsung return 0
        if (max < 1) {
            return 0;
        }

        do {
            if (i % 2 != 0) { // jika ganjil
                sum += i;
            }
            i++;
        } while (i <= max);

        return sum;
    }
}