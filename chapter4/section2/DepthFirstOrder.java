package chapter4.section2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class DepthFirstOrder {
  private boolean[] marked;
  private final Queue<Integer> pre;
  private final Queue<Integer> post;
  private final Deque<Integer> reversePost;

  public DepthFirstOrder(Digraph G) {
    pre = new ArrayDeque<>();
    post = new ArrayDeque<>();
    reversePost = new ArrayDeque<>();

    marked = new boolean[G.V()];
    for (int v = 0; v < G.V(); ++v)
      if (!marked[v]) dfs(G, v);
  }

  private void dfs(Digraph G, int v) {
    pre.offer(v);
    marked[v] = true;
    for (int w : G.adj(v))
      if (!marked[w])
        dfs(G, w);
    post.offer(v);
    reversePost.push(v);
  }

  public Iterable<Integer> pre() {
    return pre;
  }

  public Iterable<Integer> post() {
    return post;
  }

  public Iterable<Integer> reversePost() {
    return reversePost;
  }

}

