package chapter4.section3;

import chapter1.section5.WeightedQuickUnionPC;
import chapter2.section4.MinPQ;

import java.util.ArrayDeque;
import java.util.Queue;

public class KruskalMST {
  private Queue<Edge> mst;

  public KruskalMST(EdgeWeightedGraph G) {
    mst = new ArrayDeque<>();
    MinPQ<Edge> pq = new MinPQ<>();
    for (Edge e : G.edges()) pq.insert(e);
    WeightedQuickUnionPC uf = new WeightedQuickUnionPC(G.V());

    while (!pq.isEmpty() && mst.size() < G.V() - 1) {
      Edge e = pq.delMin();
      int v = e.either(), w = e.other(v);
      if (uf.connected(v, w)) continue;
      uf.union(v, w);
      mst.offer(e);
    }
  }

  public Iterable<Edge> edges() {
    return mst;
  }

  public double weight() {
    double weightSum = 0.0;
    for (Edge e : mst)
      weightSum += e.weight();
    return weightSum;
  }
}
