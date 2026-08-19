import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }
        int amount = sc.nextInt();
        Arrays.sort(coins);
        int total = 0;
        for (int i = n - 1; i >= 0; i--) {
            int count = amount / coins[i];
            if (count > 0) {
                System.out.println(coins[i] + " = " + count);
                total += count;
                amount = amount % coins[i];
            }
        }
        System.out.println("Total = " + total);
    }
}
