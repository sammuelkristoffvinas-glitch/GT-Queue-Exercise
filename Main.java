//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Queue;
import java.util.LinkedList;
public class Main{
    public static void main(String[] args) {
        // Create a Queue of Strings using LinkedList
        Queue<String> queue = new LinkedList<>();

        // Enqueue: Add the names to the queue
        queue.add("Alice");
        queue.add("Bob");
        queue.add("Charlie");
        queue.add("David");

        // Print the queue to see its current state
        System.out.println("The queue is: " + queue);

        // Peek: See who is at the front of the queue
        System.out.println("The person at the front is: " + queue.peek());

        // Dequeue: Remove the person at the front
        queue.remove();
        System.out.println("After removing one person, the queue is: " + queue);

        // Dequeue Again: Remove another person
        queue.remove();
        System.out.println("After removing another person, the queue is: " + queue);

        // Check Size: See how many people are left
        System.out.println("The current size of the queue is: " + queue.size());

        // Check if Empty: Check if the queue is empty
        System.out.println("Is the queue empty? " + queue.isEmpty());
    }
}
