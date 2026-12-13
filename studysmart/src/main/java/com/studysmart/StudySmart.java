
package com.studysmart;

import java.time.LocalDate; // Stores dates
import java.time.format.DateTimeFormatter; // Converts dates entered as strings into dates that java understands
import java.time.format.DateTimeParseException; // Handles invalid date inputs
import java.time.format.ResolverStyle;// Ensures that the date entered is valid (e.g. 31/02/2023 is invalid)
import java.time.temporal.ChronoUnit; // Calculates the difference between two dates
import java.util.ArrayList; // Creates a list to store multiple RevisionTask() objects
import java.util.Scanner; // Reads user input from the keyboard


public class StudySmart // Creating main class
{
    public static void main(String[] args) // Main method declaration
    {
        ArrayList<RevisionTask> tasks = new ArrayList<>(); // Creating an empty list called tasks that i can store multiple RevisionTask() objects in
        Scanner myScanner = new Scanner(System.in); // Creating object called myScanner to read user input from the keyboard
        String start;

        do
        {
            System.out.println("Welcome to Study Smart! Ready to get started? (y/n) ");
            start = myScanner.nextLine().toLowerCase(); // Storing user input y/n into variable

            if (!start.equals("y") && !start.equals("n"))
            {
                System.out.println("Invalid input. Please enter 'y' or 'n'.");
            }
        }
        while (!start.equals("y") && !start.equals("n"));

        if (start.equals("y")) // If the user is ready to get started...
        {
            LocalDate today = null;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

            do
            {
                try
                {
                    System.out.println("Please enter today's date, DD/MM/YYYY ");
                    String dateInput = myScanner.nextLine();
                    today = LocalDate.parse(dateInput, formatter); //converting the user input into a date that java understands
                }
                catch (DateTimeParseException e) // catches the exception if the user enters an invalid date and prompts them to enter a valid date
                {
                    System.out.println("Invalid date entered. Please enter a valid date in DD/MM/YYYY format.");
                }
            }
            while (today == null); //keep asking until a valid date is entered

            int num = -1;

            // Asking the user how many tasks they would like to input, and validating the input to ensure it is a positive integer or zero
            do
            {
                System.out.println("To begin, please enter the number of tasks you would like to input: ");

                String input = myScanner.nextLine();

                if (input.trim().isEmpty())
                {
                    System.out.println("Number of tasks cannot be empty. Please enter a number.");
                }
                else
                {
                    try
                    {
                        num = Integer.parseInt(input.trim()); // Convert the input string to an integer

                        if (num < 0)
                        {
                            System.out.println("Invalid number of tasks. Please enter a positive number or zero.");
                        }
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Invalid input. Please enter a valid number.");
                        num = -1;
                    }
                }

            }
            while (num < 0);

            for (int i = 0; i < num; i++) // Loops based on how many tasks the user has, incrementing by 1 each loop
            {
                RevisionTask entry = createEntry(myScanner, today); /* Passing scanner and today's date as parameters to createEntry() so the method can read user input
                and storing the object returned by the method in the variable 'entry'*/
                tasks.add(entry); //Adding the new revision task entry to the list 'tasks' for storage
            }

            ArrayList<RevisionTask> orderedTasks = new ArrayList<>(); // Creating a new list to store the ordered tasks
            String[] priorityLevels = {"High", "Medium", "Low"}; // Creating an array to store the priority levels

            System.out.println("The available priority levels are: ");

            for (int i = 0; i < priorityLevels.length; i++) // For each priority level in the list of priority levels
            {
                System.out.println(priorityLevels[i]); // Print the current priority level
            }

            //High priority tasks:
            for (RevisionTask task: tasks) // For each task in the list of tasks
            {
                if (task.getPriority().equals("High")) //If the task is high priority
                {
                    orderedTasks.add(task);
                }
            }

            for (RevisionTask task: tasks) // For each task in the list of tasks
            {
                if (task.getPriority().equals("Medium")) //If the task is medium priority
                {
                    orderedTasks.add(task);
                }
            }

            for (RevisionTask task: tasks) // For each task in the list of tasks
            {
                if (task.getPriority().equals("Low")) //If the task is low priority
                {
                    orderedTasks.add(task);
                }
            }

            System.out.println("\nHere are your tasks in order of priority: ");

            for (int i = 0; i < orderedTasks.size(); i++) // For each task in the list of ordered tasks
            {
                RevisionTask currentTask = orderedTasks.get(i); //Get the current task from the ordered task list

                System.out.println("\nTask " + (i + 1) + ":"); //Numbering tasks starting at 1, not 0, for user readability
                System.out.println("Subject: " + currentTask.getSubject()); //Prints the subject of the current task
                System.out.println("Task: " + currentTask.getTask()); // Prints the task description of the task
                System.out.println("Deadline: " + currentTask.getDeadline()); //Prints the deadline of the task
                System.out.println("Time needed: " + currentTask.getTimeTaken() + " hours"); //Prints the time taken of the task
                System.out.println("Priority: " + currentTask.getPriority()); // Prints the priority of the task
            }
        }
        else if (start.equals("n")) // If the user is not ready to get started...
        {
            System.out.println("No worries! Come back when you're ready to get started!"); // Print a message to the user
        }

        /* Task priority management:
        Deadline is today, tomorrow or within 2 days OR task takes 3 hours or more - high priority
        Deadline is within 7 days OR task takes 2 hours or more - medium priority
        Deadline is more than 7 days away AND task takes less than 2 hours - low priority
        */
    }

