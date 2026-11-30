import java.time.LocalDate;

//a parent class to RevisionTask() 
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
