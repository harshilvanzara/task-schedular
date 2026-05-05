import java.time.LocalDate;

        public class Task implements Comparable<Task> {
    String title;
    int priority;
    LocalDate deadline;

    public Task(String title, int priority) {
        this.title = title;
        this.priority = priority;
                this.deadline = deadline;
    }

    @Override
            public int compareTo(Task other) {
        return
                Integer.compare(this.priority, other.priority);
    }

    @Override
            public String toString() {
        return title + " | Priority: " + priority + " | Deadline: " + deadline;
    }
}