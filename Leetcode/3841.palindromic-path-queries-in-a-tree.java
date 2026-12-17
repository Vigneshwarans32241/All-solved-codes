class Solution {
    int[] bit, tin, tout, depth;
    int[][] up;
    int n, LOG = 16;
    void upd(int i, int v) {
        for (; i <= n + 1; i += i & -i) bit[i] ^= v;
    }
    int qry(int i) {
        int r = 0;
        for (; i > 0; i -= i & -i) r ^= bit[i];
        return r;
    }
    void rangeXor(int l, int r, int v) {
        upd(l, v);
        upd(r + 1, v);
    }
    int lca(int a, int b) {
        if (depth[a] < depth[b]) { int t = a; a = b; b = t; }
        int diff = depth[a] - depth[b];
        for (int k = 0; k < LOG; k++)
            if ((diff >> k & 1) == 1) a = up[k][a];
        if (a == b) return a;
        for (int k = LOG - 1; k >= 0; k--) {
            if (up[k][a] != up[k][b]) {
                a = up[k][a];
                b = up[k][b];
            }
        }
        return up[0][a];
    }
    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        this.n = n;
        bit = new int[n + 3];
        tin = new int[n];
        tout = new int[n];
        depth = new int[n];
        up = new int[LOG][n];
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] nxt = new int[2 * (n - 1)], to = new int[2 * (n - 1)];
        int cnt = 0;
        for (int[] e : edges) {
            to[cnt] = e[1]; nxt[cnt] = head[e[0]]; head[e[0]] = cnt++;
            to[cnt] = e[0]; nxt[cnt] = head[e[1]]; head[e[1]] = cnt++;
        }
        int[] stack = new int[n];
        int[] it = new int[n];
        System.arraycopy(head, 0, it, 0, n);
        int sp = 0, timer = 0;
        stack[sp++] = 0;
        up[0][0] = 0;
        tin[0] = ++timer;
        while (sp > 0) {
            int u = stack[sp - 1];
            if (it[u] != -1) {
                int e = it[u];
                it[u] = nxt[e];
                int v = to[e];
                if (v == up[0][u] && u != 0) continue;
                if (u == 0 && v == 0) continue;
                up[0][v] = u;
                depth[v] = depth[u] + 1;
                tin[v] = ++timer;
                stack[sp++] = v;
            } else {
                tout[u] = timer;
                sp--;
            }
        }
        for (int k = 1; k < LOG; k++)
            for (int v = 0; v < n; v++)
                up[k][v] = up[k - 1][up[k - 1][v]];
        char[] ch = s.toCharArray();
        for (int v = 0; v < n; v++)
            rangeXor(tin[v], tout[v], 1 << (ch[v] - 'a'));
        List<Boolean> ans = new ArrayList<>();
        for (String q : queries) {
            String[] p = q.split(" ");
            if (p[0].equals("update")) {
                int u = Integer.parseInt(p[1]);
                char c = p[2].charAt(0);
                if (c != ch[u]) {
                    int delta = (1 << (ch[u] - 'a')) ^ (1 << (c - 'a'));
                    rangeXor(tin[u], tout[u], delta);
                    ch[u] = c;
                }
            } else {
                int u = Integer.parseInt(p[1]), v = Integer.parseInt(p[2]);
                int l = lca(u, v);
                int mask = qry(tin[u]) ^ qry(tin[v]) ^ (1 << (ch[l] - 'a'));
                ans.add((mask & (mask - 1)) == 0);
            }
        }
        return ans;
    }
}