package chapter1.section5;

public class WeightedQuickUnionPC {
  private final int[] parent;
  private final int[] sz;

  public WeightedQuickUnionPC(int n) {
    parent = new int[n];
    sz = new int[n];
    for (int i = 0; i < n; ++i) {
      parent[i] = i;
      sz[i] = 1;
    }
  }

  public int find(int p) {
    if (parent[p] == p) {
      return p;
    }
    parent[p] = find(parent[p]);
    return parent[p];
  }

  public boolean connected(int x, int y) {
    return find(x) == find(y);
  }

  public void union(int x, int y) {
    int rootX = find(x);
    int rootY = find(y);
    if (rootY == rootX) return;
    if (sz[rootX] < sz[rootY]) {
      parent[rootX] = rootY;
      sz[rootY] += sz[rootX];
    } else {
      parent[rootY] = rootX;
      sz[rootX] += sz[rootY];
    }
  }
}

