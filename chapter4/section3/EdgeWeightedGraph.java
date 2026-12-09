package chapter4.section3;

import chapter1.section3.Bag;

import java.util.Scanner;

public class EdgeWeightedGraph {
  private final int V;
  private int E;
  private final Bag<Edge>[] adj;

  public EdgeWeightedGraph(int V) {
    this.V = V;
    this.E = 0;
    adj = (Bag<Edge>[]) new Bag[V];
    for (int v = 0; v < V; v++)
      adj[v] = new Bag<>();
  }

  public EdgeWeightedGraph(Scanner in) {
    this(in.nextInt());
    int E = in.nextInt();
    for (int i = 0; i < E; ++i) {
      int v = in.nextInt();
      int w = in.nextInt();
      double weight = in.nextDouble();

      addEdge(new Edge(v, w, weight));
    }
  }

  public int V() {
    return V;
  }

  public int E() {
    return E;
  }

  public void addEdge(Edge e) {
    int v = e.either(), w = e.other(v);
    adj[v].add(e);
    adj[w].add(e);
    E++;
  }

  public Iterable<Edge> adj(int v) {
    return adj[v];
  }

  public Iterable<Edge> edges() {
    Bag<Edge> b = new Bag<>();
    for (int v = 0; v < V; ++v)
      for (Edge e : adj[v])
        if (e.other(v) > v) b.add(e);
    return b;
  }
}
