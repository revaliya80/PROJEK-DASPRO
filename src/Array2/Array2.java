package Array2;

public class Array2 {

    public String getMatrixInfo(int[][] data) {
        StringBuilder result = new StringBuilder();
        int total = 0;
        int count = 0;

        for (int i = 0; i < data.length; i++) {
            result.append("Row ").append(i + 1).append(": ");
            for (int j = 0; j < data[i].length; j++) {
                int value = data[i][j];
                total += value;
                count++;

                if (value % 2 == 0) {
                    result.append(value).append("E ");
                } else {
                    result.append(value).append("O ");
                }
            }
            result.append("\n");
        }

        double average = (double) total / count;
        result.append("Total: ").append(total).append("\n");
        result.append("Average: ").append(average);

        return result.toString();
    }
}
