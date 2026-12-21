import java.util.*;
class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        Boolean[][][] dp = new Boolean[n + 1][m + 1][2001];

        return dfs(s1, s2, 0, 0, 0, dp);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] dp) {
        int offset = 1000;

        if (dp[i][j][diff + offset] != null) {
            return dp[i][j][diff + offset];
        }

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        boolean ans = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';
                if (dfs(s1, s2, k + 1, j, diff + num, dp)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';
                if (dfs(s1, s2, i, k + 1, diff - num, dp)) {
                    ans = true;
                    break;
                }
            }
        }

        if (!ans && diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            ans = dfs(s1, s2, i, j + 1, diff - 1, dp);
        }

        if (!ans && diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            ans = dfs(s1, s2, i + 1, j, diff + 1, dp);
        }

        if (!ans && diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {
            ans = dfs(s1, s2, i + 1, j + 1, 0, dp);
        }

        dp[i][j][diff + offset] = ans;
        return ans;
    }
}
