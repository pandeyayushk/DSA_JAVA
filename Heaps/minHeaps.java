package Heaps;

import java.util.ArrayList;

public class minHeaps<T extends Comparable<T>> {
    private ArrayList<T> list;

    public minHeaps() {
        list = new ArrayList<>();
    }

    private void swap(int first, int second) {
        T temp = list.get(first);
        list.set(first, list.get(second));
        list.set(second, temp);
    }

    private int getParent(int index) {
        return (index - 1) / 2;
    }

    private int getLeftChild(int index) {
        return index * 2 + 1;
    }

    private int getRightChild(int index) {
        return index * 2 + 2;
    }

    public void insert(T val) {
        list.add(val);
        upHeap(list.size() - 1);
    }

    private void upHeap(int index) {
        if (index == 0)
            return;

        int parent = getParent(index);
        if (list.get(index).compareTo(list.get(parent)) < 0) {
            swap(index, parent);
            upHeap(parent);
        }
    }

    public T remove() {
        if (list.isEmpty())
            throw new RuntimeException("Heap is empty");

        T removed = list.get(0);
        T last = list.remove(list.size() - 1);
        if (!list.isEmpty()) {
            list.set(0, last);
            downHeap(0);
        }
        return removed;
    }

    private void downHeap(int index) {
        int min = index;
        int leftChild = getLeftChild(index);
        int rightChild = getRightChild(index);
        if (leftChild < list.size() && list.get(min).compareTo(list.get(leftChild)) > 0) {
            min = leftChild;
        }
        if (rightChild < list.size() && list.get(min).compareTo(list.get(rightChild)) > 0) {
            min = rightChild;
        }

        if (min != index) {
            swap(index, min);
            downHeap(min);
        }
    }

    public T peek() {
        if (list.isEmpty()) {
            throw new RuntimeException("Heap is empty");
        }
        return list.get(0);
    }

    public int size() {
        return list.size();
    }

    public ArrayList<T> heapSort() {
        ArrayList<T> sorted = new ArrayList<>();
        while (!list.isEmpty()) {
            sorted.add(this.remove());
        }
        return sorted;
    }
}
