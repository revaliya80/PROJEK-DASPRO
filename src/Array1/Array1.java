package Array1;

public class Array1 {

    public String getArrayInfo(int[] data) {
        StringBuilder result = new StringBuilder();
        int sum = 0;

        // Loop untuk menampilkan elemen array
        for (int i = 0; i < data.length; i++) {
            result.append(data[i]);
            sum += data[i];

            // Tambahkan spasi antar angka, tapi tidak setelah angka terakhir
            if (i < data.length - 1) {
                result.append(" ");
            }
        }

        // Tambahkan newline dan total
        result.append("\nSum: ").append(sum);

        return result.toString();
    }
}