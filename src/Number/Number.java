package Number;

public class Number {

    public String getOperatorResults(int a, int b) {
        int sum = a + b; // penjumlahan
        int product = a * b; // perkalian
        boolean isEqual = (a == b); // perbandingan
        boolean logicalAnd = (a > 0 && b > 0); // logika AND
        boolean logicalOr = (a < 0 || b > 0); // logika OR

        // Format output sesuai yang diuji di test
        String result = "Sum: " + sum + "\n" +
                "Product: " + product + "\n" +
                "Is Equal: " + isEqual + "\n" +
                "Logical AND: " + logicalAnd + "\n" +
                "Logical OR: " + logicalOr;
        return result;
    }
}