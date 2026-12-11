package chapter4.section3;

import chapter1.section3.Bag;
import chapter2.section4.IndexMinPQ;

public class PrimMST {
  private Edge[] edgeTo;
  private double[] disTo;
  private boolean[] marked;
  private IndexMinPQ<Double> pq;

  public PrimMST(EdgeWeightedGraph G) {
    edgeTo = new Edge[G.V()];
    disTo = new double[G.V()];
    marked = new boolean[G.V()];
    for (int v = 0; v < G.V(); ++v)
      disTo[v] = Double.POSITIVE_INFINITY;
    pq = new IndexMinPQ<>(G.V());

    disTo[0] = 0.0;
    pq.insert(0, 0.0);
    while (!pq.isEmpty())
      visit(G, pq.delMin());
  }

  private void visit(EdgeWeightedGraph G, int v) {
    marked[v] = true;
    for (Edge e : G.adj(v)) {
      int w = e.other(v);
      if (marked[w]) continue;
      if (e.weight() < disTo[w]) {
        edgeTo[w] = e;
        disTo[w] = e.weight();
        if (pq.contains(w)) pq.change(w, disTo[w]);
        else pq.insert(w, disTo[w]);
      }
    }
  }

  public Iterable<Edge> edges() {
    Bag<Edge> mst = new Bag<>();
    for (int v = 1; v < edgeTo.length; ++v)
      mst.add(edgeTo[v]);
    return mst;
  }

  public double weight() {
    double weightSum = 0.0;
    for (Edge e : edges())
      weightSum += e.weight();
    return weightSum;
  }

}
