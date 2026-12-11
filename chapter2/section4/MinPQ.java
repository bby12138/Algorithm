package chapter2.section4;

import java.util.NoSuchElementException;

public class MinPQ<Key extends Comparable<Key>> {
  private Key[] pq;
  private int size = 0;
  private static final int MIN_CAPACITY = 10;

  @SuppressWarnings("unchecked")
  public MinPQ(int maxN) {
    pq = (Key[]) new Comparable[Math.max(MIN_CAPACITY, maxN) + 1];
  }

  @SuppressWarnings("unchecked")
  public MinPQ() {
    this(MIN_CAPACITY);
  }

  public boolean isEmpty() {
    return size == 0;
  }

  public int size() {
    return size;
  }

  @SuppressWarnings("unchecked")
  private void resize(int capacity) {
    Key[] newPq = (Key[]) new Comparable[capacity + 1];
    System.arraycopy(pq, 1, newPq, 1, size);
    pq = newPq;
  }

  public void insert(Key v) {
    if (size == pq.length - 1)
      resize(2 * (pq.length - 1));
    pq[++size] = v;
    swim(size);
  }

  public Key delMin() {
    if (isEmpty())
      throw new NoSuchElementException("Priority queue is empty");
    Key min = pq[1];
    exchange(1, size--);
    pq[size + 1] = null;
    sink(1);

    if (pq.length - 1 > MIN_CAPACITY && size <= (pq.length - 1) / 4)
      resize(Math.max(MIN_CAPACITY, (pq.length - 1) / 2));

    return min;
  }


  private boolean greater(int i, int j) {
    return pq[i].compareTo(pq[j]) > 0;
  }

  private void exchange(int i, int j) {
    Key t = pq[i];
    pq[i] = pq[j];
    pq[j] = t;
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
