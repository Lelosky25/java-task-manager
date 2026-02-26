import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();

        boolean running = true;

        do {
            System.out.println("welcome to task manager");
            System.out.println("1. add tasks");
            System.out.println("2. view tasks");
            System.out.println("3. mark tasks complete");
            System.out.println("4. exit the program");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("enter title");
                    String title = sc.nextLine();

                    System.out.println("enter description");
                    String description = sc.nextLine();

                    Task newTask = new Task(title, description);
                    tasks.add(newTask);
                    break;

                case 2:
                    System.out.println("view tasks selected");
                    for (int i = 0; i < tasks.size(); i++) {
                        tasks.get(i).DisplayTask();
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("select task number to mark complete:");

                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.print((i + 1) + ". ");
                        tasks.get(i).DisplayTask();
                        System.out.println();
                    }

                    int taskNumber = sc.nextInt();
                    sc.nextLine();

                    if (taskNumber > 0 && taskNumber <= tasks.size()) {
                        tasks.get(taskNumber - 1).markComplete();
                        System.out.println("task marked complete!");
                    } else {
                        System.out.println("invalid task number");
                    }

                    break;

                case 4:
                    running = false;
                    System.out.println("exiting the program");
                    break;

                default:
                    System.out.println("invalid choice");
            }

        } while (running);

        sc.close();
    }
}









