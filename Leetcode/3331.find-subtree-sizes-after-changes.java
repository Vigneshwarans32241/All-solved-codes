class Solution {
  public int[] findSubtreeSizes(int[] parent, String s) {
    final int n = parent.length;
    int[] head = new int[n], next = new int[n];
    Arrays.fill(head, -1);
    for (int i = n - 1; i >= 1; --i) {
      next[i] = head[parent[i]];
      head[parent[i]] = i;
    }

    int[] last = new int[26];
    Arrays.fill(last, -1);
    int[] newParent = parent.clone();
    int[] saved = new int[n];
    int[] it = head.clone();
    int[] order = new int[n];
    int[] stack = new int[n];
    int cnt = 0, sp = 0;

    int c0 = s.charAt(0) - 'a';
    saved[0] = last[c0];
    last[c0] = 0;
    order[cnt++] = 0;
    stack[sp++] = 0;

    while (sp > 0) {
      final int u = stack[sp - 1];
      final int v = it[u];
      if (v != -1) {
        it[u] = next[v];
        final int c = s.charAt(v) - 'a';
        saved[v] = last[c];
        if (last[c] != -1)
          newParent[v] = last[c];
        last[c] = v;
        order[cnt++] = v;
        stack[sp++] = v;
      } else {
        last[s.charAt(u) - 'a'] = saved[u];
        --sp;
      }
    }

    int[] ans = new int[n];
    Arrays.fill(ans, 1);
    for (int i = n - 1; i >= 1; --i) {
      final int u = order[i];
      ans[newParent[u]] += ans[u];
    }
    return ans;
  }
}