import java.util.Arraylist;
import java.util.Scanner;

public class ToDoList {
    private static ArrayList<String> tasks = new ArrayList<>();
    private static Scanner sc = new Scanner(system.in);

    public static void main(String[] args) {
        while(true){
            displayMenu();

            int choice = sc.nextInt();
            sc.nextline();

            switch(choice){
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    markTaskComplete();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    sysytem.err.println(x:"Exiting... Goodbye!");
                    return;
                default:
                    System.err.println(x:"Invalid choice.Please try again!");                   
            }
         } 
    }

    public static void  displayMenu(){
        System.err.println(x:"\n---To=Do List Menu---");
        System.err.println(x:"1. Add a Task");
        System.err.println(x:"2. View All Task");
        System.err.println(x:"3. Mark a Task Complete");
        System.err.println(x:"4. Delete a Task");
        System.err.println(x:"5. Exit");
        System.err.println(x:"Enter your choice");
    }

    public static void addTask(){
        System.err.println(x:"Enter the Task");
        string task =sc.nextLine():
        tasks.add(task);
        System.err.println(x:"Task added successfully");
    }

    public static void viewTasks(){
        if(tasks.isEmpty()){
            System.err.println(x:"No task available");
            return;
        }
        System.err.println(x:"\n---Your tasks---");
        for(int i=0;i<tasks.size();i++){
            System.err.println((i+1)+"."+tasks.get(i));
        }
    }

    public static void markTaskComplete(){
        if(tasks.isEmpty()){
            System.err.println(x:"No task available");
            return;
        }
        viewTasks();
        System.err.println(x:"Enter the task number to mark as complete");
        int taskNumber =sc.nextInt();
        sc.nextLine();

        if(taskNumber<=0 || taskNumber>tasks.size()){
            System.err.println(x:"invalid task number.");
        }
        else{
            string completedTask = tasks.get(tasknumber-1)+" [completed]";
            tasks.set(taskNumber-1, completedTask);
            System.err.println(x:"task marked as completed!");
        }
    }

    public static void deleteTask(){
        if(tasks.isEmpty()){
            System.err.println(x:"No task available");
            return;
        }
        viewTasks();
        System.err.println(x:"Enter the task number to delete");
        int taskNumber =sc.nextInt();
        sc.nextLine();

        if(taskNumber<=0 || taskNumber>tasks.size()){
            System.err.println(x:"invalid task number.");
        }
        else{
            tasks.remove(taskNumber-1);
            System.err.println(x:"Task deleted successfully.");
        }
    }
}