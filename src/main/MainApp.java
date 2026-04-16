package main;

import java.util.Scanner;
import dao.TaskDAO;
import model.Task;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskDAO dao = new TaskDAO();

        while (true) {

            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Update Task");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Priority: ");
                    String priority = sc.nextLine();

                    Task task = new Task(0, title, desc, priority, "Pending");
                    dao.addTask(task);
                    break;

                case 2:
                    dao.viewTasks();
                    break;

                case 3:
                    System.out.print("Enter Task ID to delete: ");
                    int id = sc.nextInt();
                    dao.deleteTask(id);
                    break;

                case 4:
                    System.out.print("Enter Task ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Status (Pending/Completed): ");
                    String status = sc.nextLine();

                    dao.updateTask(id, status);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}