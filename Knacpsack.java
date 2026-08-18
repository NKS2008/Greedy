import java.util.*;

class Main {
    public static void main(String[] args) {
        int[] weight = {10, 20, 30};
        int[] value = {60, 100, 120};
        int capacity = 50;

        double ans = 0;

        for (int i = 0; i < weight.length - 1; i++) {
            for (int j = i + 1; j < weight.length; j++) {
                if ((double)value[i] / weight[i] <
                    (double)value[j] / weight[j]) {

                    int temp = value[i];
                    value[i] = value[j];
                    value[j] = temp;

                    temp = weight[i];
                    weight[i] = weight[j];
                    weight[j] = temp;
                }
            }
        }

        for (int i = 0; i < weight.length; i++) {
            if (capacity >= weight[i]) {
                ans += value[i];
                capacity -= weight[i];
            } else {
                ans += ((double)value[i] / weight[i]) * capacity;
                break;
            }
        }

        System.out.println(ans);
    }
}
