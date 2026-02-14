import java.util.Arrays;

public class Solution {

    public int racecar(int target) {
        /**
         * Solved using dynamic programming
         */
        int[] dp = new int[target + 1];
        Arrays.fill(dp, 1, dp.length, -1);
        return raceCar(target, dp);
    }
    
    private int raceCar(int target, int[] dp) {
        if (dp[target] >= 0) {
            return dp[target];
        }
        dp[target] = Integer.MAX_VALUE;

        int x = 1, j = 1;
        for (; j < target; j = (1 << ++x) - 1) {
            for (int q = 0, p = 0; p < j; p = (1 << ++q) - 1) {
                /**
                 * compare minimum cost that is happenning 
                 * compare the dp[i] that we have already stored 
                 * with  the value of given number of steps we need to take.
                 * 
                 * number of x + 1(to handle reverse function) + 1(for another reverse function)
                 * +q( that we need to jump) + call the recursive function to see how many steps 
                 * does that take.
                 * 
                 * function call--->target minum (j-p) that we recieved[ the jump that we took]
                 * + dp array
                 * 
                 */
                dp[target] = Math.min(dp[target], x + 1 + 1 + q + raceCar(target - (j - p), dp));
            }
        }
        /**
         * dp[target]==> existing i value from running this loop
         * second value: we are jumping one step above the given target value
         */
        dp[target] = Math.min(dp[target], x + (target == j ? 0 : 1 + raceCar(j - target, dp)));
        return dp[target];
    }

}
