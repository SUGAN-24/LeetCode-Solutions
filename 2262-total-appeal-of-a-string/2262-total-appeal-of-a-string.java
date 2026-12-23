class Solution {
    public long appealSum(String s) {
        long ans = 0;
        long cur = 0;
        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        for (int i = 0; i < s.length(); i++) {
            int x = s.charAt(i) - 'a';

            cur += i - last[x];
            ans += cur;

            last[x] = i;
        }

        return ans;
    }
}
