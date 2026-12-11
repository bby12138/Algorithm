package chapter2.section4;

public class IndexMinPQ<Key extends Comparable<Key>> {
  private int size;
  private int[] pq;
  private int[] qp;
  private Key[] keys;

  @SuppressWarnings("unchecked")
  public IndexMinPQ(int maxN) {
    keys = (Key[]) new Comparable[maxN + 1];
    pq = new int[maxN + 1];
    qp = new int[maxN + 1];
    for (int i = 0; i <= maxN; ++i) qp[i] = -1;
  }

  public boolean isEmpty() {
    return size == 0;
  }

  public boolean contains(int k) {
    return qp[k] != -1;
  }

  public void insert(int k, Key key) {
    size++;
    qp[k] = size;
    pq[size] = k;
    keys[k] = key;
    swim(size);
  }

  public Key min() {
    return keys[pq[1]];
  }

  public int delMin() {
    int indexOfMin = pq[1];
    exchange(1, size--);
    sink(1);
    keys[pq[size + 1]] = null;
    qp[pq[size + 1]] = -1;
    return indexOfMin;
  }

  public int minIndex() {
    return pq[1];
  }

  public void change(int k, Key key) {
    keys[k] = key;
    swim(qp[k]);
    sink(qp[k]);
  }

  public void delete(int k) {
    int index = qp[k];
    exchange(index, size--);

    if (index <= size) {
      swim(index);
      sink(index);
    }

    keys[k] = null;
    qp[k] = -1;
    pq[size + 1] = -1;
  }

  private boolean greater(int i, int j) {
    return keys[pq[i]].compareTo(keys[pq[j]]) > 0;
  }

  private void exchange(int i, int j) {
    int t = pq[i];
    pq[i] = pq[j];
    pq[j] = t;

    qp[pq[i]] = i;
    qp[pq[j]] = j;
  }

  private void swim(int k) {
    while (k > 1 && greater(k / 2, k)) {
      exchange(k / 2, k);
      k = k / 2;
    }
  }

  private void sink(int k) {
    while (2 * k <= size) {
      int j = 2 * k;
      if (j < size && greater(j, j + 1)) j++;
      if (!greater(k, j)) break;
      exchange(k, j);
      k = j;
    }
  }
}
