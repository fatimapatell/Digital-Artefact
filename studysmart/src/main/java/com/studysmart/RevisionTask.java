

/*A class written to store the information of each revision task as separate objects
This makes it easier to manage the information of each task and allows for better 
organisation of the code. It is also more efficient and easier to use than storing the
information in separate arrays or lists, as each object can be accessed and manipulated individually*/

package com.studysmart;
import java.time.LocalDate;

public class RevisionTask extends StudyTask //declaring RevisionTask as a chid class of StudyTask
{
    // Declaring the variables that will be used to store the information of each revision task

    private String priority;
    
    public RevisionTask(String subject, String task, LocalDate deadline, double timeTaken, String priority) // Constructor method to create a new RevisionTask object
    {
        super(subject, task, deadline, timeTaken);// calls the constructor of the parent class StudyTask to set the values of the shared attributes
        this.priority = priority;
    }

    // Getter methods which retrieve the values of the variables of each object RevisionTask()

    public String getPriority()
    {
        return priority;
    }
}
