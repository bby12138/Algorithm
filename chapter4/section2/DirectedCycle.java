package chapter4.section2;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.Stack;

public class DirectedCycle {
  private final boolean[] marked;
  private int[] edgeTo;
  private Stack<Integer> cycle;
  private boolean[] onStack;

  public DirectedCycle(Digraph G) {
    marked = new boolean[G.V()];
    edgeTo = new int[G.V()];
    onStack = new boolean[G.V()];
    for (int v = 0; v < G.V(); ++v)
      if (!marked[v])
        dfs(G, v);
  }

  private void dfs(Digraph G, int v) {
    onStack[v] = true;
    marked[v] = true;
    for (int w : G.adj(v))
      if (this.hasCycle()) return;
      else if (!marked[w]) {
        edgeTo[w] = v;
        dfs(G, w);
      } else if (onStack[w]) {
        cycle = new Stack<>();
        for (int x = v; x != w; x = edgeTo[x])
          cycle.push(x);
        cycle.push(w);
        cycle.push(v);
      }
    onStack[v] = false;
  }

  public boolean hasCycle() {
    return cycle != null;
  }

  public Iterable<Integer> cycle() {
    return cycle;
  }

  public static void main(String[] args) throws IOException {
    try (Scanner in = new Scanner(Path.of(args[0]))) {
      Digraph G = new Digraph(in);
      DirectedCycle finder = new DirectedCycle(G);   // ← 断点下在这一行之前，或下在 dfs 里
      if (finder.hasCycle()) {
        System.out.print("有环: ");
        for (int v : finder.cycle())
          System.out.print(v + " ");
        System.out.println();
      } else {
        System.out.println("无环");
      }
    }

  }
}
