import java.awt.*;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Task> queue = new PriorityQueue<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("Enter task title: ");
                String title = sc.nextLine();

                System.out.println("Enter priority (1-10): ");
                int priority = sc.nextInt();
 1               queue.add(new Task(title, priority));
                System.out.println("Tasks Added!");
            }
            else if (choice == 2) {
                System.out.println("Tasks:");
                for (Task t : queue) {
                    System.out.println(t);
                }
            } else {
                break;
            }
        }
    }
}
