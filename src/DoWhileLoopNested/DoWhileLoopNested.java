package DoWhileLoopNested;

public class DoWhileLoopNested {
    public String getNumberTriangle(int max) {
        String result = "";
        int i = 1;

        // jika max < 1, langsung return string kosong
        if (max < 1) {
            return result;
        }

        do {
            int j = 1;
            do {
                result += j;
                j++;
            } while (j <= i);

            if (i < max) {
                result += "\n"; // tambahkan newline kecuali di baris terakhir
            }

            i++;
        } while (i <= max);

        return result;
    }
}