package block5;

import block5.Calculator.*;

import java.util.Scanner;

public class Pr23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double x = scanner.nextDouble();
        Expression expr = new Subtract(
                new Multiply(new Variable("x"),
                        new Variable("x")),
                new Subtract(
                        new Multiply(new Const(2),
                                new Variable("x")),
                        new Const(1)
                )
        );
        System.out.println(expr.evaluate(x));
    }

    public class MyQueue<T> {
        private QueueElement<T> first;
        public MyQueue() {}
        public MyQueue(T value) { this.first = new QueueElement<>(value); }

        public void enqueue(T value) {
            if (first == null) {
                first = new QueueElement<>(value);
                return;
            }
            first.addElement(value);
        }
        public T element() { return first.value; }
        public T dequeue() {
            T val = first.getValue();
            first = first.getTail();
            return val;
        }
        public int size() {
            if (first == null) return 0;
            return first.countMe();
        }
        public boolean isEmpty() { return first == null; }
        public void clear() { first = null; }

        private class QueueElement<T> {
            private T value;
            public T getValue() { return value; }
            private QueueElement<T> tail;
            public QueueElement<T> getTail() { return tail; }

            public QueueElement() {}
            public QueueElement(T value) { this.value = value; }

            public void addElement(T val) {
                if (tail == null) {
                    tail = new QueueElement<>(val);
                    return;
                }
                tail.addElement(val);
            }

            public int countMe() {
                if (tail == null) return 1;
                return 1 + tail.countMe();
            }
        }
    }
}
