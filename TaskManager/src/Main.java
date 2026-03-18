import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Task Manager ===");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task as Done");
            System.out.println("3. Postpone Task");
            System.out.println("4. Undo Last Action");
            System.out.println("5. Display Tasks");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    manager.AddTask(title);
                    break;
                case 2:
                    System.out.print("Enter task index to mark as done: ");
                    int doneIndex = sc.nextInt();
                    manager.MarkIsDone(doneIndex);
                    break;
                case 3:
                    System.out.print("Enter task index to postpone: ");
                    int postponeIndex = sc.nextInt();
                    manager.postponeTask(postponeIndex);
                    break;
                case 4:
                    manager.UndoLastAction();
                    break;
                case 5:
                    manager.display();
                    break;
                case 6:
                    System.out.println("Exiting Task Manager...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }}
}