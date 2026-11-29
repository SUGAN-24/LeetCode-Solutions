class Solution {
    int[] parent;
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int rootU = find(u);
            int rootV = find(v);
            boolean valid = true;
            for (int[] r : restrictions) {
                int a = find(r[0]);
                int b = find(r[1]);
                if ((a == rootU && b == rootV) || 
                    (a == rootV && b == rootU)) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                result[i] = true;
                parent[rootU] = rootV;
            } else {
                result[i] = false;
            }
        }
        return result;
    }
}