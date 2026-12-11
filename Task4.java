import java.util.Arrays;
public class Task4 {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 1, 4};
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 999999);
        dp[0] = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (j + arr[j] >= i) {
                    dp[i] = Math.min(
                        dp[i],
                        dp[j] + 1
                    );
                }
            }
        }
        if (dp[n - 1] == 999999) {
            System.out.println(-1);
        } else {
            System.out.println(dp[n - 1]);
        }
    }
}
