class Solution {
    private int[] parent;

    private int find(int i) {
        if (parent[i] == i) {
            return i;
        }
        parent[i] = find(parent[i]);
        return parent[i];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            int u = find(requests[j][0]);
            int v = find(requests[j][1]);

            boolean ok = true;

            for (int i = 0; i < restrictions.length; i++) {
                int x = find(restrictions[i][0]);
                int y = find(restrictions[i][1]);

                if ((x == u && y == v) || (x == v && y == u)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                parent[v] = u;
            }
            result[j] = ok;
        }

        return result;
    }
}