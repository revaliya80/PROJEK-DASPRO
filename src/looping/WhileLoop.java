package looping;

public class WhileLoop {

    public int getEvenNumbersAndSum(int max) {
        int sum = 0;
        int i = 1;

        // selama i <= max, lakukan perulangan
        while (i <= max) {
            if (i % 2 == 0) { // cek bilangan genap
                sum += i;
            }
            i++;
        }

        return sum; // kembalikan hasil jumlah bilangan genap
    }
}
