class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n];
        int[] right = new int[n];

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                left[i] = -1;
            } else {
                left[i] = j++;
            }
        }

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j--;
            }
        }

        for (int i = 0; i < n; i++) {
            int p = (i == 0) ? -1 : left[i - 1];
            int q = (i == n - 1) ? m : right[i + 1];

            if (i > 0 && p == -1) continue;
            if (i < n - 1 && q == -1) continue;

            if (q - p >= 2) {
                return true;
            }
        }

        return false;
    }
}