import java.util.List;
import java.util.Arrays;

public class Question_5 {

    public static int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        if (n == 0) return 0;

        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = triangle.get(n - 1).get(i);
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                dp[j] = triangle.get(i).get(j) + Math.min(dp[j], dp[j + 1]);
            }
        }

        return dp[0];
    }

    public static void main(String[] args) {
        List<List<Integer>> l1 = Arrays.asList(
            Arrays.asList(2),
            Arrays.asList(3,4),
            Arrays.asList(6,5,7),
            Arrays.asList(4,1,8,3)
        );

        List<List<Integer>> l2 = Arrays.asList(
            Arrays.asList(-1),
            Arrays.asList(2,3),
            Arrays.asList(1,-1,-3),
            Arrays.asList(4,2,1,3)
        );

        System.out.println(minimumTotal(l1));
        System.out.println(minimumTotal(l2));
    }
}
