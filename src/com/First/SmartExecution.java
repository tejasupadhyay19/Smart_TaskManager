package com.First;

import java.util.Scanner;

public class SmartExecution {

    public static void main(String[] args) {
        System.out.println("Welcome to Smart Task Manager");
        Scanner sc = new Scanner(System.in);
        TaskOperations manager = new TaskService(); 
        int nextId = 1;

        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Task");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Search Task");
            System.out.println("6. Mark as Completed");
            System.out.println("7. Exit (or q)");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equalsIgnoreCase("q") || choice.equals("7")) {
                System.out.println("Exiting from Smart Task Manager");
                sc.close();
                return;
            }

            switch (choice) {
            case "1":
                System.out.print("Category (1 = Personal, 2 = Professional): ");
                String catChoice = sc.nextLine().trim();

                String categoryName;
                if (catChoice.equals("1")) {
                    categoryName = "Personal";
                } else if (catChoice.equals("2")) {
                    categoryName = "Professional";
                } else {
                    System.out.println("Invalid category. Task not added.");
                    break;
                }

                System.out.print("Enter task: ");
                String title = sc.nextLine().trim();
                manager.addTask(new Task(nextId++, title, new Category(categoryName)));
                break;

            case "2":
                System.out.print("View (1 = Personal, 2 = Professional, 3 = All): ");
                String viewChoice = sc.nextLine().trim();
                if (viewChoice.equals("1")) {
                    manager.viewTasks("Personal");
                } else if (viewChoice.equals("2")) {
                    manager.viewTasks("Professional");
                } else if (viewChoice.equals("3")) {
                    manager.viewTasks();
                } else {
                    System.out.println("Invalid choice.");
                }
                break;


                case "3":
                    Integer updateId = readId(sc, "Enter task ID to update: ");
                    if (updateId == null) {
                        break;
                    }
                    System.out.print("Enter new title: ");
                    String newTitle = sc.nextLine().trim();
                    manager.updateTask(updateId, newTitle);
                    break;

                case "4":
                    Integer deleteId = readId(sc, "Enter task ID to delete: ");
                    if (deleteId == null) {
                        break;
                    }
                    manager.deleteTask(deleteId);
                    break;

                case "5":
                    Integer searchId = readId(sc, "Enter task ID to search: ");
                    if (searchId == null) {
                        break;
                    }
                    manager.searchTask(searchId);
                    break;

                case "6":
                    Integer doneId = readId(sc, "Enter task ID to complete: ");
                    if (doneId == null) {
                        break;
                    }
                    manager.markCompleted(doneId);
                    break;

                default:
                    System.out.println("Invalid choice. Enter 1-7 or q.");
                    break;
            }
        }
    }

    private static Integer readId(Scanner sc, String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return null;
        }
    }
}
