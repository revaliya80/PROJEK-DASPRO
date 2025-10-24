package ForLoopNested;

public class ForLoopNested {

    public String getGrid(int max) {
        String result = "";

        // Nested for loop (loop bersarang)
        for (int row = 1; row <= max; row++) {
            for (int col = 1; col <= max; col++) {
                result += "Row " + row + " Col " + col;
                // Tambahkan newline kecuali di baris terakhir
                if (!(row == max && col == max)) {
                    result += "\n";
                }
            }
        }

        return result;
    }
}