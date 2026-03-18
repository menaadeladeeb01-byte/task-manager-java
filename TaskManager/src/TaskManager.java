import java.util.*;

public class TaskManager {
    Stack<Task> history;
    Queue<Task> postponedTasks;
    List<Task> tasks;

    TaskManager() {
        this.history = new Stack<>();
        this.postponedTasks = new LinkedList<>();
        this.tasks = new ArrayList<>();

    }

    public void AddTask(String title) {
        Task t = new Task(title);
        tasks.add(t);
        history.push(t);
        System.out.println(t.getTitle() + " is added to tasks");
    }

    public void MarkIsDone(int index) {
        if (index >= 0 && index < tasks.size()) { // index is valid or not
            Task t = tasks.get(index);          // get the task related of index
            t.MarkDone();                       // change the state of task to done
            history.push(t);                    // store in stack to Undo operation
            System.out.println(t.getTitle() + " is Done");
        } else {
            System.out.println("Invalid index");
        }
    }

    public void postponeTask(int index) {
        if (index >= 0 && index < tasks.size()) {  // index is valid or not
            Task t = tasks.get(index);           // get the task related of index
            postponedTasks.add(t);               // add to queue
            System.out.println(t.getTitle() + " is waiting list");
        } else {
            System.out.println("Invalid index");
        }
    }

    public void UndoLastAction() {
        if (!history.isEmpty()) {
            Task t = history.pop();
            t.Undo();
            System.out.println(t.getTitle() + " Undo last Action ");
        } else {
            System.out.println("no action to undo");
        }
    }

    public void display() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                System.out.println(i + ". " + t.getTitle() + " - " + (t.isDone() ? "Done" : "Pending"));

            }
        }
    }

}
