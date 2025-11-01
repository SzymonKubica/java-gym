package org.example;

public class Pair<T, T1> {
    public Pair(T left, T1 right) {
        this.left = left;
        this.right = right;
    }

    public T left;
    public T1 right;

    @Override
    public String toString() {
        return "Pair{" + "left=" + left + ", right=" + right + '}';
    }

    public T getLeft() {
        return left;
    }

    public T1 getRight() {
        return right;
    }
}
