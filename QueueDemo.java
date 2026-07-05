import java.util.LinkedList;

public class QueueDemo {
    private LinkedList<String> queue = new LinkedList<>();
    public void enqueue(String element) {
        queue.addLast(element);
        System.out.println(element + " added to the queue.");
    }
    public void dequeue() {
        if (!queue.isEmpty()) {
            System.out.println(queue.removeFirst() + " removed from the queue.");
        } else {
            System.out.println("Queue is empty.");
        }
    }
    public void displayQueue() {
        System.out.println("\nQueue Elements:");
        for (String item : queue) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {

        QueueDemo q = new QueueDemo();
        q.enqueue("Java");
        q.enqueue("Python");
        q.enqueue("C++");
        q.displayQueue();
        q.dequeue();
        q.dequeue();
        q.displayQueue();
    }
}