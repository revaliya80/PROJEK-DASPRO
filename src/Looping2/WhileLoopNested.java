package Looping2;

public class WhileLoopNested {
    public String getTriangle(int max) {
        StringBuilder result = new StringBuilder();
        int i = 1;

        // perulangan baris (luar)
        while (i <= max) {
            int j = 1;

            // perulangan kolom (dalam)
            while (j <= i) {
                result.append("*");
                j++;
            }

            // tambahkan newline kecuali di baris terakhir
            if (i < max) {
                result.append("\n");
            }

            i++;
        }

        return result.toString();
    }
}