    public static RevisionTask createEntry(Scanner myScanner, LocalDate today)
    {
        /*Declaring createEntry() method, declaring myScanner inside
        createEntry() method so it can be used inside the method*/

        // Subject input, keeps asking until a non-empty subject is entered
        String subject;

        do
        {
            System.out.println("Please enter a subject for which you have a revision task (e.g 'Maths')");
            subject = myScanner.nextLine();

            if (subject.trim().isEmpty())
            {
                System.out.println("Subject cannot be empty. Please enter a subject.");
            }

        }
        while (subject.trim().isEmpty()); // Keep asking until a non-empty subject is entered

        // Task description input, keeps asking until a non-empty description is entered
        String task;

        do
        {
            System.out.println("Describe the revision task for this subject (e.g 'Complete a worksheet')");
            task = myScanner.nextLine();

            if (task.trim().isEmpty())
            {
                System.out.println("Task description cannot be empty. Please enter a description.");
            }

        }
        while (task.trim().isEmpty());

        LocalDate deadline = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

        do
        {
            try
            {
                System.out.println("What is the deadline to get this done? (e.g '28/11/2026') ");
                String deadlineInput = myScanner.nextLine();
                deadline = LocalDate.parse(deadlineInput, formatter);
            }
            catch (DateTimeParseException e)
            {
                System.out.println("Invalid date entered. Please enter a valid date in DD/MM/YYYY format.");
            }
        }
        while (deadline == null); // Keep asking until a valid date is entered

        // Time required input, keeps asking until a valid non-negative number is entered
        double timeTaken = -1;

        do
        {
            System.out.println("How long will the task take to complete? (e.g. 0.5 hours)");

            String input = myScanner.nextLine();

            try
            {
                timeTaken = Double.parseDouble(input.trim());

                if (timeTaken < 0)
                {
                    System.out.println("Task duration cannot be negative. Please enter a valid duration.");
                }
            }
            catch (NumberFormatException e)
            {
                System.out.println("Invalid input. Please enter a valid number.");
                timeTaken = -1;
            }

        }
        while (timeTaken < 0 || !Double.isFinite(timeTaken));

        long daysUntilDeadline = ChronoUnit.DAYS.between(today, deadline); // Calculating the amount of days until deadline by using the ChronoUnit.DAYS.between() method to find the difference between today and the deadline

        String priority = calculatePriority(daysUntilDeadline, timeTaken); // Calls priority calculation method

        displayPriorityDescription(priority); // Calls priority description method to display the description of the priority level

        RevisionTask entry = new RevisionTask(subject, task, deadline, timeTaken, priority); // Creating a new RevisionTask object with the values that the user input - object instantiation

        return entry; // Return the formatted task entry to the calling method

        /* Why have I chosen to use a createEntry() method?
        I think it is more efficient to use a createEntry() method so that it can be reused in multiple places
        throughout the code. In this way, memory space is saved as well as time because the same lines of code
        are not rewritten multiple times; only a single line is used to call a method.*/
    }

    public static String calculatePriority(long daysUntilDeadline, double timeTaken)
    {
        if (daysUntilDeadline <= 2 || timeTaken >= 3) // If deadline is within 2 days or the task takes three hours or more
        {
            return "High";
        }
        else if (daysUntilDeadline <= 7 || timeTaken >= 2) // If first condition isn't met, checks whether the deadline is within 7 days
        {
            return "Medium";
        }
        else // If neither condition is met, the task is low priority
        {
            return "Low";
        }
    }

    public static void displayPriorityDescription(String priority)
    {
        switch (priority) // Switch statement to display the description of the priority level
        {
            case "High":
                System.out.println("This task is urgent! Please complete it as soon as possible!");
                break;

            case "Medium":
                System.out.println("This task is moderately urgent, make sure to complete it soon.");
                break;

            case "Low":
                System.out.println("This task is not as urgent, but don't forget about it!");
                break;

            default:
                System.out.println("Invalid priority level.");
                break;
        }
    }
}
