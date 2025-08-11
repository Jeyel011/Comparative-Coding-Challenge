package Array_VS_ArrayList;

import java.util.ArrayList;

public class ArrayListExample {

	


	    public static void main(String[] args) {

	        // make an ArrayList
	        ArrayList<String> tasks = new ArrayList<String>();

	        // add some tasks
	        tasks.add("Buy groceries");
	        tasks.add("Wash dishes");
	        tasks.add("Study Java");
	        tasks.add("Clean room");
	        tasks.add("Go jogging");

	        // show all tasks
	        System.out.println("Tasks in ArrayList:");
	        for (int i = 0; i < tasks.size(); i++) {
	            System.out.println(i + ": " + tasks.get(i));
	        }

	        // add more than 5 tasks
	        System.out.println("\nAdding more tasks...");
	        tasks.add("Extra task");
	        tasks.add("Another task");

	        // show again
	        for (int i = 0; i < tasks.size(); i++) {
	            System.out.println(i + ": " + tasks.get(i));
	        }

	        // remove a task
	        System.out.println("\nRemoving 'Study Java'...");
	        tasks.remove("Study Java");

	        // show again
	        for (int i = 0; i < tasks.size(); i++) {
	            System.out.println(i + ": " + tasks.get(i));
	        }

	        // update a task
	        System.out.println("\nUpdating index 1...");
	        tasks.set(1, "Read book");

	        // show final list
	        for (int i = 0; i < tasks.size(); i++) {
	            System.out.println(i + ": " + tasks.get(i));
	        }

	        // show size
	        System.out.println("\nArrayList size: " + tasks.size());
	    }
	}
