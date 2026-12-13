package com.studysmart;

import java.time.LocalDate;

/*a parent class to RevisionTask(). It stores the attributes that are 
common between the two classes. I created this parent class to avoid 
reprition of the same attributes and getter methods in different task
subclasses. This makes the program easier to maintain and allows additonal
types of study tasks to be introducted in the future.*/

public class StudyTask 
{
    // The shared attributes between StudyTask and RevisionTask are declared here for inheritance by RevisionTask
    private String subject;
    private String task;
    private LocalDate deadline;
    private double timeTaken;

    public StudyTask(String subject, String task, LocalDate deadline, double timeTaken) //conctructor method to create a StudyTask object (child classes)
    {
        this.subject = subject;
        this.task = task;
        this.deadline = deadline;
        this.timeTaken = timeTaken;
    }

    // Getter methods which retrieve the values of the variables of each object StudyTask()
    public String getSubject() 
    {
        return subject;
    }

        public String getTask()
    {
        return task;
    }

    public LocalDate getDeadline()
    {
        return deadline;
    }

    public double getTimeTaken()
    {
        return timeTaken;
    }

}
