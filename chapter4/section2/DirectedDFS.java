package chapter4.section2;

import chapter1.section3.Bag;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class DirectedDFS {
  private boolean[] marked;

  public DirectedDFS(Digraph G, int s) {
    marked = new boolean[G.V()];
    dfs(G, s);
  }

  public DirectedDFS(Digraph G, Iterable<Integer> sources) {
    marked = new boolean[G.V()];
    for (int s : sources)
      if (!marked[s])
        dfs(G, s);
  }

  private void dfs(Digraph G, int v) {
    marked[v] = true;
    for (int w : G.adj(v))
      if (!marked[w])
        dfs(G, w);
  }

  public boolean marked(int v) {
    return marked[v];
  }

  public static void main(String[] args) throws IOException {
    Path path = Path.of(args[0]);
    try (Scanner in = new Scanner(path)) {
      Digraph G = new Digraph(in);
      Bag<Integer> sources = new Bag<>();
      for (int i = 1; i < args.length; ++i)
        sources.add(Integer.parseInt(args[i]));

      DirectedDFS reachable = new DirectedDFS(G, sources);
      for (int v = 0; v < G.V(); ++v)
        if (reachable.marked(v))
          System.out.print(v + " ");
      System.out.println();

    }
  }



}
