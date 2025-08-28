package Task3;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Program3 {
    public static void main(String[] args) {
        System.out.println("=== Queue practice ===");
        Queue<String> queue = new LinkedList<>();

        System.out.println("Adding elements to the queue: A, B, C");
        queue.add("A");
        queue.add("B");
        queue.add("C");
        System.out.println("Queue: " + queue);

        System.out.println("Peek at the head of the queue: " + queue.peek());
        System.out.println("Poll (remove) the head of the queue: " + queue.poll());
        System.out.println("Queue after poll: " + queue);

        System.out.println("Offer element D to the queue");
        queue.offer("D");
        System.out.println("Queue: " + queue);

        System.out.println("\n=== Deque practice ===");
        Deque<String> deque = new ArrayDeque<>();

        System.out.println("Adding elements at the end: X, Y");
        deque.addLast("X");
        deque.addLast("Y");
        System.out.println("Deque: " + deque);

        System.out.println("Adding element at the front: Z");
        deque.addFirst("Z");
        System.out.println("Deque: " + deque);

        System.out.println("Peek first element: " + deque.peekFirst());
        System.out.println("Peek last element: " + deque.peekLast());

        System.out.println("Remove first element: " + deque.removeFirst());
        System.out.println("Remove last element: " + deque.removeLast());
        System.out.println("Deque after removals: " + deque);

        System.out.println("Offer first: W");
        deque.offerFirst("W");
        System.out.println("Offer last: V");
        deque.offerLast("V");
        System.out.println("Deque: " + deque);

        System.out.println("Poll first: " + deque.pollFirst());
        System.out.println("Poll last: " + deque.pollLast());
        System.out.println("Deque after pollFirst and pollLast: " + deque);

        System.out.println("Check if deque is empty: " + deque.isEmpty());
        deque.clear();
        System.out.println("Deque cleared. Is empty now? " + deque.isEmpty());
    }
}