class Solution {

    class DSU {

        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int pa = find(a);
            int pb = find(b);

            if (pa == pb) return;

            if (rank[pa] < rank[pb]) {
                parent[pa] = pb;
            } else if (rank[pa] > rank[pb]) {
                parent[pb] = pa;
            } else {
                parent[pb] = pa;
                rank[pa] = rank[pa] + 1;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = dsu.find(u);
            int pv = dsu.find(v);

            boolean valid = true;

            if (pu != pv) {

                for (int[] r : restrictions) {

                    int x = r[0];
                    int y = r[1];

                    int px = dsu.find(x);
                    int py = dsu.find(y);

                    if ((px == pu && py == pv) ||
                        (px == pv && py == pu)) {
                        valid = false;
                        break;
                    }
                }
            }

            if (valid) {
                ans[i] = true;
                dsu.union(u, v);
            }
        }

        return ans;
    }
}