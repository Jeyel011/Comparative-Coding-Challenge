
	package Array_VS_ArrayList;
	
	public class ArrayExample {
		
    public static void main(String[] args) {

        // make an array with 5 slots
        String[] tasks = new String[5];

        // put values in array
        tasks[0] = "Buy groceries";
        tasks[1] = "Wash dishes";
        tasks[2] = "Study Java";
        tasks[3] = "Clean room";
        tasks[4] = "Go jogging";

        // show all items
        System.out.println("Tasks in Array:");
        for (int i = 0; i < tasks.length; i++) {
            System.out.println(i + ": " + tasks[i]);
        }

        // try to add 6th task
        System.out.println("\nTrying to add another task (6th)...");
        try {
            tasks[5] = "Extra task"; // will cause error
        } catch (Exception e) {
            System.out.println("Error: array is already full.");
        }

        // remove task at index 2 by shifting
        System.out.println("\nRemoving index 2...");
        for (int i = 2; i < tasks.length - 1; i++) {
            tasks[i] = tasks[i + 1];
        }
        tasks[tasks.length - 1] = null;

        // show again
        for (int i = 0; i < tasks.length; i++) {
            System.out.println(i + ": " + tasks[i]);
        }

        // update task
        System.out.println("\nChanging task at index 1...");
        tasks[1] = "Read book";

        // show final list
        for (int i = 0; i < tasks.length; i++) {
            System.out.println(i + ": " + tasks[i]);
        }

        // show array length
        System.out.println("\nArray length: " + tasks.length);
    }
}
