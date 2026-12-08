package static2.ex;

public class MathArrayUtils {


    private MathArrayUtils() {

    }

    public static int sum(int[] values) {
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += values[i];
        }
        return sum;
    }

    public static double average(int[] values) {
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += values[i];
        }
        return (double)sum/ values.length;
    }

    public static int min(int[] values) {
        int min = values[0];
        for (int i = 0; i < 5; i++) {
            if (min > values[i]) {
                min = values[i];
            }
        }
        return min;
    }
    public static int max(int[] values) {
        int max = values[0];
        for (int i = 0; i < 5; i++) {
            if (max < values[i]) {
                max = values[i];
            }
        }
        return max;
    }
}
